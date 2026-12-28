import { useEffect, useState } from "react";
import HROperations from "./HROperations.jsx";
import HREmployees from "./HREmployees.jsx";
import HRAddEmployee from "./HRAddEmployee.jsx";
import HROnboarding from "./HROnboarding.jsx";
import HROffboarding from "./HROffboarding.jsx";
import HRLeaveAdministration from "./HRLeaveAdministration.jsx";
import HRFinalLeaveReview from "./HRFinalLeaveReview.jsx";
import HRLeaveApproved from "./HRLeaveApproved.jsx";
import HRLeaveRejected from "./HRLeaveRejected.jsx";
import HRLeavePolicies from "./HRLeavePolicies.jsx";
import HRReimbursements from "./HRReimbursements.jsx";
import HRReimbursed from "./HRReimbursed.jsx";
import HRPayroll from "./HRPayroll.jsx";
import HRPayrollPreview from "./HRPayrollPreview.jsx";
import HRPayrollPublished from "./HRPayrollPublished.jsx";
import HRAuditLog from "./HRAuditLog.jsx";
import HRDepartments from "./HRDepartments.jsx";
import HROrgChart from "./HROrgChart.jsx";
import HRAssets from "./HRAssets.jsx";
import HRWorkforceAnalytics from "./HRWorkforceAnalytics.jsx";
import HREmployeeActive from "./HREmployeeActive.jsx";
import HROffboardingCompleted from "./HROffboardingCompleted.jsx";

const screens = {
  "hr-operations": [HROperations, 666],
  "hr-employees": [HREmployees, 719],
  "hr-add-employee": [HRAddEmployee, 548],
  "hr-onboarding": [HROnboarding, 527],
  "hr-offboarding": [HROffboarding, 527],
  "hr-leave-administration": [HRLeaveAdministration, 459],
  "hr-final-leave-review": [HRFinalLeaveReview, 714],
  "hr-leave-approved": [HRLeaveApproved, 540],
  "hr-leave-rejected": [HRLeaveRejected, 538],
  "hr-leave-policies": [HRLeavePolicies, 552],
  "hr-reimbursements": [HRReimbursements, 459],
  "hr-reimbursed": [HRReimbursed, 538],
  "hr-payroll": [HRPayroll, 582],
  "hr-payroll-preview": [HRPayrollPreview, 548],
  "hr-payroll-published": [HRPayrollPublished, 488],
  "hr-audit-log": [HRAuditLog, 615],
  "hr-departments": [HRDepartments, 609],
  "hr-org-chart": [HROrgChart, 677],
  "hr-assets": [HRAssets, 588],
  "hr-workforce-analytics": [HRWorkforceAnalytics, 700],
  "hr-employee-active": [HREmployeeActive, 527],
  "hr-offboarding-completed": [HROffboardingCompleted, 527],
};

const tabs = [["Overview", "operations"], ["Employees", "employees"], ["Departments", "departments"], ["Onboarding", "onboarding"], ["Offboarding", "offboarding"], ["Leave administration", "leave-administration"], ["Leave policies", "leave-policies"], ["Reimbursements", "reimbursements"], ["Payroll", "payroll"], ["Audit log", "audit-log"], ["Org chart", "org-chart"], ["Assets", "assets"], ["Workforce analytics", "workforce-analytics"]];
const links = {"Open leave queue": "leave-administration", "Open reimbursements": "reimbursements", "Open payroll": "payroll", "Add employee": "add-employee", "Departments and reporting lines": "departments", "Review offboarding": "offboarding", "Create employee and checklist": "onboarding", "Cancel": "employees", "View employees": "employees", "View offboarding": "offboarding", "Preview completed onboarding": "employee-active", "Check asset inventory": "assets", "Preview completed offboarding": "offboarding-completed", "Final review": "final-leave-review", "Approve leave": "leave-approved", "Reject leave": "leave-rejected", "Back to leave administration": "leave-administration", "Open audit log": "audit-log", "Record payout": "reimbursed", "Back to reimbursements": "reimbursements", "Preview run": "payroll-preview", "Publish payslips": "payroll-published", "Back to payroll": "payroll", "Explore org chart": "org-chart", "View departments": "departments"};
const sections = {"add-employee": "employees", "employee-active": "onboarding", "offboarding-completed": "offboarding", "final-leave-review": "leave-administration", "leave-approved": "leave-administration", "leave-rejected": "leave-administration", "reimbursed": "reimbursements", "payroll-preview": "payroll", "payroll-published": "payroll"};

const read = () => {
  const id = window.location.hash.slice(1);
  return screens[id] ? id : "hr-operations";
};

export default function HRApp() {
  const [id, setId] = useState(read);
  const [viewport, setViewport] = useState(document.documentElement.clientWidth);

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
  const active = sections[id.slice(3)] || id.slice(3);

  const go = (event) => {
    const el = event.target.closest("[data-go]");
    if (el && links[el.dataset.go]) window.location.hash = `hr-${links[el.dataset.go]}`;
  };

  return (
    <>
      <header className="topbar">
        <strong><b>✦</b> WorkSync HR</strong>
        <nav aria-label="HR workspace">
          {tabs.map(([label, tab]) => (
            <a key={tab} href={`#hr-${tab}`} aria-current={active === tab ? "page" : undefined}>
              {label}
            </a>
          ))}
        </nav>
      </header>
      <div style={{ height: height * scale, overflow: "hidden" }}>
        <main
          className="page"
          style={{ width: 1204, height, marginLeft: offset, transform: `scale(${scale})` }}
          onClick={go}
          onKeyDown={(e) => e.key === "Enter" && go(e)}
        >
          <Page />
        </main>
      </div>
    </>
  );
}
