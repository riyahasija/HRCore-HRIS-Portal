package com.workSync.workSync.services;

import com.workSync.workSync.dtos.DocumentRequestDTO;
import com.workSync.workSync.models.EmployeeDocument;
import com.workSync.workSync.repositories.EmployeeDocumentRepository;
import java.util.List;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeDocumentService {

    private final EmployeeDocumentRepository employeeDocumentRepository;
    private final AccessService accessService;

    public EmployeeDocumentService(EmployeeDocumentRepository employeeDocumentRepository, AccessService accessService) {
        this.employeeDocumentRepository = employeeDocumentRepository;
        this.accessService = accessService;
    }

    public EmployeeDocument getById(int id) {
        EmployeeDocument item = employeeDocumentRepository.getById(id);
        if (item == null) {
            throw new IllegalArgumentException("EmployeeDocument not found");
        }
        return item;
    }

    public List<EmployeeDocument> getAll() { return employeeDocumentRepository.getAll(); }

    public List<EmployeeDocument> getMine(UserDetails user) {
        return employeeDocumentRepository.getByEmployee(accessService.current(user).getEmployeeId());
    }

    public EmployeeDocument getOne(int id, UserDetails user) {
        EmployeeDocument item = getById(id);
        accessService.requireOwnerOrHr(user, item.getEmployeeId());
        return item;
    }

    // HR may pass employeeId; everyone else adds only to their own profile
    public int create(DocumentRequestDTO body, UserDetails user) {
        validate(body);
        int employeeId = accessService.isHr(user) && body.getEmployeeId() != null
                ? body.getEmployeeId() : accessService.current(user).getEmployeeId();
        accessService.requireEmployee(employeeId);
        return employeeDocumentRepository.add(employeeId, body.getDocType(), body.getFilePath());
    }

    public void update(int id, DocumentRequestDTO body, UserDetails user) {
        EmployeeDocument item = getOne(id, user);
        validate(body);
        employeeDocumentRepository.update(id, item.getEmployeeId(), body.getDocType(), body.getFilePath());
    }

    public void delete(int id, UserDetails user) {
        getOne(id, user);
        employeeDocumentRepository.delete(id);
    }

    private void validate(DocumentRequestDTO body) {
        if (body.getDocType() == null || body.getDocType().isBlank()
                || body.getFilePath() == null || body.getFilePath().isBlank()) {
            throw new IllegalArgumentException("Document type and file path are required");
        }
    }
}
