import { useEffect, useRef, useState } from "react";
import HRApp from "./Components/HR/HRApp.jsx";
const COUNT = 121; // the number of your last frame
const src = (i) => `/frames/frame_${String(i + 1).padStart(3, "0")}.webp`;

const links = [
  ["Overview", "dashboard", "Your day"],
  ["Leave", "leave", "6 casual days left"],
  ["Expenses", "expenses", "1 open claim"],
  ["Payslips", "payslips", "November 2026"],
  ["Documents", "documents", "Your vault"],
  ["Notifications", "notifications", "Recent updates"],
];

export default function ScrollHero() {
  const section = useRef(null);
  const canvas = useRef(null);
  const [progress, setProgress] = useState(0);
  const [missing, setMissing] = useState(false);
  const hour = new Date().getHours();
  const greeting = hour < 12 ? "Good morning" : hour < 17 ? "Good afternoon" : "Good evening";

  useEffect(() => {
    let request;
    const images = Array.from({ length: COUNT }, (_, i) => {
      const img = new Image();
      img.src = src(i);
      return img;
    });
    images[0].onerror = () => setMissing(true);

    let last;
    const tick = () => {
      request = requestAnimationFrame(tick);
      const box = section.current.getBoundingClientRect();
      const p = Math.min(1, Math.max(0, -box.top / (box.height - window.innerHeight)));
      const img = images[Math.round(p * (COUNT - 1))];
      const c = canvas.current;
      if (!img.naturalWidth) return;
      const key = `${img.src} ${c.clientWidth} ${c.clientHeight}`;
      if (key === last) return;
      last = key;
      c.width = c.clientWidth;
      c.height = c.clientHeight;
      const scale = Math.max(c.width / img.width, c.height / img.height);
      const w = img.width * scale;
      const h = img.height * scale;
      c.getContext("2d").drawImage(img, (c.width - w) / 2, (c.height - h) / 2, w, h);
      setProgress(p);
    };
    tick();
    return () => cancelAnimationFrame(request);
  }, []);

  const open = (id) => {
    if (id === "dashboard") {
      window.scrollTo({ top: section.current.offsetHeight, behavior: "smooth" });
    } else {
      window.location.hash = id;
    }
  };

  return (
    <section ref={section} className="hero-scroll" aria-label="Welcome">
      <div className="hero-stage">
        <canvas ref={canvas} />
        <div className="hero-overlay">
          <div>
            <h1>{greeting}, Maya</h1>
            <p>{progress < 0.5 ? "Scroll to start your day." : "Where would you like to go?"}</p>
            {missing && <p>Frames not found. Check the public/frames folder.</p>}
          </div>
          <nav aria-label="Employee workspace">
            {links.map(([label, id, detail], i) => (
              <button key={id} onClick={() => open(id)} style={{ animationDelay: `${i * 80}ms` }}>
                <strong>{label}</strong>
                <span>{detail}</span>
              </button>
            ))}
          </nav>
          <i style={{ width: `${progress * 100}%` }} />
        </div>
      </div>
    </section>
  );
}