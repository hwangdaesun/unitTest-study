package com.demo.chapter05;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class StatCompiler {
    static Question q1 = new BooleanQuestion("Tuition reimbursement?");
    static Question q2 = new BooleanQuestion("Relocation package?");

    class QuestionController {
        Question find(int id) {
            if (id == 1) {
                return q1;
            } else {
                return q2;
            }
        }
    }

    private QuestionController controller = new QuestionController();

    public Map<Integer, String> questionText(List<BooleanAnswer> answers) {
        Map<Integer, String> questionText = new HashMap<>();
        answers.stream().forEach(
                answer -> questionText.put(answer.getQuestionId(), controller.find(answer.getQuestionId()).getText()));
        return questionText;
    }

    public Map<String, Map<Boolean, AtomicInteger>> responsesByQuestion(List<BooleanAnswer> answers,
                                                                        Map<Integer, String> questionText) {
        Map<Integer, Map<Boolean, AtomicInteger>> responses = new HashMap<>();
        answers.stream().forEach(answer -> incrementHistogram(responses, answer));
        return convertHistogramIdsToText(questionText, responses);
    }
//
//    private Map<String, Map<Boolean, AtomicInteger>> convertHistogramIdsToText(
//            Map<Integer, Map<Boolean, AtomicInteger>> responses) {
//        Map<String, Map<Boolean, AtomicInteger>> textResponses = new HashMap<>();
//        responses.keySet().stream().forEach(id ->
//                textResponses.put(controller.find(id).getText(), responses.get(id)));
//        return textResponses;
//    }
//    convertHistogramIdsToText 메서드 내부를 보면, controller.find(id).getText() 는 데이터베이스에 쿼리를 날리는 메서드이다. -> 단위 테스트 하기 적합하지 않다. -> Question과 관련된 정보를 외부에서 주입받을 수 있도록 한다. -> Map<Integer, String> questions

    private Map<String, Map<Boolean, AtomicInteger>> convertHistogramIdsToText(Map<Integer, String> questions,
                                                                               Map<Integer, Map<Boolean, AtomicInteger>> responses) {
        Map<String, Map<Boolean, AtomicInteger>> textResponses = new HashMap<>();
        responses.keySet().stream().forEach(id -> textResponses.put(questions.get(id), responses.get(id)));
        return textResponses;
    }

    private void incrementHistogram(Map<Integer, Map<Boolean, AtomicInteger>> responses, BooleanAnswer answer) {
        Map<Boolean, AtomicInteger> histogram = getHistogram(responses, answer.getQuestionId());
        histogram.get(Boolean.valueOf(answer.getValue())).getAndIncrement();
    }

    private Map<Boolean, AtomicInteger> getHistogram(Map<Integer, Map<Boolean, AtomicInteger>> responses, int id) {
        Map<Boolean, AtomicInteger> histogram = null;
        if (responses.containsKey(id)) {
            histogram = responses.get(id);
        } else {
            histogram = createNewHistogram();
            responses.put(id, histogram);
        }
        return histogram;
    }

    private Map<Boolean, AtomicInteger> createNewHistogram() {
        Map<Boolean, AtomicInteger> histogram;
        histogram = new HashMap<>();
        histogram.put(Boolean.FALSE, new AtomicInteger(0));
        histogram.put(Boolean.TRUE, new AtomicInteger(0));
        return histogram;
    }
}
