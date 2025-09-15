package com.ey.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ey.entity.Assessment;

public interface AssessmentRepo extends JpaRepository<Assessment,Long> {

}
