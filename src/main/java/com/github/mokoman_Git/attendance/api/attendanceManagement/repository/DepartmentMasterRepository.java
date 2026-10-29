package com.github.mokoman_Git.attendance.api.attendanceManagement.repository;

import com.github.mokoman_Git.attendance.api.attendanceManagement.entity.DepartmentMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentMasterRepository extends JpaRepository<DepartmentMaster,Integer> {
}
