package com.example.empapp.controller;


import com.example.empapp.entity.Employee;
import com.example.empapp.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController (EmployeeService employeeService) {

        this.employeeService = employeeService;
    }


    @GetMapping
    public List<Employee> getAllEmployees(){
        return employeeService.getAllEmployees();

    }


//    @PutMapping
//    write service, write controller
//
//    @DeleteMapping - by id
//    write service and controller
//



    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById
            (@PathVariable Integer id)
    {
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    @GetMapping("/dept/{dept}")
    public List<Employee> getByDepartment(@PathVariable String dept){
        return employeeService.getEmpByDept(dept);
    }



    @PostMapping("/create")
    public Employee createEmployee(@Valid @RequestBody Employee employee)
    {
        return employeeService.createEmployee(employee);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Integer id,
                                                   @Valid @RequestBody Employee employee) {

        return ResponseEntity.ok(employeeService.updateEmployee(id, employee));
    }

    @GetMapping("/search")
    public String searchEmployee(@RequestParam String name) {

        return "Searching Student : " + name;

    }

    @GetMapping("/find")
    public String findEmployee(@RequestParam String name,
                              @RequestParam String email) {

        return "Name : " + name +
                " Email : " + email;

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer id) {

        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted successfully.");

    }

}
