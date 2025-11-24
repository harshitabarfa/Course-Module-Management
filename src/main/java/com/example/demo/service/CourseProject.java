package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Course;
import com.example.demo.entity.ModuleEntity;

public interface CourseProject {
	public List<Course> getAllCourses();

	public Course addCourse(Course course);

	public Course getCourseById(Long id);

	public Course updateCourse(Long id, Course course);

	public List<Course> getByCategory(String category);

	public List<Course> getByDurationRange(int min, int max);

	public List<Course> searchByTitle(String title);

	public List<Course> filter(String category, int minDuration);

	List<Course> getSorted(String sortBy, String order);

	boolean existsByTitle(String title);

	long countByCategory(String category);

	void deleteByTitle(String title);

	List<Course> titleStartsWith(String prefix);

	List<Course> titleEndsWith(String suffix);
	
	public List<Course> multiFilter(String category, String prefix, int minDuration);
	
	public ModuleEntity addModule(Long courseId, ModuleEntity moduleEntity);
	
	public List<ModuleEntity> getModules(Long courseId);
	
	public ModuleEntity moveModule(Long newCourseId, Long moduleId);
	
	public List<ModuleEntity> getAllModules();
	
	public ModuleEntity getModuleById(Long id);
	
	public ModuleEntity createModule(ModuleEntity module);
	
	public ModuleEntity updateModule(Long id, ModuleEntity module);
	
	public void deleteModule(Long id);
	
	public List<ModuleEntity> getModulesByCourse(Long courseId);
	
	public List<ModuleEntity> searchByTitle1(String keyword);
	
	public List<ModuleEntity> filterModules(String difficulty, int minDuration);
	
	public boolean existsByTitle1(String title);
	
	public long countByDifficulty(String difficulty);
	
	public int deleteByTitle1(String title);
	
	public List<ModuleEntity> titleStartsWith1(String prefix);
	
	public List<ModuleEntity> titleEndsWith1(String suffix);
	
	public List<ModuleEntity> multiFilter(String difficulty, String prefix, Integer minDuration);
}
