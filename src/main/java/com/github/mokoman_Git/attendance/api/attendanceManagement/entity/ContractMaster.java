package com.github.mokoman_Git.attendance.api.attendanceManagement.entity;

import com.github.mokoman_Git.utility.CodeConstants;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Table(name = "contract_master")
@Entity
@Getter
@Setter
public class ContractMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contract_id")
    @Setter(AccessLevel.NONE)
    Integer contractId;

    @Enumerated(EnumType.STRING)
    @Column(name = "contract_type")
    CodeConstants.ContractType contractType;

    @Column(name = "start_time")
    LocalTime startTime;

    @Column(name = "end_time")
    LocalTime endTime;

    protected ContractMaster() {
    }
}
