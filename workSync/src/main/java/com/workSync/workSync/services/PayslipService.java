package com.workSync.workSync.services;

import com.workSync.workSync.models.Employee;
import com.workSync.workSync.models.PayrollRecord;
import com.workSync.workSync.repositories.EmployeeRepository;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;
import java.io.ByteArrayOutputStream;

@Service
public class PayslipService {

    private final EmployeeRepository employeeRepository;

    public PayslipService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public byte[] build(PayrollRecord p) {
        Employee e = employeeRepository.getEmployeeById(p.getEmployeeId());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document();
        PdfWriter.getInstance(document, out);
        document.open();

        Paragraph title = new Paragraph("WorkSync - Payslip",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18));
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph("Employee: " + e.getFullName() + " (ID " + e.getEmployeeId() + ")"));
        document.add(new Paragraph("Period: " + p.getMonth() + "/" + p.getYear()));

        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setSpacingBefore(15);
        row(table, "Component", "Amount (INR)");
        row(table, "Gross salary", p.getGrossPay().toPlainString());
        row(table, "Loss of pay", "- " + p.getLop().toPlainString());
        row(table, "Deductions", "- " + p.getDeductions().toPlainString());
        row(table, "Reimbursements", "+ " + p.getReimbursement().toPlainString());
        row(table, "Net pay", p.getNetPay().toPlainString());
        document.add(table);
        document.close();
        return out.toByteArray();
    }

    private void row(PdfPTable table, String label, String value) {
        table.addCell(label);
        table.addCell(value);
    }
}
