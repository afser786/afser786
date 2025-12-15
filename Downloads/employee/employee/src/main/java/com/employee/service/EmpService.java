package com.employee.service;

import com.employee.model.Employee;
import com.employee.repo.EmpRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpService {

    private EmpRepo empRepo;

    public EmpService(EmpRepo empRepo) {
        this.empRepo = empRepo;
    }

    public List<Employee> getEmp() {
        return empRepo.findAll();
    }

    public Employee create(Employee emp) {
        return empRepo.save(emp);
    }

    public Optional<Employee> byId(int id) {
        return empRepo.findById(Long.valueOf(id));
    }
}
