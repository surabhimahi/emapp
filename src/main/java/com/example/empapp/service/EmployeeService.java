package com.example.empapp.service;


import com.example.empapp.entity.Employee;
import com.example.empapp.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {

        this.employeeRepository = employeeRepository;
    }


    public List<Employee> getEmpByDept(String dept) {
        return employeeRepository.getEmpByDepartment(dept);
    }

    public Employee createEmployee(Employee employee) {

        return employeeRepository.save(employee);

    }

    public Employee updateEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }


    public Employee getEmployeeById
            (Integer id) {
        return employeeRepository.findById(id).orElseThrow(null);
    }
//        return employeeRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

    public List<Employee> getAllEmployees(){

        return employeeRepository.findAll();
    }

    public Employee updateEmployee(Integer id, Employee employee) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setSalary(employee.getSalary());

        return employeeRepository.save(existingEmployee);
    }


    public void deleteEmployee(Integer id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employeeRepository.delete(employee);
    }
}


//Exception service implementation:
//        return employeeRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
