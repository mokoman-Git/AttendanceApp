package com.github.mokoman_Git.utility;

import com.github.mokoman_Git.attendance.api.attendanceManagement.entity.DepartmentMaster;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

public class CodeConstants {

    /**
     * 契約種別
     */
    public enum ContractType {
        FULL_TIME("正社員"),
        CONTRACT("契約社員"),
        TEMPORARY("派遣社員");

        @Getter
        private final String label;

        public List<String> getAllLabel(){
            return Arrays.stream(values())
                    .map(ContractType::getLabel)
                    .toList();
        }

        ContractType(String contractName) {
            this.label = contractName;
        }
    }

    /**
     * 勤務状況
     */
    public enum WorkStatus {
        CLOCK_IN("出勤"),
        CLOCK_OUT("退勤");

        @Getter
        public final String label;

        public List<String> getAllLabel() {
            return Arrays.stream(values())
                    .map(WorkStatus::getLabel)
                    .toList();
        }

        private WorkStatus(String arrivalName) {
            this.label = arrivalName;
        }
    }

    /**
     * 課種別
     */
    public enum DepartmentType{
        SYSTEM("システム課"),
        TEST("試験課"),
        INFRASTRUCTURE("インフラ課");

        @Getter
        public final String label;

        private DepartmentType(String departmentName){this.label = departmentName;}
    }
}