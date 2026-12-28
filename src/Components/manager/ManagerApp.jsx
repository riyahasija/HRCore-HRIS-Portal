import { useEffect, useRef, useState } from "react";
import ManagerTeam from "./ManagerTeam.jsx";
import ManagerTeamOverview from "./ManagerTeamOverview.jsx";
import ManagerLeaveApprovals from "./ManagerLeaveApprovals.jsx";
import ManagerReviewLeave from "./ManagerReviewLeave.jsx";
import ManagerLeaveForwarded from "./ManagerLeaveForwarded.jsx";
import ManagerTeamCalendar from "./ManagerTeamCalendar.jsx";
import ManagerExpenseApprovals from "./ManagerExpenseApprovals.jsx";
import ManagerReviewClaim from "./ManagerReviewClaim.jsx";
import ManagerClaimApproved from "./ManagerClaimApproved.jsx";
import ManagerDirectReports from "./ManagerDirectReports.jsx";
import ManagerOnboarding from "./ManagerOnboarding.jsx";
import ManagerTeamAnalytics from "./ManagerTeamAnalytics.jsx";
import ManagerClaimRejected from "./ManagerClaimRejected.jsx";
import { HRModel, useTilt } from "../hr/HR3D.jsx";
import ManagerHero from "./ManagerHero.jsx";

const screens = {
  "mgr-team-overview": [ManagerTeamOverview, 666],
  "mgr-leave-approvals": [ManagerLeaveApprovals, 459],
  "mgr-review-leave": [ManagerReviewLeave, 666],
  "mgr-leave-forwarded": [ManagerLeaveForwarded, 488],
  "mgr-team-calendar": [ManagerTeamCalendar, 627],
  "mgr-expense-approvals": [ManagerExpenseApprovals, 459],
  "mgr-review-claim": [ManagerReviewClaim, 607],
  "mgr-claim-approved": [ManagerClaimApproved, 488],
  "mgr-direct-reports": [ManagerDirectReports, 516],
  "mgr-onboarding": [ManagerOnboarding, 468],
  "mgr-team-analytics": [ManagerTeamAnalytics, 496],
  "mgr-claim-rejected": [ManagerClaimRejected, 488],
};

const tabs = [["Overview", "team-overview"], ["Leave approvals", "leave-approvals"], ["Team calendar", "team-calendar"], ["Expense approvals", "expense-approvals"], ["Direct reports", "direct-reports"], ["Onboarding", "onboarding"], ["Team analytics", "team-analytics"]];
const links = {"Open leave approvals": "leave-approvals", "Open expense approvals": "expense-approvals", "Open team calendar": "team-calendar", "View team calendar": "team-calendar", "Review request": "review-leave", "Review Maya’s request": "review-leave", "Approve and send to HR": "leave-forwarded", "Back to approvals": "leave-approvals", "Review claim": "review-claim", "Approve claim": "claim-approved", "Reject claim": "claim-rejected", "Return to queue": "expense-approvals", "Back to expense approvals": "expense-approvals"};
const sections = {"review-leave": "leave-approvals", "leave-forwarded": "leave-approvals", "review-claim": "expense-approvals", "claim-approved": "expense-approvals", "claim-rejected": "expense-approvals"};

const read = () => {
  const id = window.location.hash.slice(1);
  return screens[id] ? id : "mgr-team-overview";
};

export default function ManagerApp() {
  const [id, setId] = useState(read);
  const [viewport, setViewport] = useState(document.documentElement.clientWidth);
  const content = useRef(null);
  useTilt(content);

  useEffect(() => {
    const onHash = () => setId(read());
    const onResize = () => setViewport(document.documentElement.clientWidth);
    window.addEventListener("hashchange", onHash);
    window.addEventListener("resize", onResize);
    return () => {
      window.removeEventListener("hashchange", onHash);
      window.removeEventListener("resize", onResize);
    };
  }, []);

  useEffect(() => {
    window.scrollTo(0, 0);
  }, [id]);

  const [Page, height] = screens[id];
  const scale = Math.min(1, viewport / 1204);
  const offset = Math.max(0, (viewport - 1204 * scale) / 2);
  const active = sections[id.slice(4)] || id.slice(4);

  const go = (event) => {
    const el = event.target.closest("[data-go]");
    if (el && links[el.dataset.go]) window.location.hash = `mgr-${links[el.dataset.go]}`;
  };

  return (
    <>
      <header className="topbar">
        <strong><b>✦</b> WorkSync Manager</strong>
        <nav aria-label="Manager workspace">
          {tabs.map(([label, tab]) => (
            <a key={tab} href={`#mgr-${tab}`} aria-current={active === tab ? "page" : undefined}>
              {label}
            </a>
          ))}
        </nav>
      </header>
      {id === "mgr-team-overview" && <ManagerHero />}
      <div className="hr3d" ref={content}>
        {id === "mgr-direct-reports" ? (
          <>
            <HRModel page="direct-reports" />
            <ManagerTeam />
          </>
        ) : (
          <div style={{ height: height * scale, overflow: "hidden" }}>
            <main
              className="page"
              style={{ width: 1204, height, marginLeft: offset, transform: `scale(${scale})` }}
              onClick={go}
              onKeyDown={(e) => e.key === "Enter" && go(e)}
            >
              <HRModel page={id.slice(4)} />
              <Page />
            </main>
          </div>
        )}
      </div>
    </>
  );
}