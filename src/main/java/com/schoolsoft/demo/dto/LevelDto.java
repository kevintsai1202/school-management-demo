package com.schoolsoft.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class LevelDto {
    private Long id;

    @NotBlank(message = "Level name is required")
    private String levelName;

    @NotBlank(message = "Level code is required")
    private String levelCode;

    private String description;

    public LevelDto() {}

    public LevelDto(Long id, String levelName, String levelCode, String description) {
        this.id = id;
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