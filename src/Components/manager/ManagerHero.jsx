import { useEffect, useRef, useState } from "react";
import { getName } from "../../user.js";
import heroVideo from "./manager-hero.mp4";

// Landing section of the Manager overview. The video moves forward as you scroll.
// It uses the .hero-* styles from style.css, like the employee landing page.

const shortcuts = [
  ["Leave approvals", "Requests to review", "mgr-leave-approvals"],
  ["Team calendar", "Who is away and when", "mgr-team-calendar"],
  ["Expense approvals", "Claims to review", "mgr-expense-approvals"],
  ["Direct reports", "Your team members", "mgr-direct-reports"],
  ["Team analytics", "Leave and expenses", "mgr-team-analytics"],
];

const reduceMotion = () => window.matchMedia("(prefers-reduced-motion: reduce)").matches;

export default function ManagerHero() {
  const sectionRef = useRef(null);
  const videoRef = useRef(null);
  const barRef = useRef(null);
  const [menuHeight, setMenuHeight] = useState(0);
  const [still] = useState(reduceMotion);

  // Fit the video under the sticky menu
  useEffect(() => {
    const menu = document.querySelector(".topbar");
    if (!menu) return undefined;
    const observer = new ResizeObserver(() => setMenuHeight(menu.offsetHeight));
    observer.observe(menu);
    return () => observer.disconnect();
  }, []);

  // Load the whole video first, so scrolling stays smooth
  useEffect(() => {
    const video = videoRef.current;
    const request = new AbortController();
    let url = "";
    fetch(heroVideo, { signal: request.signal })
      .then((response) => response.blob())
      .then((blob) => {
        if (request.signal.aborted) return;
        url = URL.createObjectURL(blob);
        video.src = url;
      })
      .catch(() => {
        if (!request.signal.aborted) video.src = heroVideo;
      });
    return () => {
      request.abort();
      if (url) URL.revokeObjectURL(url);
    };
  }, []);

  // Match the video to the scroll position
  useEffect(() => {
    let frame = 0;
    let shown = 0;
    const update = () => {
      const section = sectionRef.current;
      const video = videoRef.current;
      const distance = section.offsetHeight - window.innerHeight;
      const target = still ? 1 : Math.min(1, Math.max(0, -section.getBoundingClientRect().top + menuHeight) / Math.max(1, distance + menuHeight));
      shown += (target - shown) * (still ? 1 : 0.15);
      if (Math.abs(target - shown) < 0.0005) shown = target;
      if (video.duration && !video.seeking) {
        const time = shown * (video.duration - 0.05);
        if (Math.abs(video.currentTime - time) > 0.02) video.currentTime = time;
      }
      barRef.current.style.width = still ? "0" : `${shown * 100}%`;
      frame = requestAnimationFrame(update);
    };
    frame = requestAnimationFrame(update);
    return () => cancelAnimationFrame(frame);
  }, [menuHeight, still]);

  const showOverview = () => {
    const end = sectionRef.current.getBoundingClientRect().bottom + window.scrollY;
    window.scrollTo({ top: end - menuHeight, behavior: still ? "auto" : "smooth" });
  };

  return (
    <section ref={sectionRef} className="hero-scroll" style={still ? { height: "auto" } : undefined}>
      <div className="hero-stage" style={{ top: menuHeight, height: `calc(100vh - ${menuHeight}px)` }}>
        <video ref={videoRef} muted playsInline preload="auto" aria-hidden="true" tabIndex={-1} style={{ display: "block", width: "100%", height: "112%", objectFit: "cover", objectPosition: "center top" }} />
        <div style={{ position: "absolute", inset: 0, background: "linear-gradient(100deg, #102C27e6 15%, #102C2700 60%)", opacity: 0.35 }} />
        <div className="hero-overlay">
          <div>
            <h1>Welcome, {getName()}</h1>
            <p>{still ? "Your team, all in one place." : "Scroll to bring your team’s requests into order."}</p>
          </div>
          <nav aria-label="Manager shortcuts">
            <button type="button" onClick={showOverview}>Overview<span>Today at a glance</span></button>
            {shortcuts.map(([label, note, id]) => (
              <button key={id} type="button" onClick={() => { window.location.hash = id; }}>{label}<span>{note}</span></button>
            ))}
          </nav>
          <i ref={barRef} />
        </div>
      </div>
    </section>
  );
}