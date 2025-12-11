package com.resumeBuilder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resumeBuilder.entity.CustomSection;

public interface CustomSectionRepository extends JpaRepository<CustomSection, Long> {}

