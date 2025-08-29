package com.example.msinformation.controller;

import com.example.msinformation.model.request.AnswerRequest;
import com.example.msinformation.service.AnswerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api/answer")
@RequiredArgsConstructor
public class AnswerController {

    private final AnswerService service;

    @PostMapping
    public ResponseEntity<Void> sendAnswer(AnswerRequest answerRequest) {
        service.sendAnswer(answerRequest);
        return ResponseEntity.ok().build();
    }
}
