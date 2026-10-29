package com.github.mokoman_Git.attendance.api.attendanceManagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Table(name = "attendance_list")
@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
public class AttendanceList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "attendance_id")
    @Setter(AccessLevel.NONE)
    Integer attendanceId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    Employee employee;

    @Column(name = "clock_in_time")
    LocalDateTime clockInTime;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "work_status_id")
    WorkStatusMaster workStatusMaster;

    protected AttendanceList() {
    }
}
