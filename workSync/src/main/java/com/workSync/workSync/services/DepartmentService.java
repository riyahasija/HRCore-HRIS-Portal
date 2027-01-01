package com.workSync.workSync.services;

import com.workSync.workSync.dtos.DepartmentRequestDTO;
import com.workSync.workSync.models.Department;
import com.workSync.workSync.repositories.DepartmentRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public Department getById(int id) {
        Department item = departmentRepository.getById(id);
        if (item == null) {
            throw new IllegalArgumentException("Department not found");
        }
        return item;
    }

    public List<Department> getAll() { return departmentRepository.getAll(); }

    public int create(DepartmentRequestDTO body) {
        validate(body);
        return departmentRepository.add(body.getName());
    }

    public void update(int id, DepartmentRequestDTO body) {
        getById(id);
        validate(body);
        departmentRepository.update(id, body.getName());
    }

    public void delete(int id) {
        getById(id);
        departmentRepository.delete(id);
    }

    private void validate(DepartmentRequestDTO body) {
        if (body.getName() == null || body.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
    }
}
