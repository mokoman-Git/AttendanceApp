package com.github.mokoman_Git.attendance.api.attendanceManagement.repository;

import com.github.mokoman_Git.attendance.api.attendanceManagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
}
