package com.example.msinformation.dao.repository;

import com.example.msinformation.dao.entity.AnswerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<AnswerEntity,Integer> {

    AnswerEntity findAllByUserId(Integer userId);
}
