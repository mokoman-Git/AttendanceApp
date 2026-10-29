package com.github.mokoman_Git.attendance.api.attendanceManagement.repository;

import com.github.mokoman_Git.attendance.api.attendanceManagement.dto.AttendanceResponseDto;
import com.github.mokoman_Git.attendance.api.attendanceManagement.entity.AttendanceList;
import com.github.mokoman_Git.attendance.api.attendanceManagement.entity.WorkStatusMaster;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceListRepository extends JpaRepository<AttendanceList,Integer> {

    List<AttendanceList> findByEmployeeEmployeeId(Integer employeeId);

    List<AttendanceList> findAll();

    AttendanceList save(AttendanceList attendanceList);

    @EntityGraph(attributePaths = {"employee","workStatusMaster"})
    Optional<AttendanceList> findByAttendanceId(Integer attendanceId);

    Optional<AttendanceList> deleteByAttendanceId(Integer attendanceId);
}
