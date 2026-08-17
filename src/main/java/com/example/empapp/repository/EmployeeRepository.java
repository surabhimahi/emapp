package com.example.empapp.repository;

import com.example.empapp.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface EmployeeRepository extends
        JpaRepository<Employee, Integer>
{
    @Query("SELECT s FROM Employee s WHERE s.dept=?1")
    List<Employee> getEmpByDepartment(String department);


}
