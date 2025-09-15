package com.ey.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ey.entity.Questions;

public interface QuestionRepo extends JpaRepository<Questions,Long>{

}
