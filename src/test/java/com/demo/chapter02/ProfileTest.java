package com.demo.chapter02;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ProfileTest {

    // 반복문, 조건문 확인
    // 데이터의 변형

    @Test
    void matchesAnswerFalseWhenCriteriaIsNull(){
        Profile profile = new Profile("Test Profile Name");
        Question question = new BooleanQuestion(1, "Question Text");
        Answer answer = new Answer(question, 0);
        profile.add(answer);

        Criteria critera = new Criteria();
        Answer criteriaAnswer = new Answer(question, 1);
        Criterion criterion = new Criterion(criteriaAnswer, Weight.MustMatch);
        critera.add(criterion);

        boolean matches = profile.matches(critera);

        assertFalse(matches);
    }

    @Test
    void matchAnswersTrueWhenWeightIsDontCare(){
        Profile profile = new Profile("Test Profile Name");
        Question question = new BooleanQuestion(1, "Question Text");
        Answer answer = new Answer(question, 0);
        profile.add(answer);

        Criteria critera = new Criteria();
        Answer criteriaAnswer = new Answer(question, 0);
        Criterion criterion = new Criterion(criteriaAnswer, Weight.DontCare);
        critera.add(criterion);

        boolean matches = profile.matches(critera);

        assertTrue(matches);
    }
}
