package com.github.mokoman_Git.attendance.api.attendanceManagement.dto;

import lombok.*;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateAttendanceRequestDto {

    @NonNull
    private String attendanceId;

    @NonNull
    private String clockInTime;

    @NonNull
    private String workStatusId;
}
