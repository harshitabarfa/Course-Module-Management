package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.ModuleEntity;

public interface ModuleEntityRepository extends JpaRepository<ModuleEntity, Long> {

	List<ModuleEntity> findByModuleTitleContainingIgnoreCase(String keyword);

	List<ModuleEntity> findByDifficultyAndDurationGreaterThanEqual(String difficulty, int minDuration);

	List<ModuleEntity> findByDurationBetween(int min, int max);

	boolean existsByModuleTitle(String title);

	long countByDifficulty(String difficulty);

	int deleteByModuleTitle(String title);

	List<ModuleEntity> findByModuleTitleStartingWithIgnoreCase(String prefix);

	List<ModuleEntity> findByModuleTitleEndingWithIgnoreCase(String suffix);

	List<ModuleEntity> findByDifficultyAndModuleTitleStartingWithAndDurationGreaterThanEqual(String difficulty,
			String prefix, Integer minDuration);
}
