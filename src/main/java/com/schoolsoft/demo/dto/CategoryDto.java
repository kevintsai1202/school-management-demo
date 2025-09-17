package com.schoolsoft.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class CategoryDto {
    private Long id;

    @NotBlank(message = "Chinese name is required")
    private String chineseName;

    @NotBlank(message = "English name is required")
    private String englishName;

    @NotBlank(message = "Group code is required")
    private String groupCode;

    public CategoryDto() {}

    public CategoryDto(Long id, String chineseName, String englishName, String groupCode) {
        this.id = id;
        this.chineseName = chineseName;
        this.englishName = englishName;
        this.groupCode = groupCode;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getChineseName() {
        return chineseName;
    }

    public void setChineseName(String chineseName) {
        this.chineseName = chineseName;
    }

    public String getEnglishName() {
        return englishName;
    }

    public void setEnglishName(String englishName) {
        this.englishName = englishName;
    }

    public String getGroupCode() {
        return groupCode;
    }

    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }
}