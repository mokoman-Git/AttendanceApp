package com.github.mokoman_Git.attendance.api.attendanceManagement.repository;

import com.github.mokoman_Git.attendance.api.attendanceManagement.entity.ContractMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractMasterRepository extends JpaRepository<ContractMaster,Integer> {
}
