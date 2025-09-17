package com.schoolsoft.demo.service;

import com.schoolsoft.demo.dto.LevelDto;
import com.schoolsoft.demo.entity.LevelEntity;
import com.schoolsoft.demo.repository.LevelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LevelService {

    @Autowired
    private LevelRepository levelRepository;

    public List<LevelDto> getAllLevels() {
        List<LevelEntity> levels = levelRepository.findAll();
        return levels.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public LevelDto createLevel(LevelDto levelDto) {
        LevelEntity entity = new LevelEntity(
                levelDto.getLevelName(),
                levelDto.getLevelCode(),
                levelDto.getDescription()
        );
        LevelEntity saved = levelRepository.save(entity);
        return convertToDto(saved);
    }

    public LevelDto updateLevel(Long id, LevelDto levelDto) {
        LevelEntity entity = levelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Level not found with id: " + id));

        entity.setLevelName(levelDto.getLevelName());
        entity.setLevelCode(levelDto.getLevelCode());
        entity.setDescription(levelDto.getDescription());

        LevelEntity updated = levelRepository.save(entity);
        return convertToDto(updated);
    }

    public void deleteLevel(Long id) {
        if (!levelRepository.existsById(id)) {
            throw new RuntimeException("Level not found with id: " + id);
        }
        levelRepository.deleteById(id);
    }

    private LevelDto convertToDto(LevelEntity entity) {
        return new LevelDto(
                entity.getId(),
                entity.getLevelName(),
                entity.getLevelCode(),
                entity.getDescription()
        );
    }
}