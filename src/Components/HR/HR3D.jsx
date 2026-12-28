import { useEffect, useRef } from "react";
import departments from "./departmentsData.js";
import "./hr3d.css";

/*
  3D effects for the HR, Employee and Manager workspaces. No extra libraries needed.
  - <HRModel page="..."/> draws a small moving 3D model for each section.
  - useTilt(ref) tilts the small cards towards the mouse.
  Everything stays still for people who have "reduce motion" switched on.
*/

// The same colors as style.css
const BRAND = "#102C27", ACTION = "#245E47", CHART = "#79BB9B", LIME = "#D8F59F", WHITE = "#FFFFFF", LINE = "#DCE6DF";

const reduceMotion = () => window.matchMedia("(prefers-reduced-motion: reduce)").matches;

/* ---------- shapes ---------- */

const rotate = ([x, y, z], rx = 0, ry = 0, rz = 0) => {
  let c = Math.cos(rz), s = Math.sin(rz);
  [x, y] = [x * c - y * s, x * s + y * c];
  c = Math.cos(rx); s = Math.sin(rx);
  [y, z] = [y * c - z * s, y * s + z * c];
  c = Math.cos(ry); s = Math.sin(ry);
  return [x * c + z * s, y, -x * s + z * c];
};

// An upright prism. `outline` is its shape seen from above.
const prism = (outline, at, height, color, { rx, ry, rz, layer = 1 } = {}) => {
  const place = (p) => rotate(p, rx, ry, rz).map((v, i) => v + at[i]);
  const top = outline.map(([x, z]) => place([x, height / 2, z]));
  const bottom = outline.map(([x, z]) => place([x, -height / 2, z]));
  const sides = outline.map((_, i) => {
    const next = (i + 1) % outline.length;
    return [top[i], bottom[i], bottom[next], top[next]];
  });
  return { at, layer, color, faces: [top, [...bottom].reverse(), ...sides] };
};

const box = (at, [w, h, d], color, options) =>
  prism([[-w / 2, -d / 2], [-w / 2, d / 2], [w / 2, d / 2], [w / 2, -d / 2]], at, h, color, options);

const circle = Array.from({ length: 24 }, (_, i) => {
  const angle = (-i / 24) * Math.PI * 2;
  return [Math.cos(angle), Math.sin(angle)];
});
const coin = (at, radius, height, color, options) =>
  prism(circle.map(([x, z]) => [x * radius, z * radius]), at, height, color, options);

const floor = (y = -1.05) => box([0, y, 0], [3.5, 0.1, 2], LINE, { layer: 0 });
const wave = (t, offset = 0) => (Math.sin(t + offset) + 1) / 2;
const ease = (n) => n * n * (3 - 2 * n);

/* ---------- one model per section (t = seconds) ---------- */

const steps = (t, down) => {
  const colors = [BRAND, ACTION, CHART, WHITE];
  const stairs = colors.map((color, i) => {
    const h = 0.4 + i * 0.4;
    return box([-1.2 + i * 0.8, -1 + h / 2, 0], [0.8, h, 1.3], color);
  });
  // A cube hops from step to step
  const time = (t * 0.7) % 5;
  const from = Math.min(3, Math.floor(time));
  const to = Math.min(3, from + 1);
  const part = from === to ? 0 : ease(Math.min(1, (time - from) * 1.6));
  const place = down ? 3 - (from + (to - from) * part) : from + (to - from) * part;
  const surface = -1 + 0.4 + place * 0.4;
  const hop = Math.sin(part * Math.PI) * 0.5;
  return [
    floor(),
    ...stairs,
    box([-1.2 + place * 0.8, surface + 0.24 + hop, 0], [0.46, 0.46, 0.46], LIME, { layer: 2, rz: (down ? 1 : -1) * part * Math.PI / 2 }),
  ];
};

const models = {
  // The team, moving around one shared center
  operations: (t) => [
    box([0, 0, 0], [0.9, 0.9, 0.9], LIME, { ry: t * 0.4 }),
    ...[BRAND, ACTION, CHART, WHITE, ACTION, BRAND].map((color, i) => {
      const a = t * 0.35 + (i * Math.PI) / 3;
      return box([Math.cos(a) * 1.65, Math.sin(a * 2) * 0.35, Math.sin(a) * 1.65], [0.44, 0.44, 0.44], color, { ry: a * 2, rx: a });
    }),
  ],
  // One tower per department, as tall as its headcount
  departments: (t) => {
    const most = Math.max(...departments.map((d) => d.headcount));
    const colors = [LIME, ACTION, CHART, BRAND];
    const gap = 3.2 / departments.length;
    return [
      floor(),
      ...departments.map((d, i) => {
        const h = (d.headcount / most) * 1.9 * (0.94 + 0.06 * wave(t * 1.4, i));
        return box([-1.6 + gap * (i + 0.5), -1 + h / 2, 0], [gap * 0.7, h, 0.9], colors[i % colors.length]);
      }),
    ];
  },
  onboarding: (t) => steps(t, false),
  offboarding: (t) => steps(t, true),
  // A calendar whose days turn over one after another
  leave: (t) => [
    box([0, 0, -0.12], [3, 2.3, 0.12], WHITE, { layer: 0 }),
    box([0, 0.95, 0.02], [3, 0.4, 0.2], ACTION),
    ...Array.from({ length: 15 }, (_, i) => {
      const turn = ease(Math.min(1, Math.max(0, ((t * 1.2 - i * 0.12) % 6) - 3)));
      return box(
        [-1.12 + (i % 5) * 0.56, 0.42 - Math.floor(i / 5) * 0.56, 0.12],
        [0.42, 0.42, 0.08],
        i === 7 || i === 8 ? LIME : CHART,
        { ry: turn * Math.PI, layer: 2 },
      );
    }),
  ],
  // Coins landing on two piles
  reimbursements: (t) => {
    const drop = Math.max(0, 1 - ((t * 0.5) % 1.8) * 1.5) ** 2;
    return [
      floor(),
      ...[0, 1, 2].map((i) => coin([-0.85, -0.88 + i * 0.25, 0], 0.68, 0.22, i % 2 ? CHART : ACTION)),
      ...[0, 1, 2, 3, 4].map((i) => coin([0.85, -0.88 + i * 0.25, 0], 0.68, 0.22, i % 2 ? CHART : ACTION)),
      coin([-0.85, -0.13 + drop * 1.15, 0], 0.68, 0.22, LIME, { layer: 2, rx: drop * 2 }),
    ];
  },
  // Payslips sliding off the pile
  payroll: (t) => {
    const lift = wave(t * 0.9);
    const sheet = [0, 0.75 + lift * 0.45, 0];
    return [
      floor(),
      ...[0, 1, 2, 3].map((i) => box([0, -0.85 + i * 0.3, 0], [2.1, 0.18, 1.5], [BRAND, ACTION, CHART, WHITE][i], { ry: 0.12 * Math.sin(t * 0.6 + i) })),
      box(sheet, [2.1, 0.1, 1.5], LIME, { layer: 2, ry: lift * 0.5 }),
    ];
  },
  // A chain of records, each one linked to the last
  audit: (t) => Array.from({ length: 5 }, (_, i) => {
    const a = t * 0.7 - i * 0.5;
    return box([-1.7 + i * 0.85, Math.sin(a) * 0.35, 0], [0.62, 0.62, 0.62], [BRAND, ACTION, CHART, WHITE, LIME][i], { rx: a * 0.6, ry: 0.3 });
  }),
  // A laptop opening and closing
  assets: (t) => {
    const angle = 0.25 + ease(wave(t * 0.7)) * 1.55; // 0 = shut
    const hinge = [0, -0.55, -0.75];
    const onLid = (y, z) => [0, hinge[1] + Math.sin(angle) * z + Math.cos(angle) * y, hinge[2] + Math.cos(angle) * z - Math.sin(angle) * y];
    return [
      box([0, -0.65, 0], [2.4, 0.14, 1.5], ACTION, { layer: 0 }),
      box([0, -0.57, -0.12], [2, 0.03, 0.7], LINE, { layer: 1 }),
      box(onLid(0.06, 0.75), [2.4, 0.1, 1.5], BRAND, { layer: 2, rx: -angle }),
      box(onLid(0, 0.75), [2.1, 0.03, 1.25], LIME, { layer: 3, rx: -angle }),
    ];
  },
  // A file box whose documents pop up one after another
  documents: (t) => [
    box([0, -0.95, 0], [2.5, 0.12, 1.8], BRAND, { layer: 0 }),
    ...[ACTION, WHITE, CHART, LIME].map((color, i) => {
      const lift = Math.max(0, Math.sin(t * 1.1 - i * 1.3)) ** 2 * 0.6;
      return box([0, -0.1 + lift, -0.6 + i * 0.36], [2.1, 1.5, 0.07], color);
    }),
    box([0, -0.55, 0.85], [2.5, 0.75, 0.1], BRAND),
  ],
  // A bell that rings every few seconds
  notifications: (t) => {
    const time = t % 3.5;
    const swing = Math.sin(time * 11) * 0.4 * Math.exp(-time * 1.5);
    const hang = (y) => [Math.sin(swing) * (1.1 - y), 1.1 - Math.cos(swing) * (1.1 - y), 0];
    const shape = [0.95, 0.8, 0.72, 0.68, 0.65, 0.62, 0.58, 0.5, 0.36];
    return [
      coin(hang(-0.92), 0.2, 0.24, ACTION, { layer: 0, rz: swing }),
      ...shape.map((radius, i) => coin(hang(-0.72 + i * 0.17), radius, 0.18, i === 0 ? ACTION : CHART, { layer: i + 1, rz: swing })),
      coin(hang(0.84), 0.13, 0.2, ACTION, { layer: 10, rz: swing }),
      box([1.15, 0.55 + wave(t * 2) * 0.12, 0.3], [0.42, 0.42, 0.42], LIME, { layer: 11, ry: t }),
    ];
  },
  // A team of five, bobbing in turn
  team: (t) => [
    floor(),
    ...[[-1.25, -0.35, CHART], [-0.65, 0.35, ACTION], [0, -0.35, LIME], [0.65, 0.35, BRAND], [1.25, -0.35, CHART]].flatMap(([x, z, color], i) => {
      const y = -1 + Math.max(0, Math.sin(t * 2 - i * 0.9)) * 0.28;
      return [
        coin([x, y + 0.4, z], 0.3, 0.8, color),
        ...[[0.95, 0.15], [1.05, 0.23], [1.16, 0.23], [1.26, 0.15]].map(([up, radius]) => coin([x, y + up, z], radius, 0.11, color)),
      ];
    }),
  ],
  // Bars that rise and fall
  analytics: (t) => [
    floor(),
    ...[0.7, 1.2, 0.9, 1.6, 2].map((size, i) => {
      const h = size * (0.7 + 0.3 * wave(t, i * 0.9));
      return box([-1.36 + i * 0.68, -1 + h / 2, 0], [0.46, h, 0.7], [BRAND, ACTION, CHART, ACTION, LIME][i]);
    }),
  ],
};

// Which model each page shows
const modelFor = {
  "operations": "operations",
  "departments": "departments", "employees": "departments", "add-employee": "departments",
  "onboarding": "onboarding", "employee-active": "onboarding",
  "offboarding": "offboarding", "offboarding-completed": "offboarding",
  "leave-administration": "leave", "leave-policies": "leave", "final-leave-review": "leave", "leave-approved": "leave", "leave-rejected": "leave",
  "reimbursements": "reimbursements", "reimbursed": "reimbursements",
  "payroll": "payroll", "payroll-preview": "payroll", "payroll-published": "payroll",
  "audit-log": "audit",
  "assets": "assets",
  "workforce-analytics": "analytics", "org-chart": "analytics",
  // Manager pages
  "team-overview": "operations", "direct-reports": "team",
  "leave-approvals": "leave", "review-leave": "leave", "leave-forwarded": "leave", "team-calendar": "leave",
  "expense-approvals": "reimbursements", "review-claim": "reimbursements", "claim-approved": "reimbursements", "claim-rejected": "reimbursements",
  "team-analytics": "analytics",
  // Employee pages
  "leave": "leave", "new-leave": "leave", "leave-blocked": "leave", "leave-submitted": "leave",
  "expenses": "reimbursements", "new-expense": "reimbursements", "claim-submitted": "reimbursements",
  "payslips": "payroll", "payslip-preview": "payroll",
  "documents": "documents",
  "notifications": "notifications",
};

/* ---------- drawing ---------- */

const mix = (hex, target, amount) => {
  const read = (h) => [1, 3, 5].map((i) => parseInt(h.slice(i, i + 2), 16));
  const to = read(target);
  return `rgb(${read(hex).map((v, i) => Math.round(v + (to[i] - v) * amount)).join(",")})`;
};

const WIDTH = 260, HEIGHT = 140, CAMERA = 9, ZOOM = 295, MIDDLE = 64;

function draw(ctx, solids, turnX, turnY) {
  ctx.clearRect(0, 0, WIDTH, HEIGHT);
  const toView = (p) => rotate(rotate(p, 0, turnY), turnX);

  solids
    .map((solid) => ({ ...solid, depth: toView(solid.at)[2] }))
    .sort((a, b) => a.layer - b.layer || a.depth - b.depth)
    .forEach(({ faces, color }) => {
      faces.forEach((face) => {
        const points = face.map(toView);
        const [a, b, c] = points;
        const u = b.map((v, i) => v - a[i]);
        const w = c.map((v, i) => v - b[i]);
        const normal = [u[1] * w[2] - u[2] * w[1], u[2] * w[0] - u[0] * w[2], u[0] * w[1] - u[1] * w[0]];
        const toCamera = [-a[0], -a[1], CAMERA - a[2]];
        if (normal.reduce((sum, v, i) => sum + v * toCamera[i], 0) <= 0) return; // facing away

        const length = Math.hypot(...normal) || 1;
        const light = (normal[0] * -0.35 + normal[1] * 0.8 + normal[2] * 0.48) / length;
        const fill = light > 0.6 ? mix(color, WHITE, (light - 0.6) * 0.25) : mix(color, BRAND, (0.6 - light) * 0.35);

        ctx.beginPath();
        points.forEach(([x, y, z]) => {
          const scale = ZOOM / (CAMERA - z);
          ctx.lineTo(WIDTH / 2 + x * scale, MIDDLE - y * scale);
        });
        ctx.closePath();
        ctx.fillStyle = fill;
        ctx.strokeStyle = fill;
        ctx.lineWidth = 0.6;
        ctx.lineJoin = "round";
        ctx.fill();
        ctx.stroke();
      });
    });
}

export function HRModel({ page }) {
  const canvasRef = useRef(null);
  const name = modelFor[page] || "operations";

  useEffect(() => {
    const canvas = canvasRef.current;
    const ctx = canvas.getContext("2d");
    const ratio = Math.min(3, Math.max(2, window.devicePixelRatio || 1));
    canvas.width = WIDTH * ratio;
    canvas.height = HEIGHT * ratio;
    ctx.scale(ratio, ratio);

    if (reduceMotion()) {
      draw(ctx, models[name](1.5), 0.42, -0.5);
      return undefined;
    }

    let frame = 0;
    let visible = true;
    const start = performance.now();
    const mouse = { x: 0, y: 0 };
    const eased = { x: 0, y: 0 };

    const onMove = (event) => {
      mouse.x = event.clientX / window.innerWidth - 0.5;
      mouse.y = event.clientY / window.innerHeight - 0.5;
    };
    const loop = (now) => {
      const t = Math.max(0, now - start) / 1000;
      eased.x += (mouse.x - eased.x) * 0.06;
      eased.y += (mouse.y - eased.y) * 0.06;
      const intro = (1 - Math.min(1, t / 1.1)) ** 3; // spins in when the page opens
      draw(ctx, models[name](t), 0.42 + eased.y * 0.2, -0.45 + Math.sin(t * 0.4) * 0.2 + eased.x * 0.6 - intro * 3);
      frame = visible ? requestAnimationFrame(loop) : 0;
    };

    // Rest while the model is scrolled out of view
    const observer = new IntersectionObserver(([entry]) => {
      visible = entry.isIntersecting;
      if (visible && !frame) frame = requestAnimationFrame(loop);
    });

    frame = requestAnimationFrame(loop);
    observer.observe(canvas);
    window.addEventListener("pointermove", onMove);
    return () => {
      cancelAnimationFrame(frame);
      observer.disconnect();
      window.removeEventListener("pointermove", onMove);
    };
  }, [name]);

  return <canvas ref={canvasRef} className="hr3d-model" aria-hidden="true" />;
}

/* ---------- card tilt ---------- */

const TILTS = ".page .card, .an-stats > div, .an-org li, .dp-card";
const MAX_TILT = 9; // degrees

// Large tables and form fields stay flat so they are easy to read
const canTilt = (el) => el.offsetWidth <= 420 && !el.querySelector(".field, .thead");

export function useTilt(ref) {
  useEffect(() => {
    const root = ref.current;
    if (!root || reduceMotion()) return undefined;
    let current = null;

    const reset = () => {
      if (!current) return;
      current.classList.remove("hr3d-tilt");
      current.style.removeProperty("--rx");
      current.style.removeProperty("--ry");
      current = null;
    };
    const onMove = (event) => {
      if (event.pointerType !== "mouse") return;
      const card = event.target.closest(TILTS);
      if (card !== current) reset();
      if (!card || !canTilt(card)) return;
      current = card;
      const rect = card.getBoundingClientRect();
      const x = Math.min(1, Math.max(0, (event.clientX - rect.left) / rect.width)) - 0.5;
      const y = Math.min(1, Math.max(0, (event.clientY - rect.top) / rect.height)) - 0.5;
      card.classList.add("hr3d-tilt");
      card.style.setProperty("--rx", `${(-y * 2 * MAX_TILT).toFixed(2)}deg`);
      card.style.setProperty("--ry", `${(x * 2 * MAX_TILT).toFixed(2)}deg`);
    };

    root.addEventListener("pointermove", onMove);
    root.addEventListener("pointerleave", reset);
    return () => {
      reset();
      root.removeEventListener("pointermove", onMove);
      root.removeEventListener("pointerleave", reset);
    };
  }, [ref]);
}