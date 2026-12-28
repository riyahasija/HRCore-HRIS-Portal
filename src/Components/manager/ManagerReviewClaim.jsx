export default function ManagerReviewClaim() {
  return (
    <>
<div className="t" style={{ left: 32, top: 25, width: 187, height: 15, fontSize: 12, fontWeight: 500 }}>{"WORKSYNC / MANAGER PORTAL"}</div>
<div className="" style={{ left: 32, top: 57, width: 1140, height: 71 }}>
<div className="" style={{ left: 0, top: 0, width: 1140, height: 71 }}>
<div className="t" style={{ left: 0, top: 0, width: 1146, height: 46, fontSize: 36, fontWeight: 700 }}>{"Review expense claim"}</div>
<div className="t" style={{ left: 0, top: 52, width: 1146, height: 19, fontSize: 13, fontWeight: 500 }}>{"Check the details and receipt before routing the claim to HR."}</div>
</div>
</div>
<div className="card" style={{ left: 32, top: 145, width: 1140, height: 406 }}>
<div className="t" style={{ left: 21, top: 21, width: 226, height: 25, fontSize: 18, fontWeight: 600 }}>{"Receipt and claim details"}</div>
<div className="" style={{ left: 21, top: 59, width: 1098, height: 62 }}>
<div className="card" style={{ left: 0, top: 0, width: 542, height: 62 }}>
<div className="t" style={{ left: 0, top: 0, width: 548, height: 17, fontSize: 12, fontWeight: 400 }}>{"Claim"}</div>
<div className="field" style={{ left: 0, top: 22, width: 542, height: 40 }}>
<div className="t" style={{ left: 11, top: 11, width: 526, height: 18, fontSize: 13, fontWeight: 500 }}>{"EX-2084 · Maya Chen"}</div>
</div>
</div>
<div className="card" style={{ left: 556, top: 0, width: 542, height: 62 }}>
<div className="t" style={{ left: 0, top: 0, width: 548, height: 17, fontSize: 12, fontWeight: 400 }}>{"Category"}</div>
<div className="field" style={{ left: 0, top: 22, width: 542, height: 40 }}>
<div className="t" style={{ left: 11, top: 11, width: 526, height: 18, fontSize: 13, fontWeight: 500 }}>{"Travel"}</div>
</div>
</div>
</div>
<div className="" style={{ left: 21, top: 134, width: 1098, height: 62 }}>
<div className="card" style={{ left: 0, top: 0, width: 542, height: 62 }}>
<div className="t" style={{ left: 0, top: 0, width: 548, height: 17, fontSize: 12, fontWeight: 400 }}>{"Amount"}</div>
<div className="field" style={{ left: 0, top: 22, width: 542, height: 40 }}>
<div className="t" style={{ left: 11, top: 11, width: 526, height: 18, fontSize: 13, fontWeight: 500 }}>{"₹1,480"}</div>
</div>
</div>
<div className="card" style={{ left: 556, top: 0, width: 542, height: 62 }}>
<div className="t" style={{ left: 0, top: 0, width: 548, height: 17, fontSize: 12, fontWeight: 400 }}>{"Expense date"}</div>
<div className="field" style={{ left: 0, top: 22, width: 542, height: 40 }}>
<div className="t" style={{ left: 11, top: 11, width: 526, height: 18, fontSize: 13, fontWeight: 500 }}>{"08 Jan 2027"}</div>
</div>
</div>
</div>
<div className="" style={{ left: 21, top: 209, width: 1098, height: 62 }}>
<div className="card" style={{ left: 0, top: 0, width: 1098, height: 62 }}>
<div className="t" style={{ left: 0, top: 0, width: 1104, height: 17, fontSize: 12, fontWeight: 400 }}>{"Receipt"}</div>
<div className="field" style={{ left: 0, top: 22, width: 1098, height: 40 }}>
<div className="t" style={{ left: 11, top: 11, width: 1082, height: 18, fontSize: 13, fontWeight: 500 }}>{"airport-cab.pdf · Sample attachment"}</div>
</div>
</div>
</div>
<div className="note" style={{ left: 21, top: 284, width: 1098, height: 46 }}>
<div className="t" style={{ left: 14, top: 14, width: 1076, height: 18, fontSize: 13, fontWeight: 500 }}>{"Sample receipt attached. Verify the amount and business category before approving."}</div>
</div>
<div className="" style={{ left: 21, top: 343, width: 1098, height: 42 }}>
<div className="btn primary" style={{ left: 0, top: 1, width: 112, height: 40 }} data-go={"Approve claim"} role="button" tabIndex={0}>
<div className="t" style={{ left: 11, top: 11, width: 96, height: 18, fontSize: 13, fontWeight: 500 }}>{"Approve claim"}</div>
</div>
<div className="btn" style={{ left: 122, top: 0, width: 125, height: 42 }} data-go={"Return to queue"} role="button" tabIndex={0}>
<div className="t" style={{ left: 12, top: 12, width: 107, height: 18, fontSize: 13, fontWeight: 500 }}>{"Return to queue"}</div>
</div>
<div className="btn" style={{ left: 257, top: 0, width: 101, height: 42 }} data-go={"Reject claim"} role="button" tabIndex={0}>
<div className="t" style={{ left: 12, top: 12, width: 83, height: 18, fontSize: 13, fontWeight: 500 }}>{"Reject claim"}</div>
</div>
</div>
</div>
    </>
  );
}
