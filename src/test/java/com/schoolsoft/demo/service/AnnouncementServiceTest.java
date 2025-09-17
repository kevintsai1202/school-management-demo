package com.schoolsoft.demo.service;

import com.schoolsoft.demo.dto.AnnouncementConfigDto;
import com.schoolsoft.demo.dto.DepartmentDto;
import com.schoolsoft.demo.entity.SchoolDepartmentEntity;
import com.schoolsoft.demo.entity.TextEntity;
import com.schoolsoft.demo.repository.SchoolDepartmentRepository;
import com.schoolsoft.demo.repository.TextRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AnnouncementServiceTest {

    @Mock
    private TextRepository textRepository;

    @Mock
    private SchoolDepartmentRepository departmentRepository;

    @InjectMocks
    private AnnouncementService announcementService;

    @BeforeEach
    void setUp() {
    }

    @Test
    void testGetAnnouncementConfig() {
        List<TextEntity> mockConfigs = Arrays.asList(
                new TextEntity("tempopn_open", "1"),
                new TextEntity("tempopn_showName", "1"),
                new TextEntity("tempopn_showTitle", "1"),
                new TextEntity("tempopn_page", "1")
        );

        when(textRepository.findByTextTitleContaining("temp")).thenReturn(mockConfigs);

        AnnouncementConfigDto result = announcementService.getAnnouncementConfig();

        assertNotNull(result);
        assertEquals("1", result.getTempOpen());
        assertEquals("1", result.getTempShowName());
        assertEquals("1", result.getTempShowTitle());
        assertEquals("1", result.getTempPage());
    }

    @Test
    void testGetDepartments() {
        List<SchoolDepartmentEntity> mockDepartments = Arrays.asList(
                new SchoolDepartmentEntity("001", "資訊部", "1"),
                new SchoolDepartmentEntity("002", "教務部", "1")
        );

        when(departmentRepository.findByStatus("1")).thenReturn(mockDepartments);

        List<DepartmentDto> result = announcementService.getDepartments();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("001", result.get(0).getDeptId());
        assertEquals("資訊部", result.get(0).getDeptName());
    }

    @Test
    void testSaveSetting() {
        TextEntity existingEntity = new TextEntity("tempopn_open", "0");
        when(textRepository.findById("tempopn_open")).thenReturn(Optional.of(existingEntity));
        when(textRepository.save(any(TextEntity.class))).thenReturn(existingEntity);

        announcementService.saveSetting("tempopn_open", "1");

        verify(textRepository).save(any(TextEntity.class));
        assertEquals("1", existingEntity.getTextContent());
    }
}