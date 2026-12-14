package io.github.logic;

import io.github.model.Question;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class QuizMode extends GameMode {
    private List<Question> questions;
    private int nextQuestionIndex = 0;
    private Question pendingQuestion;

    // Starter et quizspil: tjekker at der er spørgsmål, blander dem og lægger den første frugt ud
    public QuizMode(int width, int height, List<Question> questions) {
        super(width, height);
        if (questions == null || questions.isEmpty()) {
            throw new IllegalArgumentException("QuizMode kræver mindst ét spørgsmål");
        }
        setQuestions(questions);
    }


    // Som et normalt skridt, men slangen står stille, mens spilleren skal svare på et spørgsmål
    @Override
    public void tick() {
        if (isWaitingForAnswer()) return;
        super.tick();
    }

    @Override
    public void onItemEaten(Item item) { //Når slangen spiser en frugt, vælges det næste spørgsmål, som spilleren skal svare på
        pendingQuestion = questions.get(nextQuestionIndex);
        nextQuestionIndex = (nextQuestionIndex + 1) % questions.size();
    }

    // Fortæller om spillet venter på, at spilleren svarer
    public boolean isWaitingForAnswer() {
        return pendingQuestion != null;
    }

    // Giver det spørgsmål, spilleren skal svare på lige nu (null hvis der ikke er noget)
    public Question getPendingQuestion() {
        return pendingQuestion;
    }

    public void answer(String answer) { //Behandler spillerens svar
        if (pendingQuestion == null) return;

        if (pendingQuestion.isCorrect(answer)) {
            snake.grow();
        } else if (snake.getLength() <= 2) {   //Slangen kan ikke være kortere end 2
            gameOver = true;
        } else {
            snake.shrink();
        }
        questions.remove(pendingQuestion);

        pendingQuestion = null;
        if (!gameOver) spawnItems();
    }

    @Override
    public void setQuestions(List<Question> questions) {
        this.questions = new ArrayList<>(questions);
        Collections.shuffle(this.questions);
        spawnItems();
    }

    @Override
    public boolean isQuestionsEmpty() {
        return questions.isEmpty();
    }

    // Lægger en ny frugt på et tilfældigt ledigt felt. Er der ingen ledige felter, er spillet slut
    @Override
    public void spawnItems() {
        Cell cell = board.randomFreeCell(snake);
        if (cell == null) {
            gameOver = true;
            return;
        }
        board.addItem(new Fruit(cell));
    }

    @Override
    public GameModeType getType() {
        return GameModeType.QUIZ;
    }
}