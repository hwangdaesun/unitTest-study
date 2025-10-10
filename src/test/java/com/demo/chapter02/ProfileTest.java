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

    // 테스트 작성 시 반복문, 조건문, 데이터의 변형 확인

    @Test
    void matchesAnswerFalseWhenWeightIsMustMatch() {
        profile.add(new Answer(question, 0));
        criteria.add(new Criterion(new Answer(question, 1), Weight.MustMatch));

        boolean matches = profile.matches(criteria);

        assertFalse(matches);
    }

    @Test
    void matchAnswersTrueWhenWeightIsDontCare() {
        profile.add(new Answer(question, 0));
        criteria.add(new Criterion(new Answer(question, 0), Weight.DontCare));

        boolean matches = profile.matches(criteria);

        assertTrue(matches);
    }

    @Test
    void matchAnswersTrueWhenAnswerIsMatch(){
        profile.add(new Answer(question, 0));
        criteria.add(new Criterion(new Answer(question, 0), Weight.Important));

        boolean matches = profile.matches(criteria);

        assertTrue(matches);
    }

    @Test
    void matchAnswersFalseWhenAnswerIsNotMatch(){
        profile.add(new Answer(question, 0));
        criteria.add(new Criterion(new Answer(question, 1), Weight.Important));

        boolean matches = profile.matches(criteria);

        assertFalse(matches);
    }

    // assertFalse나 assertTrue의 경우 True or False로 단언할 수 있을 때 사용.


}
