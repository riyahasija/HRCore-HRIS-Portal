// Dummy data for the prototype. Replace with backend data later.
const person = (id, name, title, joined, location, status = "Active") => ({
  id, name, title, joined, location, status,
  email: `${name.toLowerCase().replace(" ", ".")}@example.com`,
});

const departments = [
  {
    name: "Product", manager: "Jordan Lee", headcount: 38,
    employees: [
      person("EMP-0142", "Maya Chen", "Product Designer", "02 Jun 2024", "Pune"),
      person("EMP-0118", "Sam Patel", "Product Manager", "14 Mar 2023", "Mumbai"),
      person("EMP-0163", "Alex Rivera", "UX Researcher", "11 Jan 2027", "Pune", "Onboarding"),
      person("EMP-0151", "Neha Kapoor", "Product Analyst", "19 Aug 2025", "Remote"),
    ],
  },
  {
    name: "Engineering", manager: "Avery Brooks", headcount: 49,
    employees: [
      person("EMP-0097", "Rohan Mehta", "Senior Developer", "05 Sep 2022", "Pune"),
      person("EMP-0124", "Priyanka Das", "Frontend Developer", "21 Jun 2023", "Remote"),
      person("EMP-0136", "Arjun Nair", "Backend Developer", "08 Jan 2024", "Bengaluru"),
      person("EMP-0155", "Sara Khan", "QA Engineer", "03 Nov 2025", "Pune"),
    ],
  },
  {
    name: "Operations", manager: "Morgan Ellis", headcount: 27,
    employees: [
      person("EMP-0083", "Lina Gomez", "Operations Lead", "17 Feb 2022", "Mumbai", "Offboarding"),
      person("EMP-0129", "Vikram Joshi", "Facilities Coordinator", "12 Sep 2023", "Pune"),
      person("EMP-0147", "Fatima Shaikh", "Vendor Specialist", "07 Oct 2024", "Mumbai"),
    ],
  },
  {
    name: "People", manager: "Priya Rao", headcount: 14,
    employees: [
      person("EMP-0061", "Asha Rao", "HR Administrator", "10 May 2021", "Pune"),
      person("EMP-0133", "Karan Malhotra", "Recruiter", "04 Dec 2023", "Remote"),
      person("EMP-0158", "Isha Verma", "Payroll Associate", "16 Feb 2026", "Pune"),
    ],
  },
];

export default departments;