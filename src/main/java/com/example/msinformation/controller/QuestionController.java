package com.example.msinformation.controller;

import com.example.msinformation.model.enums.CategoriesEnum;
import com.example.msinformation.model.request.QuestionRequest;
import com.example.msinformation.model.response.AnswerCorrectResponse;
import com.example.msinformation.model.response.QuestionView;
import com.example.msinformation.service.QuestionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@Controller
@RequiredArgsConstructor
@RequestMapping("/v1/api/questions")
public class QuestionController {

    private final QuestionService service;

    @GetMapping
    public ResponseEntity<List<QuestionView>> getQuestions(@RequestParam CategoriesEnum  categories) {
        log.info(categories.toString());
        return ResponseEntity.ok(service.getQuestions(categories));
    }

    @PostMapping
    public ResponseEntity<QuestionView> createQuestion(@RequestBody QuestionRequest request){
       return ResponseEntity.ok(service.createQuestion(request));
    }

    @GetMapping("/answer")
    public ResponseEntity<AnswerCorrectResponse> getAnswerCorrectResponse(@RequestParam CategoriesEnum  categories){
        return ResponseEntity.ok(service.getCorrectResponse(categories));
    }


}
