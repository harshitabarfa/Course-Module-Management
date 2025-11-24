package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Course;
import com.example.demo.entity.ModuleEntity;
import com.example.demo.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

	@Autowired
	private CourseService service;

	@PostMapping
	public ResponseEntity<Course> addCourse(@RequestBody Course course) {
		return ResponseEntity.ok(service.addCourse(course));
	}

	@GetMapping
	public ResponseEntity<List<Course>> getAllCourses() {
		return ResponseEntity.ok(service.getAllCourses());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Course> getCourse(@PathVariable Long id) {
		return ResponseEntity.ok(service.getCourseById(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course course) {
		return ResponseEntity.ok(service.updateCourse(id, course));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
		service.deleteCourse(id);
		return ResponseEntity.ok("Course Deleted Successfully!");
	}

	@GetMapping("/category/{cat}")
	public List<Course> getByCategory(@PathVariable String cat) {
		return service.getByCategory(cat);
	}

	@GetMapping("/duration")
	public List<Course> getByDuration(@RequestParam int min, @RequestParam int max) {
		return service.getByDurationRange(min, max);
	}

	@GetMapping("/search")
	public List<Course> searchByTitle(@RequestParam String title) {
		return service.searchByTitle(title);
	}

	@GetMapping("/filter")
	public List<Course> filter(@RequestParam String category, @RequestParam int minDuration) {
		return service.filter(category, minDuration);
	}

	@GetMapping("/sorted")
	public List<Course> sorted(@RequestParam String sortBy, @RequestParam(defaultValue = "asc") String order) {
		return service.getSorted(sortBy, order);
	}

	@GetMapping("/exists")
	public boolean exists(@RequestParam String title) {
		return service.existsByTitle(title);
	}

	@GetMapping("/count")
	public long count(@RequestParam String category) {
		return service.countByCategory(category);
	}

	@DeleteMapping("/title/{title}")
	public ResponseEntity<String> deleteByTitle(@PathVariable String title) {
		service.deleteByTitle(title);
		return ResponseEntity.ok("Deleted successfully!");
	}

	@GetMapping("/starts/{prefix}")
	public List<Course> starts(@PathVariable String prefix) {
		return service.titleStartsWith(prefix);
	}

	@GetMapping("/ends/{suffix}")
	public List<Course> ends(@PathVariable String suffix) {
		return service.titleEndsWith(suffix);
	}

	@GetMapping("/multifilter")
	public List<Course> multiFilter(@RequestParam String category, @RequestParam String prefix, @RequestParam int min) {
		return service.multiFilter(category, prefix, min);
	}

	@PostMapping("/{courseId}/modules")
	public ModuleEntity addModule(@PathVariable Long courseId, @RequestBody ModuleEntity moduleEntity) {
		return service.addModule(courseId, moduleEntity);
	}

	@GetMapping("/{courseId}/modules")
	public List<ModuleEntity> getModulesByCourse(@PathVariable Long courseId) {
		return service.getModulesByCourse(courseId);
	}

	@PutMapping("/modules/{moduleId}/move/{newCourseId}")
	public ModuleEntity moveModule(@PathVariable Long moduleId, @PathVariable Long newCourseId) {
		return service.moveModule(newCourseId, moduleId);
	}
	
	@GetMapping("/modules")
	public List<ModuleEntity> getAllModules() {
		return service.getAllModules();
	}

	@GetMapping("/modules/{id}")
	public ModuleEntity getModuleById(@PathVariable Long id) {
		return service.getModuleById(id);
	}

	@PostMapping("/modules")
	public ModuleEntity createModule(@RequestBody ModuleEntity module) {
		return service.createModule(module);
	}

	@PutMapping("/modules/{id}")
	public ModuleEntity updateModule(@PathVariable Long id, @RequestBody ModuleEntity module) {
		return service.updateModule(id, module);
	}

	@DeleteMapping("/modules/{id}")
	public ResponseEntity<String> deleteModule(@PathVariable Long id) {
		service.deleteModule(id);
		return ResponseEntity.ok("Module deleted successfully!");
	}

	@GetMapping("/modules/search")
	public List<ModuleEntity> search(@RequestParam String keyword) {
		return service.searchByTitle1(keyword);
	}

	@GetMapping("/modules/filter")
	public List<ModuleEntity> filterModules(@RequestParam String difficulty, @RequestParam int minDuration) {
		return service.filterModules(difficulty, minDuration);
	}

	@GetMapping("/modules/duration")
	public List<ModuleEntity> durationRange(@RequestParam int min, @RequestParam int max) {
		return service.durationRange(min, max);
	}

	@GetMapping("/modules/exists")
	public boolean existsModule(@RequestParam String title) {
		return service.existsByTitle1(title);
	}

	@GetMapping("/modules/count")
	public long countByDifficulty(@RequestParam String difficulty) {
		return service.countByDifficulty(difficulty);
	}

	@DeleteMapping("/modules/delete/{title}")
	public ResponseEntity<String> deleteByTitle1(@PathVariable String title) {
		service.deleteByTitle1(title);
		return ResponseEntity.ok("Module deleted by title!");
	}

	@GetMapping("/modules/starts/{prefix}")
	public List<ModuleEntity> starts1(@PathVariable String prefix) {
		return service.titleStartsWith1(prefix);
	}

	@GetMapping("/modules/ends/{suffix}")
	public List<ModuleEntity> ends1(@PathVariable String suffix) {
		return service.titleEndsWith1(suffix);
	}

	@GetMapping("/modules/multifilter")
	public List<ModuleEntity> multiFilterModules(@RequestParam(required = false) String difficulty,
			@RequestParam(required = false) String prefix, @RequestParam Integer minDuration) {
		return service.multiFilter(difficulty, prefix, minDuration);
	}
}
