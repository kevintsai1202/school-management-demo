package com.schoolsoft.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "SCHDEPT")
public class SchoolDepartmentEntity {

    @Id
    @Column(name = "DEPT_ID")
    private String deptId;

    @Column(name = "DEPT_NAME")
    private String deptName;

    @Column(name = "STATUS")
    private String status;

    public SchoolDepartmentEntity() {}

    public SchoolDepartmentEntity(String deptId, String deptName, String status) {
        this.deptId = deptId;
        this.deptName = deptName;
        this.status = status;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}