package com.demo.chapter05;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

class StatCompilerTest {

    private StatCompiler statCompiler;
    private List<BooleanAnswer> answers;
    private Map<Integer, String> questionText;

    @Test
    void responsesByQuestionAnswersCountsByQuestionText() {
        statCompiler = new StatCompiler();
        answers = List.of(new BooleanAnswer(1, true),
                new BooleanAnswer(1, false),
                new BooleanAnswer(2, false),
                new BooleanAnswer(2, true),
                new BooleanAnswer(2, true),
                new BooleanAnswer(3, true));
        questionText = Map.of(1, "Question 1", 2, "Question 2", 3, "Question 3");

        Map<String, Map<Boolean, AtomicInteger>> responses = statCompiler.responsesByQuestion(answers, questionText);

        assertAll(
                () -> assertEquals(1, getResponseCount(responses, "Question 1", true)),
                () -> assertEquals(1, getResponseCount(responses, "Question 1", false)),
                () -> assertEquals(2, getResponseCount(responses, "Question 2", true)),
                () -> assertEquals(1, getResponseCount(responses, "Question 2", false)),
                () -> assertEquals(1, getResponseCount(responses, "Question 3", true))
        );

    }

    private int getResponseCount(Map<String, Map<Boolean, AtomicInteger>> responses, String question, boolean answer) {
        return responses.get(question).get(answer).get();
    }

}
