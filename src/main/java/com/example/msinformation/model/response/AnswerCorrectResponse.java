package com.example.msinformation.model.response;

import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@Builder
public class AnswerCorrectResponse {

    @Builder.Default
    private Map<Integer,String> answer = new HashMap<>();
}
