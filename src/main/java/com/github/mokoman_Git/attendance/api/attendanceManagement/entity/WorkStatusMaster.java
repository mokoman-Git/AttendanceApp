package com.github.mokoman_Git.attendance.api.attendanceManagement.entity;

import com.github.mokoman_Git.utility.CodeConstants;
import jakarta.persistence.*;
import lombok.*;

@Table(name = "work_status_master")
@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
public class WorkStatusMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @Column(name = "work_status_id")
    Integer workStatusId;

    @Enumerated(EnumType.STRING)
    @Column(name = "work_status")
    CodeConstants.WorkStatus workStatus;

    /**
     * SpringDataJPAではデフォルトコンストラクタが必須
     */
    protected WorkStatusMaster() {
    }
}
