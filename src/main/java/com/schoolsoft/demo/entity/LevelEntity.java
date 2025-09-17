package com.schoolsoft.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "LEVEL")
public class LevelEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "LEVEL_NAME")
    private String levelName;

    @Column(name = "LEVEL_CODE")
    private String levelCode;

    @Column(name = "DESCRIPTION")
    private String description;

    public LevelEntity() {}

    public LevelEntity(String levelName, String levelCode, String description) {
        this.levelName = levelName;
        this.levelCode = levelCode;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLevelName() {
        return levelName;
    }

    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }

    public String getLevelCode() {
        return levelCode;
    }

    public void setLevelCode(String levelCode) {
        this.levelCode = levelCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}