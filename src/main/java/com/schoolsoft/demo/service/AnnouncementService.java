package com.schoolsoft.demo.service;

import com.schoolsoft.demo.dto.AnnouncementConfigDto;
import com.schoolsoft.demo.dto.DepartmentDto;
import com.schoolsoft.demo.entity.SchoolDepartmentEntity;
import com.schoolsoft.demo.entity.TextEntity;
import com.schoolsoft.demo.repository.SchoolDepartmentRepository;
import com.schoolsoft.demo.repository.TextRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnnouncementService {

    @Autowired
    private TextRepository textRepository;

    @Autowired
    private SchoolDepartmentRepository departmentRepository;

    public AnnouncementConfigDto getAnnouncementConfig() {
        List<TextEntity> configs = textRepository.findByTextTitleContaining("temp");

        AnnouncementConfigDto dto = new AnnouncementConfigDto();
        for (TextEntity config : configs) {
            String title = config.getTextTitle();
            String content = config.getTextContent();

            if ("tempopn_open".equals(title)) {
                dto.setTempOpen(content);
            } else if ("tempopn_showName".equals(title)) {
                dto.setTempShowName(content);
            } else if ("tempopn_showTitle".equals(title)) {
                dto.setTempShowTitle(content);
            } else if ("tempopn_page".equals(title)) {
                dto.setTempPage(content);
            }
        }

        if (dto.getTempOpen() == null) dto.setTempOpen("1");
        if (dto.getTempShowName() == null) dto.setTempShowName("1");
        if (dto.getTempShowTitle() == null) dto.setTempShowTitle("1");
        if (dto.getTempPage() == null) dto.setTempPage("1");

        return dto;
    }

    public List<DepartmentDto> getDepartments() {
        List<SchoolDepartmentEntity> departments = departmentRepository.findByStatus("1");
        return departments.stream()
                .map(dept -> new DepartmentDto(dept.getDeptId(), dept.getDeptName()))
                .collect(Collectors.toList());
    }

    public void saveSetting(String setting, String value) {
        TextEntity textEntity = textRepository.findById(setting)
                .orElse(new TextEntity(setting, value));
        textEntity.setTextContent(value);
        textRepository.save(textEntity);
    }
}