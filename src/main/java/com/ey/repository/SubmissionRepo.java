package com.ey.repository;

import java.util.List;

import com.ey.entity.Result;

import org.springframework.data.jpa.repository.JpaRepository;



public interface SubmissionRepo extends JpaRepository<Result,Long>{
	List<Result> findByUserId(Long userId);
	List<Result> findByAssessmentId(Long assessmentId);
	

}
