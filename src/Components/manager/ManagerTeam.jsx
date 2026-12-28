import { useState } from "react";
import departments from "../hr/departmentsData.js";
import "../hr/departments.css";

// A manager sees only their own team, and only work-related details.
const team = departments.find((d) => d.name === "Product").employees;

// Dummy data for the prototype
const work = {
  "Maya Chen": { leave: "19–20 Jan 2027, pending your approval", claim: "EX-2084, ₹1,480, waiting for review" },
  "Sam Patel": { leave: "20–21 Jan 2027, approved", claim: "None open" },
  "Alex Rivera": { leave: "None planned", claim: "None open" },
  "Neha Kapoor": { leave: "None planned", claim: "None open" },
};

export default function ManagerTeam() {
  const [person, setPerson] = useState(null);

  return (
    <main className="dp">
      <h1>Direct reports</h1>
      <p className="dp-muted" style={{ marginBottom: "clamp(16px, 40vw - 245px, 56px)" }}>Product team. Choose a person to see their work details.</p>
      <section className="dp-columns">
        <div className="dp-panel">
          {team.map((p) => (
            <button key={p.id} className="dp-person" aria-pressed={person === p} onClick={() => setPerson(p)}>
              <i>{p.name.split(" ").map((w) => w[0]).join("")}</i>
              <span>
                <strong>{p.name}</strong>
                <small>{p.title}</small>
              </span>
            </button>
          ))}
        </div>
        <div className="dp-panel" aria-live="polite">
          {person ? (
            <div className="dp-profile" key={person.id}>
              <h2>{person.name}</h2>
              <p className="dp-muted">{person.title}</p>
              <dl>
                <dt>Email</dt><dd>{person.email}</dd>
                <dt>Location</dt><dd>{person.location}</dd>
                <dt>Status</dt><dd>{person.status}</dd>
                <dt>Leave</dt><dd>{work[person.name].leave}</dd>
                <dt>Expense claim</dt><dd>{work[person.name].claim}</dd>
              </dl>
            </div>
          ) : (
            <p className="dp-muted">Select a team member.</p>
          )}
        </div>
      </section>
    </main>
  );
}