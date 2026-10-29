package com.github.mokoman_Git.attendance.api.attendanceManagement.dto;

import com.github.mokoman_Git.utility.CodeConstants.WorkStatus;
import lombok.Builder;
import java.time.LocalDateTime;

/**
 * 打刻の属性
 */
@Builder
public class TimeStampDto {

    /**
     * 打刻ID
     */
    private int id;

    /**
     * 社員ID
     */
    private int employeeId;

    /**
     * 社員氏名
     */
    private String employeeName;

    /**
     * 打刻時刻
     */
    private LocalDateTime punchTime;

    /**
     * 契約種別
     */
    private WorkStatus workStatus;
}
