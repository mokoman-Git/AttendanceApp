package com.github.mokoman_Git.attendance.api.attendanceManagement.dto;

import lombok.*;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateAttendanceResponseDto {
    @NonNull
    private String attendanceId;

    @NonNull
    private String employeeName;

    @NonNull
    private String clockInTime;

    @NonNull
    private String workStatusName;
}
