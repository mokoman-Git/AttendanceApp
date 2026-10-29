package com.github.mokoman_Git.attendance.api.attendanceManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class TimeStampResponseDomain {
    private String attendanceId;
    private String employeeName;
    private String clockInTime;
    private String workStatusMasterName;
}
