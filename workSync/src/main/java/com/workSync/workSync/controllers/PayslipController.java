package com.workSync.workSync.controllers;

import com.workSync.workSync.models.PayrollRecord;
import com.workSync.workSync.services.EmailService;
import com.workSync.workSync.services.PayrollRecordService;
import com.workSync.workSync.services.PayslipService;
import jakarta.mail.MessagingException;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payroll")
public class PayslipController {

    private final PayrollRecordService payrollRecordService; // finds the payroll data
    private final PayslipService payslipService;             // makes the PDF
    private final EmailService emailService;                 // sends the email

    // Spring creates these three services and passes them in here
    public PayslipController(PayrollRecordService payrollRecordService,
                             PayslipService payslipService,
                             EmailService emailService) {
        this.payrollRecordService = payrollRecordService;
        this.payslipService = payslipService;
        this.emailService = emailService;
    }

    // GET /api/payroll/{id}/payslip -> downloads the PDF
    @GetMapping("/{id}/payslip")
    public ResponseEntity<?> download(@PathVariable int id,
                                      @AuthenticationPrincipal UserDetails user) {
        try {
            PayrollRecord record = payrollRecordService.getOne(id, user);
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header("Content-Disposition", "attachment; filename=payslip-" + id + ".pdf")
                    .body(payslipService.build(record));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    // POST /api/payroll/{id}/email -> emails the PDF to that employee
    @PostMapping("/{id}/email")
    public ResponseEntity<?> email(@PathVariable int id,
                                   @AuthenticationPrincipal UserDetails user)
            throws MessagingException {
        try {
            PayrollRecord record = payrollRecordService.getOne(id, user);
            byte[] pdf = payslipService.build(record);
            emailService.sendPayslip(record.getEmployeeId(), pdf);
            return ResponseEntity.ok(Map.of("message", "Payslip emailed"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}