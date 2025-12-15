package com.employee.controller;

import com.employee.model.Employee;
import com.employee.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class EmployeeController {

    @Autowired
    private EmpService empService;

    @GetMapping("/emp")
    public List<Employee> getEmployee(){
        return empService.getEmp();
    }

    @PostMapping("/emp")
    public Employee addEmployee(@RequestBody Employee emp) {
        return empService.create(emp);
    }
    @GetMapping("/emp/{id}")
    public Optional<Employee> getEmployeeById(@PathVariable int id){
        return empService.byId(id);
        //return new ResponseEntity.status(HttpStatus.OK).body(id);
    }
}
