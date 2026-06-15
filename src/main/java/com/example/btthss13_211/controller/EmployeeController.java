package com.example.btthss13_211.controller;

import com.example.btthss13_211.entity.Employee;
import com.example.btthss13_211.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;
import java.util.List;
@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployee(){
       log.info("GET /api/employees called");
        return ResponseEntity.ok(employeeService.getAllEmployee());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id){
        Employee emp = employeeService.getEmployeeById(id);
        if (emp==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(emp);
    }
    @PostMapping
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee){
        Employee employee1 = employeeService.addEmployees(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(employee1);
    }
    @PutMapping
    public ResponseEntity<Employee> updateEmployee(@RequestBody Employee employee){
        Employee employee1 =employeeService.updateEmployee(employee);
        return ResponseEntity.ok(employee1);
    }
    @DeleteMapping("/{id}/")
    public ResponseEntity<Employee> deleteEmpoyee(@PathVariable Long id){
        employeeService.deteleEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
