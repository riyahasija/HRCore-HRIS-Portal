import { ResponsiveContainer, BarChart, Bar, PieChart, Pie, AreaChart, Area, XAxis, YAxis, CartesianGrid, Tooltip, Legend } from "recharts";
import departments from "./departmentsData.js";
import "./analytics.css";

// Dummy data for the prototype. Headcount comes from departmentsData.js.
const colors = ["#102C27", "#245E47", "#79BB9B", "#D8F59F"];
const headcount = departments.map((d, i) => ({ name: d.name, people: d.headcount, fill: colors[i] }));
const movement = [["Jul", 4, 2], ["Aug", 6, 1], ["Sep", 3, 3], ["Oct", 7, 2], ["Nov", 5, 1], ["Dec", 2, 2]]
  .map(([month, joined, left]) => ({ month, joined, left }));
const leave = [["Jul", 18, 7, 9], ["Aug", 15, 9, 12], ["Sep", 12, 11, 8], ["Oct", 22, 6, 15], ["Nov", 17, 8, 19], ["Dec", 25, 10, 28]]
  .map(([month, casual, sick, earned]) => ({ month, casual, sick, earned }));
const total = headcount.reduce((sum, d) => sum + d.people, 0);

function Card({ title, children }) {
  return (
    <section className="an-card">
      <h2>{title}</h2>
      <ResponsiveContainer width="100%" height={260}>{children}</ResponsiveContainer>
    </section>
  );
}

export default function HRAnalytics() {
  return (
    <main className="an">
      <h1>Workflow analytics</h1>
      <div className="an-stats">
        <div><span>Employees</span><strong>{total}</strong></div>
        <div><span>Joined in 6 months</span><strong>{movement.reduce((s, m) => s + m.joined, 0)}</strong></div>
        <div><span>Left in 6 months</span><strong>{movement.reduce((s, m) => s + m.left, 0)}</strong></div>
        <div><span>Departments</span><strong>{departments.length}</strong></div>
      </div>

      <div className="an-grid">
        <Card title="Headcount by department">
          <BarChart data={headcount}>
            <CartesianGrid vertical={false} stroke="#DCE6DF" />
            <XAxis dataKey="name" />
            <YAxis width={32} />
            <Tooltip />
            <Bar dataKey="people" radius={[8, 8, 0, 0]} />
          </BarChart>
        </Card>
        <Card title="Team share">
          <PieChart>
            <Pie data={headcount} dataKey="people" nameKey="name" innerRadius={60} outerRadius={95} paddingAngle={3} />
            <Tooltip />
            <Legend />
          </PieChart>
        </Card>
        <Card title="Joiners and leavers">
          <AreaChart data={movement}>
            <CartesianGrid vertical={false} stroke="#DCE6DF" />
            <XAxis dataKey="month" />
            <YAxis width={32} />
            <Tooltip />
            <Legend />
            <Area type="monotone" dataKey="joined" name="Joined" stroke="#245E47" fill="#D8F59F" />
            <Area type="monotone" dataKey="left" name="Left" stroke="#912F22" fill="#FBE8E4" />
          </AreaChart>
        </Card>
        <Card title="Leave days by type">
          <BarChart data={leave}>
            <CartesianGrid vertical={false} stroke="#DCE6DF" />
            <XAxis dataKey="month" />
            <YAxis width={32} />
            <Tooltip />
            <Legend />
            <Bar stackId="a" dataKey="casual" name="Casual" fill="#245E47" />
            <Bar stackId="a" dataKey="sick" name="Sick" fill="#79BB9B" />
            <Bar stackId="a" dataKey="earned" name="Earned" fill="#D8F59F" />
          </BarChart>
        </Card>
      </div>

      <section className="an-card an-org">
        <h2>Org chart</h2>
        <div className="an-root">Northstar Studio</div>
        <ul>
          {departments.map((d) => (
            <li key={d.name}>
              <strong>{d.manager}</strong>
              <span>{d.name} · {d.headcount}</span>
              {d.employees.map((e) => <small key={e.id}>{e.name}</small>)}
            </li>
          ))}
        </ul>
      </section>
    </main>
  );
}