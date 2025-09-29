package com.demo.chapter01;

import static org.junit.jupiter.api.Assertions.*;

import jdk.jfr.Description;
import org.junit.jupiter.api.Test;

class ScoreCollectionTest {


    // 테스트 메서드 이름에는 시험하는 시나리오를 정확하게 요약해야한다.
    // 개인적으로 영어로 시나리오를 정확히 작성하기가 어려웠는데, 어떤 기법이 있는 지 찾아서 정리해보는 것도 좋을 듯하다.
    @Test
    @Description(value = "5 + 7 / 2 = 6")
    void answersArithmeticMeanOfTwoNumbers() {
        // given
        ScoreCollection scoreCollection = new ScoreCollection();
        scoreCollection.add(() -> 5);
        scoreCollection.add(() -> 7);

        // when
        int actualResult = scoreCollection.arithmeticMean();

        // then
        assertEquals(6, actualResult);
    }

    @Test
    void answersArithmeticMeanOfZeroNumbers() {
        // given
        ScoreCollection scoreCollection = new ScoreCollection();

        // when
        int actualResult = scoreCollection.arithmeticMean();

        assertEquals(0, actualResult);
    }
}
