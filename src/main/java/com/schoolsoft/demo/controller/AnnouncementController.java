package com.schoolsoft.demo.controller;

import com.schoolsoft.demo.dto.AnnouncementConfigDto;
import com.schoolsoft.demo.dto.ApiResponse;
import com.schoolsoft.demo.dto.DepartmentDto;
import com.schoolsoft.demo.dto.SettingRequest;
import com.schoolsoft.demo.service.AnnouncementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v4/announce2")
@Tag(name = "Announcement Management", description = "APIs for announcement configuration and department management")
@Validated
public class AnnouncementController {

    @Autowired
    private AnnouncementService announcementService;

    @GetMapping("/u/4/announce2002/r/form2")
    @Operation(summary = "Get announcement configuration", description = "Retrieve announcement configuration settings")
    public ResponseEntity<AnnouncementConfigDto> getAnnouncementConfig() {
        AnnouncementConfigDto config = announcementService.getAnnouncementConfig();
        return ResponseEntity.ok(config);
    }

    @GetMapping("/u/4/announce2002/r/form2_body18_u1dept")
    @Operation(summary = "Get departments", description = "Retrieve all active departments")
    public ResponseEntity<List<DepartmentDto>> getDepartments() {
        List<DepartmentDto> departments = announcementService.getDepartments();
        return ResponseEntity.ok(departments);
    }

    @PostMapping("/u/4/announce2002/r/form2_body2_radioTempopen")
    @Operation(summary = "Save setting", description = "Save announcement configuration setting")
    public ResponseEntity<ApiResponse> saveSetting(@Valid @RequestBody SettingRequest request) {
        announcementService.saveSetting(request.getSetting(), request.getValue());
        return ResponseEntity.ok(new ApiResponse("1"));
    }
}