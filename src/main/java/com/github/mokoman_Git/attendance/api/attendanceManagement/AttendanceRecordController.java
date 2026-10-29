package com.github.mokoman_Git.attendance.api.attendanceManagement;

import com.github.mokoman_Git.attendance.api.attendanceManagement.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;

public interface AttendanceRecordController {

    /**
     * 勤怠情報取得
     *
     * @param employeeId 社員ID
     * @return 勤怠
     */
    @GetMapping(
            produces = "application/json"
    )
    ResponseEntity<List<AttendanceResponseDto>> getAttendanceRecord(
            @RequestParam Integer employeeId
    );

    /**
     * 打刻
     */
    @PostMapping(
            path = "/timeStamp",
            consumes = "application/json",
            produces = "application/json"
    )
    ResponseEntity<TimeStampResponseDto> postTimeStamp(@Valid @RequestBody TimeStampRequestDto dto);

    /**
     * 勤怠情報更新
     */
    @PutMapping(
            path = "/update",
            consumes = "application/json",
            produces = "application/json"
    )
    ResponseEntity<UpdateAttendanceResponseDto> updateAttendance(@Valid @RequestBody UpdateAttendanceRequestDto dto);

    /**
     * 勤怠情報削除
     */
    @DeleteMapping(
            path = "/delete",
            consumes = "application/json",
            produces = "application/json"
    )
    ResponseEntity<DeleteAttendanceResponseDto> deleteAttendance(@RequestBody Integer attendanceId);
}
