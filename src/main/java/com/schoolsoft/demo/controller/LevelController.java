package com.schoolsoft.demo.controller;

import com.schoolsoft.demo.dto.LevelDto;
import com.schoolsoft.demo.service.LevelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v4/levels")
@Tag(name = "Level Management", description = "APIs for level CRUD operations")
@Validated
public class LevelController {

    @Autowired
    private LevelService levelService;

    @GetMapping
    @Operation(summary = "Get all levels", description = "Retrieve all levels")
    public ResponseEntity<List<LevelDto>> getAllLevels() {
        List<LevelDto> levels = levelService.getAllLevels();
        return ResponseEntity.ok(levels);
    }

    @PostMapping
    @Operation(summary = "Create level", description = "Create a new level")
    public ResponseEntity<LevelDto> createLevel(@Valid @RequestBody LevelDto levelDto) {
        LevelDto created = levelService.createLevel(levelDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update level", description = "Update an existing level")
    public ResponseEntity<LevelDto> updateLevel(@PathVariable Long id, @Valid @RequestBody LevelDto levelDto) {
        LevelDto updated = levelService.updateLevel(id, levelDto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete level", description = "Delete a level by ID")
    public ResponseEntity<Void> deleteLevel(@PathVariable Long id) {
        levelService.deleteLevel(id);
        return ResponseEntity.noContent().build();
    }
}