package io.github.model;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Question {
    public String type;
    public String difficulty;
    public String category;
    public String question;
    public String correct_answer;
    public List<String> incorrect_answers;

    public void decode() {
        type = decodeText(type);
        difficulty = decodeText(difficulty);
        category = decodeText(category);
        question = decodeText(question);
        correct_answer = decodeText(correct_answer);

        List<String> decoded = new ArrayList<>();
        for (String answer : incorrect_answers) {
            decoded.add(decodeText(answer));
        }
        incorrect_answers = decoded;
    }

    private static String decodeText(String text) {
        return URLDecoder.decode(text, StandardCharsets.UTF_8);
    }

    public List<String> getAllAnswers() {
        List<String> all = new ArrayList<>(incorrect_answers);
        all.add(correct_answer);
        Collections.shuffle(all);
        return all;
    }

    public boolean isCorrect(String answer) {
        return correct_answer.equals(answer);
    }
}