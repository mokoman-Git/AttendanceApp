package com.github.mokoman_Git.attendance.api.attendanceManagement.service;

import com.github.mokoman_Git.attendance.api.attendanceManagement.dto.*;
import com.github.mokoman_Git.attendance.api.attendanceManagement.entity.AttendanceList;
import com.github.mokoman_Git.attendance.api.attendanceManagement.entity.Employee;
import com.github.mokoman_Git.attendance.api.attendanceManagement.entity.WorkStatusMaster;
import com.github.mokoman_Git.attendance.api.attendanceManagement.repository.AttendanceListRepository;
import com.github.mokoman_Git.attendance.api.attendanceManagement.repository.WorkStatusMasterRepository;
import com.github.mokoman_Git.utility.CodeConstants;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 打刻サービス
 */
@Service
@RequiredArgsConstructor
public class AttendanceRecordServiceImpl implements AttendanceRecordService {

    private final AttendanceListRepository repository;
    private final WorkStatusMasterRepository workStatusMasterRepository;
    private final jakarta.persistence.EntityManager entityManager;

    @Override
    public List<AttendanceResponseDto> getAttendanceList(Integer employeeId) {

        return repository.findByEmployeeEmployeeId(employeeId).stream()
                .filter(m -> m.getAttendanceId() == employeeId)
                .map(AttendanceResponseDto::new)
                .toList();
    }

    @Override
    @Transactional
    public TimeStampResponseDomain timeStamp(@Valid TimeStampRequestDomain domain) {

        AttendanceList request = AttendanceList.builder()
                .employee(
                        Employee.builder()
                                .employeeId(Integer.parseInt(domain.getEmployeeId()))
                                .build())
                .clockInTime(LocalDateTime.parse(domain.getClockInTime()))
                .workStatusMaster(
                        WorkStatusMaster.builder()
                                .workStatusId(Integer.parseInt(domain.getWorkStatusId()))
                                .build()
                )
                .build();

        AttendanceList responseSave = repository.save(request);

        entityManager.flush();
        entityManager.clear();

        AttendanceList response = repository.findByAttendanceId(responseSave.getAttendanceId())
                .orElseThrow(() -> new RuntimeException("データが見つかりません。"));

        return TimeStampResponseDomain.builder()
                .attendanceId(response.getAttendanceId().toString())
                .employeeName(response.getEmployee().getName())
                .clockInTime(response.getClockInTime().toString())
                .workStatusMasterName(response.getWorkStatusMaster().getWorkStatus().getLabel())
                .build();
    }

    @Transactional
    public UpdateAttendanceResponseDomain modifyAttendanceRecord(@Valid UpdateAttendanceRequestDomain requestDomain) {

        AttendanceList attendanceList = repository.findByAttendanceId(Integer.parseInt(requestDomain.getAttendanceId()))
                .orElseThrow(() -> new RuntimeException("更新対象の勤怠情報は存在しません。"));

        WorkStatusMaster workStatusMaster = workStatusMasterRepository.findById(Integer.parseInt(requestDomain.getWorkStatusId()))
                .orElseThrow(() -> new RuntimeException("勤怠ステータスを取得できませんでした。"));

        attendanceList = attendanceList.builder()
                .attendanceId(attendanceList.getAttendanceId())
                .employee(attendanceList.getEmployee())
                .clockInTime(LocalDateTime.parse(requestDomain.getClockInTime()))
                .workStatusMaster(
                        WorkStatusMaster.builder()
                                .workStatusId(Integer.parseInt(requestDomain.getWorkStatusId()))
                                .workStatus(workStatusMaster.getWorkStatus())
                                .build()
                )
                .build();

        repository.save(attendanceList);

        return UpdateAttendanceResponseDomain.builder()
                .attendanceId(attendanceList.getAttendanceId().toString())
                .employeeName(attendanceList.getEmployee().getName())
                .clockInTime(attendanceList.getClockInTime().toString())
                .workStatusName(attendanceList.getWorkStatusMaster().getWorkStatus().getLabel())
                .build();
    }

    @Transactional
    public DeleteAttendanceResponseDomain deleteAttendanceRecord(Integer attendanceId){
        AttendanceList attendanceList = repository.deleteByAttendanceId(attendanceId)
                .orElseThrow(() -> new RuntimeException("エラーが発生しました。"));

        return DeleteAttendanceResponseDomain.builder()
                .attendanceId(attendanceList.getAttendanceId().toString())
                .clockInTime(attendanceList.getClockInTime().toString())
                .build();
    }
}
