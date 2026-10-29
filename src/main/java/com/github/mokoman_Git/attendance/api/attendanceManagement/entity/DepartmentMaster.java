package com.github.mokoman_Git.attendance.api.attendanceManagement.entity;

import com.github.mokoman_Git.utility.CodeConstants;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Table(name = "department_master")
@Entity
@Getter
@Setter
public class DepartmentMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    @Setter(AccessLevel.NONE)
    Integer departmentId;

    @Enumerated(EnumType.STRING)
    @Column(name = "name")
    CodeConstants.DepartmentType departmentType;

    protected DepartmentMaster(){}
}
