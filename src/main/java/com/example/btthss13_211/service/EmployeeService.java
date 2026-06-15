package com.example.btthss13_211.service;

import com.example.btthss13_211.entity.Employee;
import com.example.btthss13_211.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    public List<Employee> getAllEmployee(){
        return employeeRepository.findAll();
    }
    public Employee getEmployeeById(Long id){
        Employee emp = employeeRepository.findById(id).orElse(null);
        if (emp == null){
            log.warn("Employee not found with id: {}",id);
        }
        return employeeRepository.findById(id).orElse(null);
    }
    public Employee addEmployees(Employee employee){
        return employeeRepository.save(employee);
    }
    public Employee updateEmployee(Employee employee){
        return employeeRepository.save(employee);
    }
    public void deteleEmployee(Long id){
        employeeRepository.deleteById(id);
    }

}
