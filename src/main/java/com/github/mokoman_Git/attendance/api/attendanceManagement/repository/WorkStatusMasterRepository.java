package com.github.mokoman_Git.attendance.api.attendanceManagement.repository;

import com.github.mokoman_Git.attendance.api.attendanceManagement.entity.WorkStatusMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WorkStatusMasterRepository extends JpaRepository<WorkStatusMaster,Integer> {

    Optional<WorkStatusMaster> findById(Integer id);
}
