package com.example.msinformation.mapper;

import com.example.msinformation.dao.entity.AnswerEntity;
import com.example.msinformation.dao.entity.QuestionsEntity;
import com.example.msinformation.model.request.AnswerRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.factory.Mappers;

import static org.mapstruct.InjectionStrategy.CONSTRUCTOR;
import static org.mapstruct.ReportingPolicy.IGNORE;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = CONSTRUCTOR,
        unmappedSourcePolicy = IGNORE,
        unmappedTargetPolicy = IGNORE)
public interface AnswerMapper {

    CategoryMapper INSTANCE = Mappers.getMapper(CategoryMapper.class);

    default AnswerEntity toEntity(AnswerRequest dto) {
        if (dto == null) {
            return null;
        }

        AnswerEntity entity = new AnswerEntity();
        entity.setAnswer(dto.getAnswer());
        entity.setUserId(dto.getUserId());

        if (dto.getQuestionId() != null) {
            QuestionsEntity question = new QuestionsEntity();
            question.setId(dto.getQuestionId()); // yalnız id set edirik
            entity.setQuestion(question);
        }

        return entity;
    }

}