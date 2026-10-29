package com.github.mokoman_Git.attendance.api.attendanceManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TimeStampResponseDto {
    private String attendanceId;
    private String employeeName;
    private String clockInTime;
    private String workStatusMasterName;
}
