package com.github.mokoman_Git.attendance.api.attendanceManagement.service;

import com.github.mokoman_Git.attendance.api.attendanceManagement.dto.*;
import jakarta.validation.Valid;
import org.hibernate.sql.Update;

import java.util.List;

public interface AttendanceRecordService {

    List<AttendanceResponseDto> getAttendanceList(Integer id);

    TimeStampResponseDomain timeStamp(@Valid TimeStampRequestDomain domain);

    UpdateAttendanceResponseDomain modifyAttendanceRecord(@Valid UpdateAttendanceRequestDomain requestDomain);

    DeleteAttendanceResponseDomain deleteAttendanceRecord(Integer attendanceId);
}
