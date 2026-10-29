package com.github.mokoman_Git.attendance.api.attendanceManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
@Builder
@AllArgsConstructor
public class TimeStampRequestDomain {
    @NonNull
    private String employeeId;

    @NonNull
    private String clockInTime;

    @NonNull
    private String workStatusId;
}
