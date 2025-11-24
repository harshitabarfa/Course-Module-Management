package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
	List<Course> findByCategory(String category);

	List<Course> findByTitleContainingIgnoreCase(String title);

	List<Course> findByDurationBetween(int min, int max);

	List<Course> findByCategoryAndDurationGreaterThanEqual(String category, int minDuration);

	boolean existsByTitle(String title);

	long countByCategory(String category);

	@Modifying
	@Query("DELETE FROM Course c WHERE c.title = :title")
	void deleteByTitle(String title);

	List<Course> findByTitleStartingWithIgnoreCase(String prefix);

	List<Course> findByTitleEndingWithIgnoreCase(String suffix);

	List<Course> findByCategoryAndTitleStartingWithAndDurationGreaterThanEqual(String category, String prefix,
			int minDuration);
}
