package com.workSync.workSync.services;

import com.workSync.workSync.dtos.SalaryStructureRequestDTO;
import com.workSync.workSync.models.SalaryStructure;
import com.workSync.workSync.repositories.SalaryStructureRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SalaryStructureService {

    private final SalaryStructureRepository salaryStructureRepository;
    private final AccessService accessService;

    public SalaryStructureService(SalaryStructureRepository salaryStructureRepository, AccessService accessService) {
        this.salaryStructureRepository = salaryStructureRepository;
        this.accessService = accessService;
    }

    public SalaryStructure getById(int id) {
        SalaryStructure item = salaryStructureRepository.getById(id);
        if (item == null) {
            throw new IllegalArgumentException("SalaryStructure not found");
        }
        return item;
    }

    public List<SalaryStructure> getAll() { return salaryStructureRepository.getAll(); }

    public List<SalaryStructure> getMine(UserDetails user) {
        return salaryStructureRepository.getByEmployee(accessService.current(user).getEmployeeId());
    }

    public int create(SalaryStructureRequestDTO body) {
        validate(body);
        return salaryStructureRepository.add(body.getEmployeeId(), body.getBasic(), zero(body.getHra()),
                zero(body.getAllowances()), body.getEffectiveFrom());
    }

    public void update(int id, SalaryStructureRequestDTO body) {
        getById(id);
        validate(body);
        salaryStructureRepository.update(id, body.getEmployeeId(), body.getBasic(), zero(body.getHra()),
                zero(body.getAllowances()), body.getEffectiveFrom());
    }

    public void delete(int id) {
        getById(id);
        salaryStructureRepository.delete(id);
    }

    private BigDecimal zero(BigDecimal v) { return v == null ? BigDecimal.ZERO : v; }

    private void validate(SalaryStructureRequestDTO body) {
        accessService.requireEmployee(body.getEmployeeId());
        if (body.getBasic() == null || body.getBasic().signum() <= 0 || body.getEffectiveFrom() == null
                || zero(body.getHra()).signum() < 0 || zero(body.getAllowances()).signum() < 0) {
            throw new IllegalArgumentException("Valid salary amounts and effective date are required");
        }
    }
}
