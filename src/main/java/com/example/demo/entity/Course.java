package com.example.demo.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String title;
	private String category;
	private int duration;

	@OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
	private List<ModuleEntity> moduleEntity = new ArrayList<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public List<ModuleEntity> getModuleEntity() {
		return moduleEntity;
	}

	public void setModuleEntity(List<ModuleEntity> moduleEntity) {
		this.moduleEntity = moduleEntity;
	}

	public Course() {
		super();
	}

	public Course(Long id, String title, String category, int duration, List<ModuleEntity> moduleEntity) {
		super();
		this.id = id;
		this.title = title;
		this.category = category;
		this.duration = duration;
		this.moduleEntity = moduleEntity;
	}
}
