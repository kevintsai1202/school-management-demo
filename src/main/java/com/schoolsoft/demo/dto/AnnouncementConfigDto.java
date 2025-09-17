package com.schoolsoft.demo.dto;

public class AnnouncementConfigDto {
    private String tempOpen;
    private String tempShowName;
    private String tempShowTitle;
    private String tempPage;

    public AnnouncementConfigDto() {}

    public AnnouncementConfigDto(String tempOpen, String tempShowName, String tempShowTitle, String tempPage) {
        this.tempOpen = tempOpen;
        this.tempShowName = tempShowName;
        this.tempShowTitle = tempShowTitle;
        this.tempPage = tempPage;
    }

    public String getTempOpen() {
        return tempOpen;
    }

    public void setTempOpen(String tempOpen) {
        this.tempOpen = tempOpen;
    }

    public String getTempShowName() {
        return tempShowName;
    }

    public void setTempShowName(String tempShowName) {
        this.tempShowName = tempShowName;
    }

    public String getTempShowTitle() {
        return tempShowTitle;
    }

    public void setTempShowTitle(String tempShowTitle) {
        this.tempShowTitle = tempShowTitle;
    }

    public String getTempPage() {
        return tempPage;
    }

    public void setTempPage(String tempPage) {
        this.tempPage = tempPage;
    }
}