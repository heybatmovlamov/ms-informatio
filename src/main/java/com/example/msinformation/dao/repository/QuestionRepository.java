package com.example.msinformation.dao.repository;

import com.example.msinformation.dao.entity.QuestionsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<QuestionsEntity,Integer> {

    List<QuestionsEntity> findAllByCategoryId(Integer id);
}
