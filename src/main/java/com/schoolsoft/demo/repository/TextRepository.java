package com.schoolsoft.demo.repository;

import com.schoolsoft.demo.entity.TextEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TextRepository extends JpaRepository<TextEntity, String> {

    @Query("SELECT t FROM TextEntity t WHERE t.textTitle LIKE %:pattern%")
    List<TextEntity> findByTextTitleContaining(@Param("pattern") String pattern);
}