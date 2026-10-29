package com.github.mokoman_Git.attendance.api.attendanceManagement.dto;

import com.github.mokoman_Git.attendance.api.attendanceManagement.entity.AttendanceList;
import lombok.Getter;

@Getter
public class AttendanceResponseDto {

    private String attendanceId;
    private String employeeName;
    private String departmentType;
    private String contractType;
    private String clockInTime;
    private String workStatus;

    public AttendanceResponseDto(AttendanceList list){
        this.attendanceId = list.getAttendanceId().toString();
        this.employeeName = list.getEmployee().getName();
        this.departmentType = list.getEmployee().getDepartmentMaster().getDepartmentType().getLabel();
        this.contractType = list.getEmployee().getContractMaster().getContractType().getLabel();
        this.clockInTime = list.getClockInTime().toString();
        this.workStatus = list.getWorkStatusMaster().getWorkStatus().getLabel();
    }
}
