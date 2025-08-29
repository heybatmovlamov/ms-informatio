package com.example.msinformation.dao.repository;

import com.example.msinformation.dao.entity.CategoryQuestionsEntity;
import com.example.msinformation.model.enums.CategoriesEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryQuestionRepository extends JpaRepository<CategoryQuestionsEntity,Integer> {
    
    Optional<CategoryQuestionsEntity> findByCategoryName(String categoryName);
}
