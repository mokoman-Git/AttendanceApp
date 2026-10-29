package com.github.mokoman_Git.attendance.api.attendanceManagement;

import com.github.mokoman_Git.attendance.api.attendanceManagement.dto.*;
import com.github.mokoman_Git.attendance.api.attendanceManagement.service.AttendanceRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/attendance")
@RequiredArgsConstructor
public class AttendanceRecordControllerImpl implements AttendanceRecordController {

    private final AttendanceRecordService service;

    @Override
    public ResponseEntity<List<AttendanceResponseDto>> getAttendanceRecord(@RequestBody Integer employeeId) {
        List<AttendanceResponseDto> dto = service.getAttendanceList(employeeId);
        return ResponseEntity.ok(dto);
    }

    @Override
    public ResponseEntity<TimeStampResponseDto> postTimeStamp(@Valid @RequestBody TimeStampRequestDto dto) {
        TimeStampRequestDomain domain = TimeStampRequestDomain.builder()
                .employeeId(dto.getEmployeeId())
                .clockInTime(dto.getClockInTime())
                .workStatusId(dto.getWorkStatusId())
                .build();

        TimeStampResponseDomain timeStampResponseDomain = service.timeStamp(domain);

        TimeStampResponseDto timeStampResponseDto = TimeStampResponseDto.builder()
                .attendanceId(timeStampResponseDomain.getAttendanceId())
                .employeeName(timeStampResponseDomain.getEmployeeName())
                .clockInTime(timeStampResponseDomain.getClockInTime())
                .workStatusMasterName(timeStampResponseDomain.getWorkStatusMasterName())
                .build();

        return ResponseEntity.ok(timeStampResponseDto);
    }

    @Override
    public ResponseEntity<UpdateAttendanceResponseDto> updateAttendance(@Valid @RequestBody UpdateAttendanceRequestDto dto){
        UpdateAttendanceRequestDomain requestDomain = UpdateAttendanceRequestDomain.builder()
                .attendanceId(dto.getAttendanceId())
                .clockInTime(dto.getClockInTime())
                .workStatusId(dto.getWorkStatusId())
                .build();

        UpdateAttendanceResponseDomain responseDomain = service.modifyAttendanceRecord(requestDomain);

        UpdateAttendanceResponseDto responseDto = UpdateAttendanceResponseDto.builder()
                .attendanceId(responseDomain.getAttendanceId())
                .employeeName(responseDomain.getEmployeeName())
                .clockInTime(responseDomain.getClockInTime())
                .workStatusName(responseDomain.getWorkStatusName())
                .build();

        return ResponseEntity.ok(responseDto);
    }

    @Override
    public ResponseEntity<DeleteAttendanceResponseDto> deleteAttendance(@RequestBody Integer attendanceId){
        DeleteAttendanceResponseDomain responseDomain = service.deleteAttendanceRecord(attendanceId);
        DeleteAttendanceResponseDto responseDto = DeleteAttendanceResponseDto.builder()
                .attendanceId(responseDomain.getAttendanceId())
                .clockInTime(responseDomain.getClockInTime())
                .build();
        return ResponseEntity.ok(responseDto);
    }
}
