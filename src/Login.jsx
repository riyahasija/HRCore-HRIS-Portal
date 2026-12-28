import { useState } from "react";
import "./login.css";

// Sample accounts only. The backend will check real accounts and roles.
const accounts = [
  { role: "HR", name: "Asha Rao", email: "asha@example.com" },
  { role: "Manager", name: "Daniel Cole", email: "daniel@example.com" },
  { role: "Employee", name: "Maya Chen", email: "maya@example.com" },
];

const ready = ["Employee"];

export default function Login({ onSignIn }) {
  const [email, setEmail] = useState("maya@example.com");
  const [error, setError] = useState("");

  const signIn = (address) => {
    const account = accounts.find((a) => a.email === address.trim().toLowerCase());
    if (!account) return setError("No account uses that email. Choose a sample account below.");
    if (!ready.includes(account.role)) return setError(`The ${account.role} pages are not ready yet.`);
    onSignIn(account.role);
  };

  const submit = (event) => {
    event.preventDefault();
    signIn(email);
  };

  return (
    <main className="lg">
      <section className="lg-brand">
        <div className="lg-logo">
          <svg viewBox="0 0 34 34" aria-hidden="true"><rect width="34" height="34" rx="9" fill="#D8F59F"/><circle cx="17" cy="14" r="5" fill="#102C27"/><path d="M14 16h6l2 10H12z" fill="#102C27"/></svg>
          WorkSync
        </div>
        <svg className="lg-pic" viewBox="0 0 520 290" role="img" aria-label="Three roles pass through one access check and reach different parts of the app">
      <g fill="none" strokeWidth="3"><g stroke="#79BB9B"><path d="M140 65C195 65 200 145 230 145M140 145H230M140 225C195 225 200 145 230 145"/></g>
      <g stroke="#D8F59F"><path d="M290 145C320 145 330 45 380 45M290 145C330 145 330 112 380 112M290 145C330 145 330 179 380 179M290 145C320 145 330 246 380 246"/></g></g>
      <g fill="#0B221E"><rect y="42" width="140" height="46" rx="12"/><rect y="122" width="140" height="46" rx="12"/><rect y="202" width="140" height="46" rx="12"/></g>
      <g fill="#AED0BF"><text x="20" y="70">HR</text><text x="20" y="150">Manager</text><text x="20" y="230">Employee</text></g>
      <rect x="222" y="107" width="76" height="76" rx="20" fill="#D8F59F"/><circle cx="260" cy="138" r="11" fill="#102C27"/><path d="M254 142h12l5 24h-22z" fill="#102C27"/>
      <g fill="#245E47"><rect x="380" y="22" width="140" height="46" rx="12"/><rect x="380" y="89" width="140" height="46" rx="12"/><rect x="380" y="156" width="140" height="46" rx="12"/><rect x="380" y="223" width="140" height="46" rx="12"/></g>
      <g fill="#FFFFFF"><text x="396" y="50">Requests</text><text x="396" y="117">Reports</text><text x="396" y="184">Users</text><text x="396" y="251">Roles</text></g>
    </svg>
        <div>
          <h1>The right access for every role</h1>
          <p>Sign in once. Your role decides which pages you see and what you can do on them.</p>
        </div>
      </section>
      <section className="lg-sign">
        <div>
          <div>
            <h2>Sign in</h2>
            <p className="lg-muted">Use your work email to continue.</p>
          </div>
          <form onSubmit={submit}>
            <label>
              Work email
              <input type="email" required value={email} onChange={(e) => setEmail(e.target.value)} />
            </label>
            <label>
              Password
              <input type="password" autoComplete="off" placeholder="Leave blank in this prototype" />
            </label>
            {error && <p className="lg-error" role="alert">{error}</p>}
            <button className="lg-go">Sign in</button>
          </form>
          <p className="lg-muted">Sample accounts: choose one to try its role</p>
          <div className="lg-accounts">
            {accounts.map((a) => (
              <button type="button" key={a.role} onClick={() => signIn(a.email)}>
                {a.role}
                <span>{a.name}</span>
              </button>
            ))}
          </div>
        </div>
      </section>
    </main>
  );
}
