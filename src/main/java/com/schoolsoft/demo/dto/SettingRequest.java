package com.schoolsoft.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class SettingRequest {
    @NotBlank(message = "Setting name is required")
    private String setting;

    @NotBlank(message = "Value is required")
    private String value;

    public SettingRequest() {}

    public SettingRequest(String setting, String value) {
        this.setting = setting;
        this.value = value;
    }

    public String getSetting() {
        return setting;
    }

    public void setSetting(String setting) {
        this.setting = setting;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}