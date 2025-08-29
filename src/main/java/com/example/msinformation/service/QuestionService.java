package com.example.msinformation.service;

import com.example.msinformation.dao.entity.AnswerEntity;
import com.example.msinformation.dao.entity.CategoryQuestionsEntity;
import com.example.msinformation.dao.entity.QuestionsEntity;
import com.example.msinformation.dao.repository.AnswerRepository;
import com.example.msinformation.dao.repository.CategoryQuestionRepository;
import com.example.msinformation.dao.repository.QuestionRepository;
import com.example.msinformation.mapper.AnswerMapper;
import com.example.msinformation.mapper.CategoryMapper;
import com.example.msinformation.mapper.QuestionMapper;
import com.example.msinformation.model.enums.CategoriesEnum;
import com.example.msinformation.model.request.AnswerRequest;
import com.example.msinformation.model.request.CategoryRequest;
import com.example.msinformation.model.request.QuestionRequest;
import com.example.msinformation.model.response.AnswerCorrectResponse;
import com.example.msinformation.model.response.CategoryView;
import com.example.msinformation.model.response.QuestionView;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final CategoryQuestionRepository categoryQuestionRepository;
    private final QuestionMapper questionMapper;
    private final CategoryMapper categoryMapper;

    public List<QuestionView> getQuestions(final CategoriesEnum categories) {
        CategoryQuestionsEntity category = categoryQuestionRepository.findByCategoryName(categories.name()).orElseThrow();
        return questionMapper.toView(questionRepository.findAllByCategoryId(category.getId()));
    }

    public AnswerCorrectResponse getCorrectResponse(final CategoriesEnum categoriesEnum) {
        AnswerCorrectResponse response = AnswerCorrectResponse.builder().build();
        List<QuestionView> questions = getQuestions(categoriesEnum);
        questions.forEach(question -> {
            Integer questionId = question.getId();
            String answer = question.getCorrectAnswer();
            response.getAnswer().put(questionId, answer);
        });
        return response;
    }

    @Transactional
    public QuestionView createQuestion(final QuestionRequest request) {
        String categoryName = request.getCategoryRequest().getCategoryName();

        CategoryQuestionsEntity category = categoryQuestionRepository
                .findByCategoryName(categoryName)
                .orElseGet(() -> {
                    CategoryQuestionsEntity categoryQuestions = CategoryQuestionsEntity.builder()
                            .categoryName(request.getCategoryRequest().getCategoryName())
                            .build();
                    return categoryQuestionRepository.save(categoryQuestions);
                });

        QuestionsEntity entity = questionMapper.toEntity(request);
        entity.setCategory(category);

        return questionMapper.toView(questionRepository.save(entity));
    }

}
