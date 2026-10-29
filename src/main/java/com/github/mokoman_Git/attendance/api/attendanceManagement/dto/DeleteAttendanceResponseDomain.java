package com.github.mokoman_Git.attendance.api.attendanceManagement.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DeleteAttendanceResponseDomain {
    private String attendanceId;
    private String clockInTime;
}
