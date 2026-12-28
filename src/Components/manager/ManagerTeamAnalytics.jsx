import departments from "../hr/departmentsData.js";

// A manager sees only their own team
const team = departments.find((d) => d.name === "Product").employees;

// Dummy data for the prototype. Matches the leave, calendar and expense pages.
const leaveDays = { "Maya Chen": 2, "Sam Patel": 2 };
const claims = { "Maya Chen": 1480, "Sam Patel": 620 };

const rupees = (n) => `₹${n.toLocaleString("en-IN")}`;
const days = (n) => `${n} ${n === 1 ? "day" : "days"}`;
const total = (values) => Object.values(values).reduce((sum, n) => sum + n, 0);

const stats = [
  ["DIRECT REPORTS", "8", "Product team"],
  ["LEAVE · 18–22 JAN", days(total(leaveDays)), "2 approved · 2 pending"],
  ["EXPENSE CLAIMS", rupees(total(claims)), "₹1,480 to review · ₹620 reimbursed"],
];

function BarCard({ title, left, values, format }) {
  const most = Math.max(...Object.values(values));
  return (
    <div className="card" style={{ left, top: 283, width: 562, height: 177 }}>
      <div className="t" style={{ left: 21, top: 21, width: 520, height: 25, fontSize: 18, fontWeight: 600 }}>{title}</div>
      {team.map((person, i) => {
        const value = values[person.name] || 0;
        return (
          <div key={person.id} style={{ left: 21, top: 59 + i * 26, width: 520, height: 17 }}>
            <div className="t" style={{ left: 0, top: 0, width: 110, height: 17, fontSize: 12, fontWeight: 400 }}>{person.name}</div>
            <div style={{ left: 116, top: 3, width: 334, height: 11, borderRadius: 6, background: "var(--tint)" }}>
              <div style={{ left: 0, top: 0, width: (value / most) * 334, height: 11, borderRadius: 6, background: "var(--action)" }} />
            </div>
            <div className="t" style={{ left: 464, top: 0, width: 62, height: 17, fontSize: 12, fontWeight: 400 }}>{format(value)}</div>
          </div>
        );
      })}
    </div>
  );
}

export default function ManagerTeamAnalytics() {
  return (
    <>
      <div className="t" style={{ left: 32, top: 25, width: 187, height: 15, fontSize: 12, fontWeight: 500 }}>WORKSYNC / MANAGER PORTAL</div>
      <div style={{ left: 32, top: 57, width: 1140, height: 71 }}>
        <div className="t" style={{ left: 0, top: 0, width: 1146, height: 46, fontSize: 36, fontWeight: 700 }}>Team analytics</div>
        <div className="t" style={{ left: 0, top: 52, width: 1146, height: 19, fontSize: 13, fontWeight: 500 }}>Leave and expense activity for your direct reports.</div>
      </div>
      <div style={{ left: 32, top: 145, width: 1140, height: 121 }}>
        {stats.map(([label, value, note], i) => (
          <div key={label} className="card" style={{ left: i * 384.667, top: 0, width: 370.667, height: 121 }}>
            <div className="t" style={{ left: 21, top: 21, width: 334, height: 15, fontSize: 12, fontWeight: 500 }}>{label}</div>
            <div className="t" style={{ left: 21, top: 41, width: 334, height: 37, fontSize: 29, fontWeight: 700 }}>{value}</div>
            <div className="t" style={{ left: 21, top: 83, width: 334, height: 17, fontSize: 12, fontWeight: 400 }}>{note}</div>
          </div>
        ))}
      </div>
      <BarCard title="Leave days by person · 18–22 Jan" left={32} values={leaveDays} format={days} />
      <BarCard title="Expense claims by person" left={610} values={claims} format={rupees} />
    </>
  );
}