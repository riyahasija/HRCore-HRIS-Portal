import { useState } from "react";
import departments from "./departmentsData.js";
import "./departments.css";

const initials = (name) => name.split(" ").map((part) => part[0]).join("");

export default function HRDepartments() {
  const [department, setDepartment] = useState(null);
  const [employee, setEmployee] = useState(null);

  const choose = (next) => {
    setDepartment(next);
    setEmployee(null);
  };

  return (
    <main className="dp">
      <h1>Departments</h1>
      <p className="dp-muted">Choose a department to see its people.</p>
      <a className="dp-add" href="#hr-add-employee">Add employee</a>

      <section className="dp-grid">
        {departments.map((d) => (
          <button key={d.name} className="dp-card" aria-pressed={department === d} onClick={() => choose(d)}>
            <strong>{d.name}</strong>
            <span>Lead: {d.manager}</span>
            <span>{d.headcount} employees</span>
          </button>
        ))}
      </section>

      {department && (
        <section className="dp-columns">
          <div className="dp-panel" key={department.name}>
            <h2>{department.name} team</h2>
            <p className="dp-muted">
              Showing {department.employees.length} sample profiles of {department.headcount}
            </p>
            {department.employees.map((person) => (
              <button key={person.id} className="dp-person" aria-pressed={employee === person} onClick={() => setEmployee(person)}>
                <i>{initials(person.name)}</i>
                <span>
                  <strong>{person.name}</strong>
                  <small>{person.title}</small>
                </span>
              </button>
            ))}
          </div>

          <div className="dp-panel" aria-live="polite">
            {employee ? (
              <div className="dp-profile" key={employee.id}>
                <i className="dp-big">{initials(employee.name)}</i>
                <h2>{employee.name}</h2>
                <p className="dp-muted">{employee.title}</p>
                <dl>
                  <dt>Employee ID</dt><dd>{employee.id}</dd>
                  <dt>Email</dt><dd>{employee.email}</dd>
                  <dt>Department</dt><dd>{department.name}</dd>
                  <dt>Manager</dt><dd>{department.manager}</dd>
                  <dt>Joined</dt><dd>{employee.joined}</dd>
                  <dt>Location</dt><dd>{employee.location}</dd>
                  <dt>Status</dt><dd>{employee.status}</dd>
                </dl>
              </div>
            ) : (
              <p className="dp-muted">Select an employee to view their profile.</p>
            )}
          </div>
        </section>
      )}
    </main>
  );
}