package com.schoolsoft.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "CATEGORY")
public class CategoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CHINESE_NAME")
    private String chineseName;

    @Column(name = "ENGLISH_NAME")
    private String englishName;

    @Column(name = "GROUP_CODE")
    private String groupCode;

    public CategoryEntity() {}

    public CategoryEntity(String chineseName, String englishName, String groupCode) {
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