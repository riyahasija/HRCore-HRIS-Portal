package com.workSync.workSync.services;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private final JavaMailSender mailSender;
    private final JdbcTemplate jdbcTemplate;

    public EmailService(JavaMailSender mailSender, JdbcTemplate jdbcTemplate) {
        this.mailSender = mailSender;
        this.jdbcTemplate = jdbcTemplate;
    }

    public void sendPayslip(int employeeId, byte[] pdf) throws MessagingException {
        String to = jdbcTemplate.queryForObject("""
                SELECT u.email FROM users u
                INNER JOIN employees e ON e.user_id = u.user_id
                WHERE e.employee_id = ?
                """, String.class, employeeId);

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setTo(to);
        helper.setSubject("Your payslip");
        helper.setText("Your payslip is attached.");
        helper.addAttachment("payslip.pdf", new ByteArrayResource(pdf));
        mailSender.send(message);
    }
}
