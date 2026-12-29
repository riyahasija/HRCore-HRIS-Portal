import { useEffect, useRef, useState } from "react";
import "./employee-ai.css";

// Floating AI button for the Employee, Manager and HR pages.
const robot = (
  <>
    <path d="M12 6V3.5M1 11.5v3M23 11.5v3" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" />
    <circle cx="12" cy="2.8" r="1.6" fill="currentColor" />
    <path fillRule="evenodd" fill="currentColor" d="M7 6h10a4 4 0 0 1 4 4v6a4 4 0 0 1-4 4H7a4 4 0 0 1-4-4v-6a4 4 0 0 1 4-4ZM8.5 9.8a1.7 1.7 0 1 0 0 3.4 1.7 1.7 0 0 0 0-3.4ZM15.5 9.8a1.7 1.7 0 1 0 0 3.4 1.7 1.7 0 0 0 0-3.4ZM9 15.3v1.6h6v-1.6Z" />
  </>
);

// What the menu offers each role
const optionsFor = {
  Employee: [
    { id: "leave-planner", name: "Leave Planner", note: "Find the best days to take off" },
    { id: "personal-growth", name: "Personal Growth", note: "Plan your skills and goals" },
  ],
  Manager: [
    { id: "performance-review", name: "Performance Review Assistant", note: "Prepare reviews for your team" },
  ],
  HR: [
    { id: "resume-matching", name: "AI Resume & Skill Matching", note: "Match candidates to open roles" },
  ],
};

export default function EmployeeAI({ role }) {
  const options = optionsFor[role];
  const rootRef = useRef(null);
  const buttonRef = useRef(null);
  const [open, setOpen] = useState(false);
  const [chosen, setChosen] = useState(null);

  const close = () => {
    setOpen(false);
    setChosen(null);
  };

  // Connect the AI here later. `option.id` says which one was clicked.
  const choose = (option) => setChosen(option);

  useEffect(() => {
    if (!open) return undefined;
    const onPointer = (event) => {
      if (!rootRef.current.contains(event.target)) close();
    };
    const onKey = (event) => {
      if (event.key !== "Escape") return;
      close();
      buttonRef.current.focus();
    };
    document.addEventListener("pointerdown", onPointer);
    document.addEventListener("keydown", onKey);
    window.addEventListener("hashchange", close); // page changed
    return () => {
      document.removeEventListener("pointerdown", onPointer);
      document.removeEventListener("keydown", onKey);
      window.removeEventListener("hashchange", close);
    };
  }, [open]);

  return (
    <div className="ai" ref={rootRef}>
      <button ref={buttonRef} type="button" className="ai-button" aria-label="AI assistant" aria-expanded={open} aria-controls="ai-panel" onClick={() => (open ? close() : setOpen(true))}>
        <svg viewBox="0 0 24 24" width="26" height="26" aria-hidden="true">
          {open ? <path d="M6 6l12 12M18 6 6 18" fill="none" stroke="currentColor" strokeWidth="2.5" strokeLinecap="round" /> : robot}
        </svg>
      </button>
      {open && (
        <section id="ai-panel" className="ai-panel" aria-label="AI assistant">
          <h2>How can I help?</h2>
          {options.map((option) => (
            <button key={option.id} type="button" className="ai-option" aria-pressed={chosen === option} onClick={() => choose(option)}>
              <strong>{option.name}</strong>
              <span>{option.note}</span>
            </button>
          ))}
          <p role="status">{chosen && `${chosen.name} is coming soon.`}</p>
        </section>
      )}
    </div>
  );
}