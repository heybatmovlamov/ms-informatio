package com.example.msinformation.mapper;

import com.example.msinformation.dao.entity.QuestionsEntity;
import com.example.msinformation.model.request.QuestionRequest;
import com.example.msinformation.model.response.QuestionView;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.factory.Mappers;

import java.util.List;

import static org.mapstruct.InjectionStrategy.CONSTRUCTOR;
import static org.mapstruct.ReportingPolicy.IGNORE;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = CONSTRUCTOR,
        unmappedSourcePolicy = IGNORE,
        unmappedTargetPolicy = IGNORE)
public interface QuestionMapper {

    QuestionMapper INSTANCE = Mappers.getMapper(QuestionMapper.class);

    List<QuestionView> toView(List<QuestionsEntity> entities);

    QuestionView toView(QuestionsEntity entity);

    @Mapping(source = "categoryRequest", target = "category")
    QuestionsEntity toEntity(QuestionRequest request);
}
