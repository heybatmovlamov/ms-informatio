package com.example.msinformation.mapper;

import com.example.msinformation.dao.entity.CategoryQuestionsEntity;
import com.example.msinformation.dao.entity.QuestionsEntity;
import com.example.msinformation.model.request.CategoryRequest;
import com.example.msinformation.model.response.CategoryView;
import com.example.msinformation.model.response.QuestionView;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.factory.Mappers;

import static org.mapstruct.InjectionStrategy.CONSTRUCTOR;
import static org.mapstruct.ReportingPolicy.IGNORE;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = CONSTRUCTOR,
        unmappedSourcePolicy = IGNORE,
        unmappedTargetPolicy = IGNORE)
public interface CategoryMapper {

    CategoryMapper INSTANCE = Mappers.getMapper(CategoryMapper.class);

    CategoryQuestionsEntity toEntity(CategoryRequest request);

    CategoryView toView(CategoryQuestionsEntity entity);
}
