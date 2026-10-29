package com.github.mokoman_Git.attendance.api.attendanceManagement.entity;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "employee")
@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    @Setter(AccessLevel.NONE)
    Integer employeeId;

    @Column(name = "name")
    String name;

    @Column(name = "age")
    Integer age;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    DepartmentMaster departmentMaster;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_id")
    ContractMaster contractMaster;

    /**
     * JPA用のデフォルトコンストラクタ
     * JPAは引数無のコンストラクタが必要らしい
     */
    protected Employee(){}
}
