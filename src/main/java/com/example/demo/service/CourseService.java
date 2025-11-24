package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Course;
import com.example.demo.entity.ModuleEntity;
import com.example.demo.exception.CourseNotFoundException;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.ModuleEntityRepository;

import jakarta.transaction.Transactional;

@Service
public class CourseService implements CourseProject {
	@Autowired
	private CourseRepository courseRepo;

	@Autowired
	private ModuleEntityRepository moduleRepo;

	public Course addCourse(Course course) {
		return courseRepo.save(course);
	}

	public List<Course> getAllCourses() {
		return courseRepo.findAll();
	}

	public Course getCourseById(Long id) {
		return courseRepo.findById(id).orElseThrow(() -> new CourseNotFoundException("Course not found!"));
	}

	public Course updateCourse(Long id, Course course) {
		Course update = getCourseById(id);

		update.setTitle(course.getTitle());
		update.setCategory(course.getCategory());
		update.setDuration(course.getDuration());
		update.setModuleEntity(course.getModuleEntity());

		return courseRepo.save(update);
	}

	public void deleteCourse(Long id) {
		Course delete = getCourseById(id);
		courseRepo.delete(delete);
	}

	public List<Course> getByCategory(String category) {
		return courseRepo.findByCategory(category);
	}

	public List<Course> getByDurationRange(int min, int max) {
		return courseRepo.findByDurationBetween(min, max);
	}

	public List<Course> searchByTitle(String title) {
		return courseRepo.findByTitleContainingIgnoreCase(title);
	}

	public List<Course> filter(String category, int minDuration) {
		return courseRepo.findByCategoryAndDurationGreaterThanEqual(category, minDuration);
	}

	public List<Course> getSorted(String sortBy, String order) {
		Sort sort = order.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		return courseRepo.findAll(sort);
	}

	public boolean existsByTitle(String title) {
		return courseRepo.existsByTitle(title);
	}

	public long countByCategory(String category) {
		return courseRepo.countByCategory(category);
	}

	@Transactional
	public void deleteByTitle(String title) {
		if (!courseRepo.existsByTitle(title)) {
			throw new CourseNotFoundException("Course not found: " + title);
		}
		courseRepo.deleteByTitle(title);
	}

	public List<Course> titleStartsWith(String prefix) {
		return courseRepo.findByTitleStartingWithIgnoreCase(prefix);
	}

	public List<Course> titleEndsWith(String suffix) {
		return courseRepo.findByTitleEndingWithIgnoreCase(suffix);
	}

	public List<Course> multiFilter(String category, String prefix, int minDuration) {
		return courseRepo.findByCategoryAndTitleStartingWithAndDurationGreaterThanEqual(category, prefix, minDuration);
	}

	public ModuleEntity addModule(Long courseId, ModuleEntity moduleEntity) {
		Course course = courseRepo.findById(courseId)
				.orElseThrow(() -> new CourseNotFoundException("Course Not Found"));

		if (moduleEntity.getCourse() != null && moduleEntity.getCourse().getId().equals(courseId)) {
			throw new RuntimeException("Module already assigned to this course");
		}

		moduleEntity.setCourse(course);
		return moduleRepo.save(moduleEntity);
	}

	public List<ModuleEntity> getModules(Long courseId) {
		Course course = courseRepo.findById(courseId)
				.orElseThrow(() -> new CourseNotFoundException("Course Not Found"));

		return course.getModuleEntity();
	}

	public ModuleEntity moveModule(Long newCourseId, Long moduleId) {
		Course newCourse = courseRepo.findById(newCourseId).orElseThrow(() -> new RuntimeException("Course Not Found"));

		ModuleEntity module = moduleRepo.findById(moduleId).orElseThrow(() -> new RuntimeException("Module Not Found"));

		module.setCourse(newCourse);
		return moduleRepo.save(module);
	}

	public List<ModuleEntity> getAllModules() {
		return moduleRepo.findAll();
	}

	public ModuleEntity getModuleById(Long id) {
		return moduleRepo.findById(id).orElseThrow(() -> new RuntimeException("Module Not Found"));
	}

	public ModuleEntity createModule(ModuleEntity module) {
		if (module.getModuleTitle() == null || module.getModuleTitle().isBlank()) {
			throw new RuntimeException("Module title required");
		}
		return moduleRepo.save(module);
	}

	public ModuleEntity updateModule(Long id, ModuleEntity module) {
		ModuleEntity existing = moduleRepo.findById(id).orElseThrow(() -> new RuntimeException("Module Not Found"));

		existing.setModuleTitle(module.getModuleTitle());
		existing.setDifficulty(module.getDifficulty());
		existing.setDuration(module.getDuration());
		return moduleRepo.save(existing);
	}

	public void deleteModule(Long id) {
		ModuleEntity m = moduleRepo.findById(id).orElseThrow(() -> new RuntimeException("Module Not Found"));
		moduleRepo.delete(m);
	}

	public List<ModuleEntity> getModulesByCourse(Long courseId) {
		Course course = courseRepo.findById(courseId).orElseThrow(() -> new RuntimeException("Course Not Found"));
		return course.getModuleEntity();
	}

	public List<ModuleEntity> searchByTitle1(String keyword) {
		return moduleRepo.findByModuleTitleContainingIgnoreCase(keyword);
	}

	public List<ModuleEntity> filterModules(String difficulty, int minDuration) {
		return moduleRepo.findByDifficultyAndDurationGreaterThanEqual(difficulty, minDuration);
	}

	public List<ModuleEntity> durationRange(int min, int max) {
		return moduleRepo.findByDurationBetween(min, max);
	}
	
	public boolean existsByTitle1(String title) {
        return moduleRepo.existsByModuleTitle(title);
    }

    public long countByDifficulty(String difficulty) {
        return moduleRepo.countByDifficulty(difficulty);
    }

    @Transactional
    public int deleteByTitle1(String title) {
        int deleted = moduleRepo.deleteByModuleTitle(title);
        if (deleted == 0) {
            throw new RuntimeException("No module found with title: " + title);
        }
        return deleted;
    }

    public List<ModuleEntity> titleStartsWith1(String prefix) {
        return moduleRepo.findByModuleTitleStartingWithIgnoreCase(prefix);
    }

	public List<ModuleEntity> titleEndsWith1(String suffix) {
        return moduleRepo.findByModuleTitleEndingWithIgnoreCase(suffix);
    }

    public List<ModuleEntity> multiFilter(String difficulty, String prefix, Integer minDuration) {
        if (difficulty != null && difficulty.isBlank()) difficulty = null;
        if (prefix != null && prefix.isBlank()) prefix = null;
        return moduleRepo.findByDifficultyAndModuleTitleStartingWithAndDurationGreaterThanEqual(difficulty, prefix, minDuration);
    }
}
