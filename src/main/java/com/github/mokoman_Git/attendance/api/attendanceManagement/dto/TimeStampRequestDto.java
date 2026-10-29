package com.github.mokoman_Git.attendance.api.attendanceManagement.dto;

import lombok.*;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TimeStampRequestDto {

    @NonNull
    private String employeeId;

    @NonNull
    private String clockInTime;

    @NonNull
    private String workStatusId;
}
