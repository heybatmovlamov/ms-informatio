package com.example.msinformation.service;

import com.example.msinformation.dao.entity.AnswerEntity;
import com.example.msinformation.dao.repository.AnswerRepository;
import com.example.msinformation.dao.repository.QuestionRepository;
import com.example.msinformation.mapper.AnswerMapper;
import com.example.msinformation.model.request.AnswerRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AnswerService {

    private final AnswerRepository answerRepository;
    private final AnswerMapper answerMapper;
    private final QuestionRepository questionRepository;

    public void sendAnswer(AnswerRequest answerRequest) {
        AnswerEntity save = answerRepository.save(answerMapper.toEntity(answerRequest));
        log.info("Answer save is {}", save);
    }

    public boolean checkAnswer(AnswerRequest answerRequest) {
        return false;
    }
}
