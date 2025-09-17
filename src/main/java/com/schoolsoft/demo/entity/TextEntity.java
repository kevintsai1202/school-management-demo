package com.schoolsoft.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "TEXT")
public class TextEntity {

    @Id
    @Column(name = "TEXT_TITLE")
    private String textTitle;

    @Column(name = "TEXT_CONTENT")
    private String textContent;

    public TextEntity() {}

    public TextEntity(String textTitle, String textContent) {
        this.textTitle = textTitle;
        this.textContent = textContent;
    }

    public String getTextTitle() {
        return textTitle;
    }

    public void setTextTitle(String textTitle) {
        this.textTitle = textTitle;
    }

    public String getTextContent() {
        return textContent;
    }

    public void setTextContent(String textContent) {
        this.textContent = textContent;
    }
}