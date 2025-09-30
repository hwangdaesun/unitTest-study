package com.demo.chapter02;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProfileTest {

    private Profile profile;
    private BooleanQuestion question;
    private Criteria criteria;

    @BeforeEach
    public void init() {
        profile = new Profile("Test Profile Name");
        question = new BooleanQuestion(1, "Question Text");
        criteria = new Criteria();
    }
    // 반복문, 조건문 확인
    // 데이터의 변형

    @Test
    void matchesAnswerFalseWhenCriteriaIsNull() {
        Answer answer = new Answer(question, 0);
        profile.add(answer);

        Answer criteriaAnswer = new Answer(question, 1);
        Criterion criterion = new Criterion(criteriaAnswer, Weight.MustMatch);
        criteria.add(criterion);

        boolean matches = profile.matches(criteria);

        assertFalse(matches);
    }

    @Test
    void matchAnswersTrueWhenWeightIsDontCare() {
        Answer answer = new Answer(question, 0);
        profile.add(answer);

        Answer criteriaAnswer = new Answer(question, 0);
        Criterion criterion = new Criterion(criteriaAnswer, Weight.DontCare);
        criteria.add(criterion);

        boolean matches = profile.matches(criteria);

        assertTrue(matches);
    }
}
