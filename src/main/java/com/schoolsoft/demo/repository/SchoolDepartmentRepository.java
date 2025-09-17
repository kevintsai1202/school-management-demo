package com.schoolsoft.demo.repository;

import com.schoolsoft.demo.entity.SchoolDepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SchoolDepartmentRepository extends JpaRepository<SchoolDepartmentEntity, String> {

    List<SchoolDepartmentEntity> findByStatus(String status);
}