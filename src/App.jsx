import { useEffect, useRef, useState } from "react";
import "./style.css";
import ScrollHero from "./ScrollHero.jsx";
import Login from "./Login.jsx";
import { getName } from "./user.js";
import HRApp from "./components/hr/HRApp.jsx";
import ManagerApp from "./components/manager/ManagerApp.jsx";
import { HRModel, useTilt } from "./components/hr/HR3D.jsx";
import EmployeeAI from "./EmployeeAI.jsx";

const links = {
 "dashboard": "dashboard",
 "leave": "leave",
 "new leave": "new-leave",
 "leave blocked": "leave-blocked",
 "leave submitted": "leave-submitted",
 "expenses": "expenses",
 "new expense": "new-expense",
 "claim submitted": "claim-submitted",
 "payslips": "payslips",
 "payslip preview": "payslip-preview",
 "documents": "documents",
 "notifications": "notifications",
 "overview": "dashboard",
 "request leave": "new-leave",
 "submit request": "leave-submitted",
 "try a blocked request": "leave-blocked",
 "cancel": "dashboard",
 "employee": "dashboard",
 "open time off": "leave",
 "open expenses": "expenses",
 "open payslips": "payslips",
 "new claim": "new-expense",
 "submit claim": "claim-submitted",
 "edit request": "new-leave",
 "view payslip": "payslip-preview",
 "view payslips": "payslips",
 "view my leave": "leave",
 "back to my leave": "leave",
 "back to my expenses": "expenses",
 "back to payslips": "payslips"
};

function Dashboard() {
  return (
    <>
<div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "940px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "642px" }}><div className={"t brand"} style={{ left: "32px", top: "25px", width: "191px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"WORKSYNC / EMPLOYEE PORTAL"}</div>
<div className={""} style={{ left: "32px", top: "57px", width: "1140px", height: "71px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1146px", height: "46px", fontSize: "36px", fontWeight: "700" }}>{"Your work at a glance"}</div>
<div className={"t "} style={{ left: "0px", top: "52px", width: "1146px", height: "19px", fontSize: "13px", fontWeight: "500" }}>{"Check your leave, expenses, and pay."}</div>
</div>
<div className={""} style={{ left: "32px", top: "145px", width: "1140px", height: "121px" }}><div className={"card"} style={{ left: "0px", top: "0px", width: "370.667px", height: "121px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "334.667px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"CASUAL LEFT"}</div>
<div className={"t "} style={{ left: "21px", top: "41px", width: "334.667px", height: "37px", fontSize: "29px", fontWeight: "700" }}>{"6 days"}</div>
<div className={"t "} style={{ left: "21px", top: "83px", width: "334.667px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Of 10 allocated"}</div>
</div>
<div className={"card"} style={{ left: "384.667px", top: "0px", width: "370.667px", height: "121px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "334.667px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"OPEN CLAIMS"}</div>
<div className={"t "} style={{ left: "21px", top: "41px", width: "334.667px", height: "37px", fontSize: "29px", fontWeight: "700" }}>{"1"}</div>
<div className={"t "} style={{ left: "21px", top: "83px", width: "334.667px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Under review"}</div>
</div>
<div className={"card"} style={{ left: "769.333px", top: "0px", width: "370.667px", height: "121px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "334.667px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"LATEST NET PAY"}</div>
<div className={"t "} style={{ left: "21px", top: "41px", width: "334.667px", height: "37px", fontSize: "29px", fontWeight: "700" }}>{"₹68,680"}</div>
<div className={"t "} style={{ left: "21px", top: "83px", width: "334.667px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"November 2026"}</div>
</div>
</div>
<div className={"card"} style={{ left: "32px", top: "283px", width: "1140px", height: "143px" }}><div className={"card"} style={{ left: "0px", top: "0px", width: "370.667px", height: "143px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "334.667px", height: "23px", fontSize: "18px", fontWeight: "600" }}>{"Time off"}</div>
<div className={"t "} style={{ left: "21px", top: "53px", width: "334.667px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Check balances or start a request."}</div>
<div className={"btn"} style={{ left: "21px", top: "80px", width: "110px", height: "42px" }} data-go={"Open time off"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "12px", top: "12px", width: "92px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Open time off"}</div>
</div>
</div>
<div className={"card"} style={{ left: "384.667px", top: "0px", width: "370.667px", height: "143px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "334.667px", height: "23px", fontSize: "18px", fontWeight: "600" }}>{"Expenses"}</div>
<div className={"t "} style={{ left: "21px", top: "53px", width: "334.667px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Submit a receipt or check claim status."}</div>
<div className={"btn"} style={{ left: "21px", top: "80px", width: "122px", height: "42px" }} data-go={"Open expenses"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "12px", top: "12px", width: "104px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Open expenses"}</div>
</div>
</div>
<div className={"card"} style={{ left: "769.333px", top: "0px", width: "370.667px", height: "143px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "334.667px", height: "23px", fontSize: "18px", fontWeight: "600" }}>{"Payslips"}</div>
<div className={"t "} style={{ left: "21px", top: "53px", width: "334.667px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Review earnings and deductions."}</div>
<div className={"btn"} style={{ left: "21px", top: "80px", width: "114px", height: "42px" }} data-go={"Open payslips"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "12px", top: "12px", width: "96px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Open payslips"}</div>
</div>
</div>
</div>
<div className={"card"} style={{ left: "32px", top: "443px", width: "1140px", height: "167px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "138px", height: "25px", fontSize: "18px", fontWeight: "600" }}>{"Recent activity"}</div>
<div className={""} style={{ left: "21px", top: "59px", width: "1098px", height: "37px" }}><div className={"btn primary"} style={{ left: "0px", top: "5px", width: "25px", height: "27px" }} data-go={"01"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "6px", top: "6px", width: "19px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"01"}</div>
</div>
<div className={""} style={{ left: "35px", top: "0px", width: "1063px", height: "37px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1069px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Casual leave approved"}</div>
<div className={"t "} style={{ left: "0px", top: "20px", width: "1069px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"18 Dec 2026 · HR confirmed 1 day"}</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "109px", width: "1098px", height: "37px" }}><div className={"btn primary"} style={{ left: "0px", top: "5px", width: "27px", height: "27px" }} data-go={"02"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "6px", top: "6px", width: "21px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"02"}</div>
</div>
<div className={""} style={{ left: "37px", top: "0px", width: "1061px", height: "37px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1067px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"November payslip available"}</div>
<div className={"t "} style={{ left: "0px", top: "20px", width: "1067px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"03 Dec 2026 · Net pay ₹68,680"}</div>
</div>
</div>
</div>
</div>
</div>
    </>
  );
}

function Leave() {
  return (
    <>
<div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "940px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "630px" }}><div className={"t brand"} style={{ left: "32px", top: "25px", width: "191px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"WORKSYNC / EMPLOYEE PORTAL"}</div>
<div className={""} style={{ left: "32px", top: "57px", width: "1140px", height: "71px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1017px", height: "71px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1023px", height: "46px", fontSize: "36px", fontWeight: "700" }}>{"My leave"}</div>
<div className={"t "} style={{ left: "0px", top: "52px", width: "1023px", height: "19px", fontSize: "13px", fontWeight: "500" }}>{"Track your own balances, requests, and approvals."}</div>
</div>
<div className={"btn"} style={{ left: "1029px", top: "15.5px", width: "111px", height: "40px" }} data-go={"Request leave"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "11px", top: "11px", width: "95px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Request leave"}</div>
</div>
</div>
<div className={""} style={{ left: "32px", top: "145px", width: "1140px", height: "121px" }}><div className={"card"} style={{ left: "0px", top: "0px", width: "370.667px", height: "121px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "334.667px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"CASUAL"}</div>
<div className={"t "} style={{ left: "21px", top: "41px", width: "334.667px", height: "37px", fontSize: "29px", fontWeight: "700" }}>{"6 days"}</div>
<div className={"t "} style={{ left: "21px", top: "83px", width: "334.667px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"10 days allocated"}</div>
</div>
<div className={"card"} style={{ left: "384.667px", top: "0px", width: "370.667px", height: "121px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "334.667px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"SICK"}</div>
<div className={"t "} style={{ left: "21px", top: "41px", width: "334.667px", height: "37px", fontSize: "29px", fontWeight: "700" }}>{"8 days"}</div>
<div className={"t "} style={{ left: "21px", top: "83px", width: "334.667px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"8 days allocated"}</div>
</div>
<div className={"card"} style={{ left: "769.333px", top: "0px", width: "370.667px", height: "121px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "334.667px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"EARNED"}</div>
<div className={"t "} style={{ left: "21px", top: "41px", width: "334.667px", height: "37px", fontSize: "29px", fontWeight: "700" }}>{"12 days"}</div>
<div className={"t "} style={{ left: "21px", top: "83px", width: "334.667px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"15 days allocated"}</div>
</div>
</div>
<div className={"card"} style={{ left: "32px", top: "283px", width: "1140px", height: "315px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "125px", height: "25px", fontSize: "18px", fontWeight: "600" }}>{"Leave history"}</div>
<div className={"thead"} style={{ left: "21px", top: "59px", width: "1098px", height: "33px" }}><div className={""} style={{ left: "9px", top: "9px", width: "262.5px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"TYPE"}</div>
</div>
<div className={""} style={{ left: "281.5px", top: "9px", width: "262.5px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"DATES"}</div>
</div>
<div className={""} style={{ left: "554px", top: "9px", width: "262.5px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"DAYS"}</div>
</div>
<div className={""} style={{ left: "826.5px", top: "9px", width: "262.5px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"STATUS"}</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "105px", width: "1098px", height: "45px" }}><div className={""} style={{ left: "9px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Casual"}</div>
</div>
<div className={""} style={{ left: "281.5px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"18 Dec 2026"}</div>
</div>
<div className={""} style={{ left: "554px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"1"}</div>
</div>
<div className={""} style={{ left: "826.5px", top: "9px", width: "262.5px", height: "27px" }}><div className={"pill ok"} style={{ left: "0px", top: "0px", width: "81px", height: "27px" }}><div className={"t good"} style={{ left: "6px", top: "6px", width: "75px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"HR approved"}</div>
</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "163px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "177px", width: "1098px", height: "45px" }}><div className={""} style={{ left: "9px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Earned"}</div>
</div>
<div className={""} style={{ left: "281.5px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"23–24 Nov 2026"}</div>
</div>
<div className={""} style={{ left: "554px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"2"}</div>
</div>
<div className={""} style={{ left: "826.5px", top: "9px", width: "262.5px", height: "27px" }}><div className={"pill ok"} style={{ left: "0px", top: "0px", width: "81px", height: "27px" }}><div className={"t good"} style={{ left: "6px", top: "6px", width: "75px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"HR approved"}</div>
</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "235px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "249px", width: "1098px", height: "45px" }}><div className={""} style={{ left: "9px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Sick"}</div>
</div>
<div className={""} style={{ left: "281.5px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"06 Oct 2026"}</div>
</div>
<div className={""} style={{ left: "554px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"1"}</div>
</div>
<div className={""} style={{ left: "826.5px", top: "9px", width: "262.5px", height: "27px" }}><div className={"pill bad"} style={{ left: "0px", top: "0px", width: "59px", height: "27px" }}><div className={"t bad-t"} style={{ left: "6px", top: "6px", width: "53px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"Rejected"}</div>
</div>
</div>
</div>
</div>
</div>
</div>
    </>
  );
}

function NewLeave() {
  return (
    <>
<div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "940px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "508px" }}><div className={"t brand"} style={{ left: "32px", top: "25px", width: "191px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"WORKSYNC / EMPLOYEE PORTAL"}</div>
<div className={""} style={{ left: "32px", top: "57px", width: "1140px", height: "71px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1140px", height: "71px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1146px", height: "46px", fontSize: "36px", fontWeight: "700" }}>{"Request leave"}</div>
<div className={"t "} style={{ left: "0px", top: "52px", width: "1146px", height: "19px", fontSize: "13px", fontWeight: "500" }}>{"Submit the prefilled request or preview a blocked scenario."}</div>
</div>
</div>
<div className={"card"} style={{ left: "32px", top: "145px", width: "1140px", height: "331px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "122px", height: "25px", fontSize: "18px", fontWeight: "600" }}>{"Leave details"}</div>
<div className={""} style={{ left: "21px", top: "59px", width: "1098px", height: "62px" }}><div className={"card"} style={{ left: "0px", top: "0px", width: "542px", height: "62px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "548px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Leave type"}</div>
<div className={"field"} style={{ left: "0px", top: "22px", width: "542px", height: "40px" }}><div className={"t "} style={{ left: "11px", top: "11px", width: "526px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Casual leave · 2 working days"}</div>
</div>
</div>
<div className={"card"} style={{ left: "556px", top: "0px", width: "542px", height: "62px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "548px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Dates"}</div>
<div className={"field"} style={{ left: "0px", top: "22px", width: "542px", height: "40px" }}><div className={"t "} style={{ left: "11px", top: "11px", width: "526px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"19–20 Jan 2027"}</div>
</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "134px", width: "1098px", height: "62px" }}><div className={"card"} style={{ left: "0px", top: "0px", width: "1098px", height: "62px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1104px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Allowance"}</div>
<div className={"field"} style={{ left: "0px", top: "22px", width: "1098px", height: "40px" }}><div className={"t "} style={{ left: "11px", top: "11px", width: "1082px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"6 casual days available"}</div>
</div>
</div>
</div>
<div className={"note bad"} style={{ left: "21px", top: "209px", width: "1098px", height: "46px" }}><div className={"t "} style={{ left: "14px", top: "14px", width: "1076px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"2 days requested. Sam Patel is out on 20 Jan; your manager will see the team overlap warning."}</div>
</div>
<div className={""} style={{ left: "21px", top: "268px", width: "1098px", height: "42px" }}><div className={"btn primary"} style={{ left: "0px", top: "1px", width: "119px", height: "40px" }} data-go={"Submit request"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "11px", top: "11px", width: "103px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Submit request"}</div>
</div>
<div className={"btn"} style={{ left: "129px", top: "0px", width: "161px", height: "42px" }} data-go={"Try a blocked request"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "12px", top: "12px", width: "143px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Try a blocked request"}</div>
</div>
<div className={"btn"} style={{ left: "300px", top: "0px", width: "68px", height: "42px" }} data-go={"Cancel"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "12px", top: "12px", width: "50px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Cancel"}</div>
</div>
</div>
</div>
</div>
</div>
    </>
  );
}

function LeaveBlocked() {
  return (
    <>
<div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "940px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "506px" }}><div className={"t brand"} style={{ left: "32px", top: "25px", width: "191px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"WORKSYNC / EMPLOYEE PORTAL"}</div>
<div className={""} style={{ left: "32px", top: "57px", width: "1140px", height: "71px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1140px", height: "71px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1146px", height: "46px", fontSize: "36px", fontWeight: "700" }}>{"Leave request blocked"}</div>
<div className={"t "} style={{ left: "0px", top: "52px", width: "1146px", height: "19px", fontSize: "13px", fontWeight: "500" }}>{"No request was created and your balance has not changed."}</div>
</div>
</div>
<div className={"card"} style={{ left: "32px", top: "145px", width: "1140px", height: "329px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "128px", height: "25px", fontSize: "18px", fontWeight: "600" }}>{"Policy checks"}</div>
<div className={""} style={{ left: "21px", top: "59px", width: "1098px", height: "62px" }}><div className={"card"} style={{ left: "0px", top: "0px", width: "542px", height: "62px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "548px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Selected dates"}</div>
<div className={"field"} style={{ left: "0px", top: "22px", width: "542px", height: "40px" }}><div className={"t "} style={{ left: "11px", top: "11px", width: "526px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"18–27 Jan 2027 · 8 weekdays"}</div>
</div>
</div>
<div className={"card"} style={{ left: "556px", top: "0px", width: "542px", height: "62px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "548px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Casual balance"}</div>
<div className={"field"} style={{ left: "0px", top: "22px", width: "542px", height: "40px" }}><div className={"t "} style={{ left: "11px", top: "11px", width: "526px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"6 days available"}</div>
</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "134px", width: "1098px", height: "62px" }}><div className={"card"} style={{ left: "0px", top: "0px", width: "1098px", height: "62px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1104px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Existing request"}</div>
<div className={"field"} style={{ left: "0px", top: "22px", width: "1098px", height: "40px" }}><div className={"t "} style={{ left: "11px", top: "11px", width: "1082px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"21 Jan 2027 · Sick leave pending"}</div>
</div>
</div>
</div>
<div className={"note bad"} style={{ left: "21px", top: "209px", width: "1098px", height: "46px" }}><div className={"t "} style={{ left: "14px", top: "14px", width: "1076px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"8 days exceeds your 6-day balance. The dates also overlap your pending sick leave."}</div>
</div>
<div className={""} style={{ left: "21px", top: "268px", width: "1098px", height: "40px" }}><div className={"btn primary"} style={{ left: "0px", top: "0px", width: "99px", height: "40px" }} data-go={"Edit request"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "11px", top: "11px", width: "83px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Edit request"}</div>
</div>
</div>
</div>
</div>
</div>
    </>
  );
}

function LeaveSubmitted() {
  return (
    <>
<div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "940px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "514px" }}><div className={"t brand"} style={{ left: "32px", top: "25px", width: "191px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"WORKSYNC / EMPLOYEE PORTAL"}</div>
<div className={""} style={{ left: "32px", top: "57px", width: "1140px", height: "71px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1140px", height: "71px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1146px", height: "46px", fontSize: "36px", fontWeight: "700" }}>{"Leave request submitted"}</div>
<div className={"t "} style={{ left: "0px", top: "52px", width: "1146px", height: "19px", fontSize: "13px", fontWeight: "500" }}>{"Your manager reviews it first. HR makes the final decision."}</div>
</div>
</div>
<div className={"note "} style={{ left: "32px", top: "145px", width: "1140px", height: "46px" }}><div className={"t "} style={{ left: "14px", top: "14px", width: "1118px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"LV-1048 · Pending manager approval"}</div>
</div>
<div className={"card"} style={{ left: "32px", top: "208px", width: "1140px", height: "217px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "125px", height: "25px", fontSize: "18px", fontWeight: "600" }}>{"Approval trail"}</div>
<div className={""} style={{ left: "21px", top: "59px", width: "1098px", height: "37px" }}><div className={"btn primary"} style={{ left: "0px", top: "5px", width: "25px", height: "27px" }} data-go={"01"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "6px", top: "6px", width: "19px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"01"}</div>
</div>
<div className={""} style={{ left: "35px", top: "0px", width: "1063px", height: "37px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1069px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{`Submitted · ${getName()}`}</div>
<div className={"t "} style={{ left: "0px", top: "20px", width: "1069px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"11 Jan 2027, 09:14 IST · Pending"}</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "109px", width: "1098px", height: "37px" }}><div className={"btn primary"} style={{ left: "0px", top: "5px", width: "27px", height: "27px" }} data-go={"02"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "6px", top: "6px", width: "21px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"02"}</div>
</div>
<div className={""} style={{ left: "37px", top: "0px", width: "1061px", height: "37px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1067px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Manager review"}</div>
<div className={"t "} style={{ left: "0px", top: "20px", width: "1067px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Waiting for Jordan Lee"}</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "159px", width: "1098px", height: "37px" }}><div className={"btn primary"} style={{ left: "0px", top: "5px", width: "27px", height: "27px" }} data-go={"03"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "6px", top: "6px", width: "21px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"03"}</div>
</div>
<div className={""} style={{ left: "37px", top: "0px", width: "1061px", height: "37px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1067px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Final decision"}</div>
<div className={"t "} style={{ left: "0px", top: "20px", width: "1067px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Waiting for HR"}</div>
</div>
</div>
</div>
<div className={""} style={{ left: "32px", top: "442px", width: "1140px", height: "40px" }}><div className={"btn primary"} style={{ left: "0px", top: "0px", width: "128px", height: "40px" }} data-go={"Back to my leave"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "11px", top: "11px", width: "112px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Back to my leave"}</div>
</div>
</div>
</div>
</div>
    </>
  );
}

function Expenses() {
  return (
    <>
<div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "940px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "630px" }}><div className={"t brand"} style={{ left: "32px", top: "25px", width: "191px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"WORKSYNC / EMPLOYEE PORTAL"}</div>
<div className={""} style={{ left: "32px", top: "57px", width: "1140px", height: "71px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1041px", height: "71px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1047px", height: "46px", fontSize: "36px", fontWeight: "700" }}>{"My expenses"}</div>
<div className={"t "} style={{ left: "0px", top: "52px", width: "1047px", height: "19px", fontSize: "13px", fontWeight: "500" }}>{"Track your own reimbursement claims and receipts."}</div>
</div>
<div className={"btn"} style={{ left: "1053px", top: "15.5px", width: "87px", height: "40px" }} data-go={"New claim"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "11px", top: "11px", width: "71px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"New claim"}</div>
</div>
</div>
<div className={""} style={{ left: "32px", top: "145px", width: "1140px", height: "121px" }}><div className={"card"} style={{ left: "0px", top: "0px", width: "370.667px", height: "121px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "334.667px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"AWAITING REVIEW"}</div>
<div className={"t "} style={{ left: "21px", top: "41px", width: "334.667px", height: "37px", fontSize: "29px", fontWeight: "700" }}>{"₹1,480"}</div>
<div className={"t "} style={{ left: "21px", top: "83px", width: "334.667px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"One submitted claim"}</div>
</div>
<div className={"card"} style={{ left: "384.667px", top: "0px", width: "370.667px", height: "121px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "334.667px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"REIMBURSED THIS MONTH"}</div>
<div className={"t "} style={{ left: "21px", top: "41px", width: "334.667px", height: "37px", fontSize: "29px", fontWeight: "700" }}>{"₹900"}</div>
<div className={"t "} style={{ left: "21px", top: "83px", width: "334.667px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"One paid claim"}</div>
</div>
<div className={"card"} style={{ left: "769.333px", top: "0px", width: "370.667px", height: "121px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "334.667px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"DRAFTS"}</div>
<div className={"t "} style={{ left: "21px", top: "41px", width: "334.667px", height: "37px", fontSize: "29px", fontWeight: "700" }}>{"0"}</div>
<div className={"t "} style={{ left: "21px", top: "83px", width: "334.667px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"No unsubmitted claims"}</div>
</div>
</div>
<div className={"card"} style={{ left: "32px", top: "283px", width: "1140px", height: "315px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "123px", height: "25px", fontSize: "18px", fontWeight: "600" }}>{"Claim history"}</div>
<div className={"thead"} style={{ left: "21px", top: "59px", width: "1098px", height: "33px" }}><div className={""} style={{ left: "9px", top: "9px", width: "262.5px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"CLAIM"}</div>
</div>
<div className={""} style={{ left: "281.5px", top: "9px", width: "262.5px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"CATEGORY"}</div>
</div>
<div className={""} style={{ left: "554px", top: "9px", width: "262.5px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"AMOUNT"}</div>
</div>
<div className={""} style={{ left: "826.5px", top: "9px", width: "262.5px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"STATUS"}</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "105px", width: "1098px", height: "45px" }}><div className={""} style={{ left: "9px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"EX-2084"}</div>
</div>
<div className={""} style={{ left: "281.5px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Travel"}</div>
</div>
<div className={""} style={{ left: "554px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹1,480"}</div>
</div>
<div className={""} style={{ left: "826.5px", top: "9px", width: "262.5px", height: "27px" }}><div className={"pill warn"} style={{ left: "0px", top: "0px", width: "68px", height: "27px" }}><div className={"t "} style={{ left: "6px", top: "6px", width: "62px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"Submitted"}</div>
</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "163px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "177px", width: "1098px", height: "45px" }}><div className={""} style={{ left: "9px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"EX-2032"}</div>
</div>
<div className={""} style={{ left: "281.5px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Meals"}</div>
</div>
<div className={""} style={{ left: "554px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹900"}</div>
</div>
<div className={""} style={{ left: "826.5px", top: "9px", width: "262.5px", height: "27px" }}><div className={"pill ok"} style={{ left: "0px", top: "0px", width: "76px", height: "27px" }}><div className={"t "} style={{ left: "6px", top: "6px", width: "70px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"Reimbursed"}</div>
</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "235px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "249px", width: "1098px", height: "45px" }}><div className={""} style={{ left: "9px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"EX-1989"}</div>
</div>
<div className={""} style={{ left: "281.5px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Equipment"}</div>
</div>
<div className={""} style={{ left: "554px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹2,750"}</div>
</div>
<div className={""} style={{ left: "826.5px", top: "9px", width: "262.5px", height: "27px" }}><div className={"pill bad"} style={{ left: "0px", top: "0px", width: "59px", height: "27px" }}><div className={"t bad-t"} style={{ left: "6px", top: "6px", width: "53px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"Rejected"}</div>
</div>
</div>
</div>
</div>
</div>
</div>
    </>
  );
}

function NewExpense() {
  return (
    <>
<div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "940px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "508px" }}><div className={"t brand"} style={{ left: "32px", top: "25px", width: "191px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"WORKSYNC / EMPLOYEE PORTAL"}</div>
<div className={""} style={{ left: "32px", top: "57px", width: "1140px", height: "71px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1140px", height: "71px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1146px", height: "46px", fontSize: "36px", fontWeight: "700" }}>{"Submit an expense"}</div>
<div className={"t "} style={{ left: "0px", top: "52px", width: "1146px", height: "19px", fontSize: "13px", fontWeight: "500" }}>{"Add a category, amount, date, and receipt."}</div>
</div>
</div>
<div className={"card"} style={{ left: "32px", top: "145px", width: "1140px", height: "331px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "120px", height: "25px", fontSize: "18px", fontWeight: "600" }}>{"Claim details"}</div>
<div className={""} style={{ left: "21px", top: "59px", width: "1098px", height: "62px" }}><div className={"card"} style={{ left: "0px", top: "0px", width: "542px", height: "62px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "548px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Category"}</div>
<div className={"field"} style={{ left: "0px", top: "22px", width: "542px", height: "40px" }}><div className={"t "} style={{ left: "11px", top: "11px", width: "526px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Travel"}</div>
</div>
</div>
<div className={"card"} style={{ left: "556px", top: "0px", width: "542px", height: "62px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "548px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Amount"}</div>
<div className={"field"} style={{ left: "0px", top: "22px", width: "542px", height: "40px" }}><div className={"t "} style={{ left: "11px", top: "11px", width: "526px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹1,480"}</div>
</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "134px", width: "1098px", height: "62px" }}><div className={"card"} style={{ left: "0px", top: "0px", width: "542px", height: "62px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "548px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Expense date"}</div>
<div className={"field"} style={{ left: "0px", top: "22px", width: "542px", height: "40px" }}><div className={"t "} style={{ left: "11px", top: "11px", width: "526px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"08 Jan 2027"}</div>
</div>
</div>
<div className={"card"} style={{ left: "556px", top: "0px", width: "542px", height: "62px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "548px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Receipt"}</div>
<div className={"field"} style={{ left: "0px", top: "22px", width: "542px", height: "40px" }}><div className={"t "} style={{ left: "11px", top: "11px", width: "526px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"airport-cab.pdf · Sample attachment"}</div>
</div>
</div>
</div>
<div className={"note "} style={{ left: "21px", top: "209px", width: "1098px", height: "46px" }}><div className={"t "} style={{ left: "14px", top: "14px", width: "1076px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Sample receipt attached. Submitting sends the claim to your manager."}</div>
</div>
<div className={""} style={{ left: "21px", top: "268px", width: "1098px", height: "42px" }}><div className={"btn primary"} style={{ left: "0px", top: "1px", width: "104px", height: "40px" }} data-go={"Submit claim"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "11px", top: "11px", width: "88px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Submit claim"}</div>
</div>
<div className={"btn"} style={{ left: "114px", top: "0px", width: "68px", height: "42px" }} data-go={"Cancel"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "12px", top: "12px", width: "50px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Cancel"}</div>
</div>
</div>
</div>
</div>
</div>
    </>
  );
}

function ClaimSubmitted() {
  return (
    <>
<div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "940px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "514px" }}><div className={"t brand"} style={{ left: "32px", top: "25px", width: "191px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"WORKSYNC / EMPLOYEE PORTAL"}</div>
<div className={""} style={{ left: "32px", top: "57px", width: "1140px", height: "71px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1140px", height: "71px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1146px", height: "46px", fontSize: "36px", fontWeight: "700" }}>{"Expense claim submitted"}</div>
<div className={"t "} style={{ left: "0px", top: "52px", width: "1146px", height: "19px", fontSize: "13px", fontWeight: "500" }}>{"Your manager can now review your receipt."}</div>
</div>
</div>
<div className={"note ok"} style={{ left: "32px", top: "145px", width: "1140px", height: "46px" }}><div className={"t "} style={{ left: "14px", top: "14px", width: "1118px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"EX-2084 · Submitted to Jordan Lee for review"}</div>
</div>
<div className={"card"} style={{ left: "32px", top: "208px", width: "1140px", height: "217px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "132px", height: "25px", fontSize: "18px", fontWeight: "600" }}>{"Claim timeline"}</div>
<div className={""} style={{ left: "21px", top: "59px", width: "1098px", height: "37px" }}><div className={"btn primary"} style={{ left: "0px", top: "5px", width: "25px", height: "27px" }} data-go={"01"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "6px", top: "6px", width: "19px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"01"}</div>
</div>
<div className={""} style={{ left: "35px", top: "0px", width: "1063px", height: "37px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1069px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{`Submitted · ${getName()}`}</div>
<div className={"t "} style={{ left: "0px", top: "20px", width: "1069px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"11 Jan 2027, 09:30 IST"}</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "109px", width: "1098px", height: "37px" }}><div className={"btn primary"} style={{ left: "0px", top: "5px", width: "27px", height: "27px" }} data-go={"02"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "6px", top: "6px", width: "21px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"02"}</div>
</div>
<div className={""} style={{ left: "37px", top: "0px", width: "1061px", height: "37px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1067px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Manager review"}</div>
<div className={"t warn"} style={{ left: "0px", top: "20px", width: "1067px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"Pending"}</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "159px", width: "1098px", height: "37px" }}><div className={"btn primary"} style={{ left: "0px", top: "5px", width: "27px", height: "27px" }} data-go={"03"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "6px", top: "6px", width: "21px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"03"}</div>
</div>
<div className={""} style={{ left: "37px", top: "0px", width: "1061px", height: "37px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1067px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Reimbursement"}</div>
<div className={"t "} style={{ left: "0px", top: "20px", width: "1067px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"After approval and payment"}</div>
</div>
</div>
</div>
<div className={""} style={{ left: "32px", top: "442px", width: "1140px", height: "40px" }}><div className={"btn primary"} style={{ left: "0px", top: "0px", width: "155px", height: "40px" }} data-go={"Back to my expenses"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "11px", top: "11px", width: "139px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Back to my expenses"}</div>
</div>
</div>
</div>
</div>
    </>
  );
}

function Payslips() {
  return (
    <>
<div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "940px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "426px" }}><div className={"t brand"} style={{ left: "32px", top: "25px", width: "191px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"WORKSYNC / EMPLOYEE PORTAL"}</div>
<div className={""} style={{ left: "32px", top: "57px", width: "1140px", height: "71px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1140px", height: "71px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1146px", height: "46px", fontSize: "36px", fontWeight: "700" }}>{"My payslips"}</div>
<div className={"t "} style={{ left: "0px", top: "52px", width: "1146px", height: "19px", fontSize: "13px", fontWeight: "500" }}>{"Only you and authorized HR staff can see these records."}</div>
</div>
</div>
<div className={"card"} style={{ left: "32px", top: "145px", width: "1140px", height: "249px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "164px", height: "25px", fontSize: "18px", fontWeight: "600" }}>{"Available payslips"}</div>
<div className={"thead"} style={{ left: "21px", top: "59px", width: "1098px", height: "33px" }}><div className={""} style={{ left: "9px", top: "9px", width: "145.714px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"PERIOD"}</div>
</div>
<div className={""} style={{ left: "164.714px", top: "9px", width: "145.714px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"BASE PAY"}</div>
</div>
<div className={""} style={{ left: "320.429px", top: "9px", width: "145.714px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"LOP"}</div>
</div>
<div className={""} style={{ left: "476.143px", top: "9px", width: "145.714px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"REIMB."}</div>
</div>
<div className={""} style={{ left: "631.857px", top: "9px", width: "145.714px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"DEDUCTIONS"}</div>
</div>
<div className={""} style={{ left: "787.571px", top: "9px", width: "145.714px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"NET PAY"}</div>
</div>
<div className={""} style={{ left: "943.286px", top: "9px", width: "145.714px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "50px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"ACTION"}</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "105px", width: "1098px", height: "60px" }}><div className={""} style={{ left: "9px", top: "21px", width: "145.714px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Nov 2026"}</div>
</div>
<div className={""} style={{ left: "164.714px", top: "21px", width: "145.714px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹72,000"}</div>
</div>
<div className={""} style={{ left: "320.429px", top: "21px", width: "145.714px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹0"}</div>
</div>
<div className={""} style={{ left: "476.143px", top: "21px", width: "145.714px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹1,480"}</div>
</div>
<div className={""} style={{ left: "631.857px", top: "21px", width: "145.714px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"−₹4,800"}</div>
</div>
<div className={""} style={{ left: "787.571px", top: "21px", width: "145.714px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹68,680"}</div>
</div>
<div className={""} style={{ left: "943.286px", top: "9px", width: "145.714px", height: "42px" }}><div className={"btn primary"} style={{ left: "0px", top: "0px", width: "104px", height: "42px" }} data-go={"View payslip"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "12px", top: "12px", width: "86px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"View payslip"}</div>
</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "178px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "192px", width: "1098px", height: "36px" }}><div className={""} style={{ left: "9px", top: "9px", width: "145.714px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Oct 2026"}</div>
</div>
<div className={""} style={{ left: "164.714px", top: "9px", width: "145.714px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹72,000"}</div>
</div>
<div className={""} style={{ left: "320.429px", top: "9px", width: "145.714px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"−₹3,000"}</div>
</div>
<div className={""} style={{ left: "476.143px", top: "9px", width: "145.714px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹0"}</div>
</div>
<div className={""} style={{ left: "631.857px", top: "9px", width: "145.714px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"−₹4,800"}</div>
</div>
<div className={""} style={{ left: "787.571px", top: "9px", width: "145.714px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "151.714px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹64,200"}</div>
</div>
<div className={""} style={{ left: "943.286px", top: "10.5px", width: "145.714px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "17px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"—"}</div>
</div>
</div>
</div>
</div>
</div>
    </>
  );
}

function PayslipPreview() {
  return (
    <>
<div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "940px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "776px" }}><div className={"t brand"} style={{ left: "32px", top: "25px", width: "191px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"WORKSYNC / EMPLOYEE PORTAL"}</div>
<div className={""} style={{ left: "32px", top: "57px", width: "1140px", height: "71px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1140px", height: "71px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1146px", height: "46px", fontSize: "36px", fontWeight: "700" }}>{"November 2026 payslip"}</div>
<div className={"t "} style={{ left: "0px", top: "52px", width: "1146px", height: "19px", fontSize: "13px", fontWeight: "500" }}>{`Personal payroll statement · ${getName()} · EMP-0142`}</div>
</div>
</div>
<div className={"card"} style={{ left: "32px", top: "145px", width: "1140px", height: "540px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "317px", height: "25px", fontSize: "18px", fontWeight: "600" }}>{"Northstar Studio / Monthly payslip"}</div>
<div className={"thead"} style={{ left: "21px", top: "59px", width: "1098px", height: "33px" }}><div className={""} style={{ left: "9px", top: "9px", width: "535px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"COMPONENT"}</div>
</div>
<div className={""} style={{ left: "554px", top: "9px", width: "535px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"AMOUNT"}</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "105px", width: "1098px", height: "36px" }}><div className={""} style={{ left: "9px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Employee"}</div>
</div>
<div className={""} style={{ left: "554px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{`${getName()} · EMP-0142`}</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "154px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "168px", width: "1098px", height: "36px" }}><div className={""} style={{ left: "9px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Pay period"}</div>
</div>
<div className={""} style={{ left: "554px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"01–30 November 2026"}</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "217px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "231px", width: "1098px", height: "36px" }}><div className={""} style={{ left: "9px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Base salary"}</div>
</div>
<div className={""} style={{ left: "554px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹72,000"}</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "280px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "294px", width: "1098px", height: "36px" }}><div className={""} style={{ left: "9px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Unpaid leave (LOP)"}</div>
</div>
<div className={""} style={{ left: "554px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹0"}</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "343px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "357px", width: "1098px", height: "36px" }}><div className={""} style={{ left: "9px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Approved reimbursements"}</div>
</div>
<div className={""} style={{ left: "554px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"+₹1,480"}</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "406px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "420px", width: "1098px", height: "36px" }}><div className={""} style={{ left: "9px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Basic deductions"}</div>
</div>
<div className={""} style={{ left: "554px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"−₹4,800"}</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "469px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "483px", width: "1098px", height: "36px" }}><div className={""} style={{ left: "9px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Net pay"}</div>
</div>
<div className={""} style={{ left: "554px", top: "9px", width: "535px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "541px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"₹68,680"}</div>
</div>
</div>
</div>
<div className={""} style={{ left: "32px", top: "702px", width: "1140px", height: "42px" }}><div className={"btn primary"} style={{ left: "0px", top: "0px", width: "127px", height: "42px" }} data-go={"Back to payslips"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "12px", top: "12px", width: "109px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Back to payslips"}</div>
</div>
</div>
</div>
</div>
    </>
  );
}

function Documents() {
  return (
    <>
<div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "940px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "492px" }}><div className={"t brand"} style={{ left: "32px", top: "25px", width: "191px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"WORKSYNC / EMPLOYEE PORTAL"}</div>
<div className={""} style={{ left: "32px", top: "57px", width: "1140px", height: "71px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1140px", height: "71px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1146px", height: "46px", fontSize: "36px", fontWeight: "700" }}>{"Document vault"}</div>
<div className={"t "} style={{ left: "0px", top: "52px", width: "1146px", height: "19px", fontSize: "13px", fontWeight: "500" }}>{"View your private employment documents and verification status."}</div>
</div>
</div>
<div className={"card"} style={{ left: "32px", top: "145px", width: "1140px", height: "315px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "188px", height: "25px", fontSize: "18px", fontWeight: "600" }}>{"Personal documents"}</div>
<div className={"thead"} style={{ left: "21px", top: "59px", width: "1098px", height: "33px" }}><div className={""} style={{ left: "9px", top: "9px", width: "262.5px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"DOCUMENT"}</div>
</div>
<div className={""} style={{ left: "281.5px", top: "9px", width: "262.5px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"CATEGORY"}</div>
</div>
<div className={""} style={{ left: "554px", top: "9px", width: "262.5px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"UPDATED"}</div>
</div>
<div className={""} style={{ left: "826.5px", top: "9px", width: "262.5px", height: "15px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"STATUS"}</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "105px", width: "1098px", height: "45px" }}><div className={""} style={{ left: "9px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Employment agreement"}</div>
</div>
<div className={""} style={{ left: "281.5px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Employment"}</div>
</div>
<div className={""} style={{ left: "554px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"02 Jun 2024"}</div>
</div>
<div className={""} style={{ left: "826.5px", top: "9px", width: "262.5px", height: "27px" }}><div className={"pill ok"} style={{ left: "0px", top: "0px", width: "54px", height: "27px" }}><div className={"t "} style={{ left: "6px", top: "6px", width: "48px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"Verified"}</div>
</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "163px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "177px", width: "1098px", height: "45px" }}><div className={""} style={{ left: "9px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Identity verification"}</div>
</div>
<div className={""} style={{ left: "281.5px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Onboarding"}</div>
</div>
<div className={""} style={{ left: "554px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"03 Jun 2024"}</div>
</div>
<div className={""} style={{ left: "826.5px", top: "9px", width: "262.5px", height: "27px" }}><div className={"pill ok"} style={{ left: "0px", top: "0px", width: "54px", height: "27px" }}><div className={"t "} style={{ left: "6px", top: "6px", width: "48px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"Verified"}</div>
</div>
</div>
</div>
<div className={"rule"} style={{ left: "21px", top: "235px", width: "1098px", height: "1px" }}></div>
<div className={""} style={{ left: "21px", top: "249px", width: "1098px", height: "45px" }}><div className={""} style={{ left: "9px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Benefits enrollment"}</div>
</div>
<div className={""} style={{ left: "281.5px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Benefits"}</div>
</div>
<div className={""} style={{ left: "554px", top: "13.5px", width: "262.5px", height: "18px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "268.5px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"09 Jan 2027"}</div>
</div>
<div className={""} style={{ left: "826.5px", top: "9px", width: "262.5px", height: "27px" }}><div className={"pill warn"} style={{ left: "0px", top: "0px", width: "56px", height: "27px" }}><div className={"t warn"} style={{ left: "6px", top: "6px", width: "50px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"Pending"}</div>
</div>
</div>
</div>
</div>
</div>
</div>
    </>
  );
}

function Notifications() {
  return (
    <>
<div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "940px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1204px", height: "453px" }}><div className={"t brand"} style={{ left: "32px", top: "25px", width: "191px", height: "15px", fontSize: "12px", fontWeight: "500" }}>{"WORKSYNC / EMPLOYEE PORTAL"}</div>
<div className={""} style={{ left: "32px", top: "57px", width: "1140px", height: "71px" }}><div className={""} style={{ left: "0px", top: "0px", width: "1140px", height: "71px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1146px", height: "46px", fontSize: "36px", fontWeight: "700" }}>{"Notifications"}</div>
<div className={"t "} style={{ left: "0px", top: "52px", width: "1146px", height: "19px", fontSize: "13px", fontWeight: "500" }}>{"Updates on your requests, pay, and tasks."}</div>
</div>
</div>
<div className={"card"} style={{ left: "32px", top: "145px", width: "1140px", height: "217px" }}><div className={"t "} style={{ left: "21px", top: "21px", width: "184px", height: "25px", fontSize: "18px", fontWeight: "600" }}>{"Recent notifications"}</div>
<div className={""} style={{ left: "21px", top: "59px", width: "1098px", height: "37px" }}><div className={"btn primary"} style={{ left: "0px", top: "5px", width: "25px", height: "27px" }} data-go={"01"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "6px", top: "6px", width: "19px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"01"}</div>
</div>
<div className={""} style={{ left: "35px", top: "0px", width: "1063px", height: "37px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1069px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Expense claim submitted"}</div>
<div className={"t "} style={{ left: "0px", top: "20px", width: "1069px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"11 Jan · EX-2084 awaits manager review"}</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "109px", width: "1098px", height: "37px" }}><div className={"btn primary"} style={{ left: "0px", top: "5px", width: "27px", height: "27px" }} data-go={"02"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "6px", top: "6px", width: "21px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"02"}</div>
</div>
<div className={""} style={{ left: "37px", top: "0px", width: "1061px", height: "37px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1067px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"Leave request received"}</div>
<div className={"t "} style={{ left: "0px", top: "20px", width: "1067px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"11 Jan · LV-1048 is pending"}</div>
</div>
</div>
<div className={""} style={{ left: "21px", top: "159px", width: "1098px", height: "37px" }}><div className={"btn primary"} style={{ left: "0px", top: "5px", width: "27px", height: "27px" }} data-go={"03"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "6px", top: "6px", width: "21px", height: "15px", fontSize: "12px", fontWeight: "400" }}>{"03"}</div>
</div>
<div className={""} style={{ left: "37px", top: "0px", width: "1061px", height: "37px" }}><div className={"t "} style={{ left: "0px", top: "0px", width: "1067px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"November payslip available"}</div>
<div className={"t "} style={{ left: "0px", top: "20px", width: "1067px", height: "17px", fontSize: "12px", fontWeight: "400" }}>{"03 Dec · Personal payroll statement"}</div>
</div>
</div>
</div>
<div className={""} style={{ left: "32px", top: "379px", width: "1140px", height: "42px" }}><div className={"btn primary"} style={{ left: "0px", top: "0px", width: "111px", height: "42px" }} data-go={"View payslips"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "12px", top: "12px", width: "93px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"View payslips"}</div>
</div>
<div className={"btn"} style={{ left: "121px", top: "0px", width: "114px", height: "42px" }} data-go={"View my leave"} role={"button"} tabIndex={"0"}><div className={"t "} style={{ left: "12px", top: "12px", width: "96px", height: "18px", fontSize: "13px", fontWeight: "500" }}>{"View my leave"}</div>
</div>
</div>
</div>
</div>
    </>
  );
}

const pages = {
  "dashboard": { Page: Dashboard, width: 1204, height: 666 },
  "leave": { Page: Leave, width: 1204, height: 654 },
  "new-leave": { Page: NewLeave, width: 1204, height: 532 },
  "leave-blocked": { Page: LeaveBlocked, width: 1204, height: 530 },
  "leave-submitted": { Page: LeaveSubmitted, width: 1204, height: 538 },
  "expenses": { Page: Expenses, width: 1204, height: 654 },
  "new-expense": { Page: NewExpense, width: 1204, height: 532 },
  "claim-submitted": { Page: ClaimSubmitted, width: 1204, height: 538 },
  "payslips": { Page: Payslips, width: 1204, height: 450 },
  "payslip-preview": { Page: PayslipPreview, width: 1204, height: 800 },
  "documents": { Page: Documents, width: 1204, height: 516 },
  "notifications": { Page: Notifications, width: 1204, height: 477 },
};

const tabs = [
  ["Overview", "dashboard"],
  ["Leave", "leave"],
  ["Expenses", "expenses"],
  ["Payslips", "payslips"],
  ["Documents", "documents"],
  ["Notifications", "notifications"],
];

const sections = {
  "new-leave": "leave",
  "leave-blocked": "leave",
  "leave-submitted": "leave",
  "new-expense": "expenses",
  "claim-submitted": "expenses",
  "payslip-preview": "payslips",
};

function Header({ current, onSignOut }) {
  const active = sections[current] || current;
  return (
    <header className="topbar">
      <strong><b>✦</b> WorkSync</strong>
      <nav aria-label="Employee workspace">
        {tabs.map(([label, id]) => (
          <a key={id} href={`#${id}`} aria-current={active === id ? "page" : undefined}>
            {label}
          </a>
        ))}
      </nav>
      <span>
        {getName()} <button className="signout" onClick={onSignOut}>Sign out</button>
      </span>
    </header>
  );
}

// Adds the 3D effects from components/hr/HR3D.jsx to the employee pages
function Employee3D({ children }) {
  const ref = useRef(null);
  const [seen, setSeen] = useState(false);
  useTilt(ref);

  // Start the animations when the content scrolls into view
  useEffect(() => {
    const observer = new IntersectionObserver(([entry]) => {
      if (entry.isIntersecting) {
        setSeen(true);
        observer.disconnect();
      }
    }, { rootMargin: "0px 0px -20% 0px" });
    observer.observe(ref.current);
    return () => observer.disconnect();
  }, []);

  return (
    <div className="hr3d emp3d" ref={ref}>
      <div key={String(seen)} style={{ opacity: seen ? 1 : 0 }}>{children}</div>
    </div>
  );
}

const readHash = () => {
  const id = window.location.hash.slice(1);
  return pages[id] ? id : "dashboard";
};

export default function App() {
  const [id, setId] = useState(readHash);
  const [role, setRole] = useState(() => (getName() ? sessionStorage.getItem("role") : null));
  const [viewport, setViewport] = useState(document.documentElement.clientWidth);

  useEffect(() => {
    const onHash = () => setId(readHash());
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

  const { Page, width, height } = pages[id];
  const scale = Math.min(1, viewport / width);
  const offset = Math.max(0, (viewport - width * scale) / 2);

  const go = (event) => {
    const el = event.target.closest("[data-go]");
    const target = el && links[el.dataset.go.toLowerCase()];
    if (target) window.location.hash = target;
  };

  const signIn = (newRole, name) => {
    sessionStorage.setItem("name", name);
    sessionStorage.setItem("role", newRole);
    const home = { HR: "hr-operations", Manager: "mgr-team-overview", Employee: "dashboard" };
    window.location.hash = home[newRole];
    setRole(newRole);
    window.scrollTo(0, 0);
  };

  const signOut = () => {
    sessionStorage.removeItem("role");
    sessionStorage.removeItem("name");
    window.location.hash = "";
    setRole(null);
    window.scrollTo(0, 0);
  };

  if (role === "HR") {
    return (
      <>
        <button className="signout floating" onClick={signOut}>Sign out</button>
        <HRApp />
        <EmployeeAI role="HR" />
      </>
    );
  }

  if (role === "Manager") {
    return (
      <>
        <button className="signout floating" onClick={signOut}>Sign out</button>
        <ManagerApp />
        <EmployeeAI role="Manager" />
      </>
    );
  }

  if (role !== "Employee") return <Login onSignIn={signIn} />;

  return (
    <>
    {id === "dashboard" && <button className="signout floating" onClick={signOut}>Sign out</button>}
    {id === "dashboard" && <ScrollHero />}
    {id !== "dashboard" && <Header current={id} onSignOut={signOut} />}
    <Employee3D key={id === "dashboard" ? "overview" : "pages"}>
    <div style={{ height: height * scale, overflow: "hidden" }}>
      <main
        className="page"
        style={{ width, height, marginLeft: offset, transform: `scale(${scale})` }}
        onClick={go}
        onKeyDown={(e) => e.key === "Enter" && go(e)}
      >
        <HRModel page={id} />
        <Page />
      </main>
    </div>
    </Employee3D>
    <EmployeeAI key={id} role="Employee" />
    </>
  );
}