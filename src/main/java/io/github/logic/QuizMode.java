package io.github.logic;

import io.github.model.Question;

import java.util.ArrayList;
import java.util.Collections;

public class QuizMode extends GameMode {
    private final ArrayList<Question> questions;
    private int nextQuestionIndex = 0;
    private Question pendingQuestion;

    public QuizMode(int width, int height, ArrayList<Question> questions) {
        super(width, height);
        if (questions == null || questions.isEmpty()) {
            throw new IllegalArgumentException("QuizMode kræver mindst ét spørgsmål");
        }
        this.questions = new ArrayList<>(questions);
        Collections.shuffle(this.questions);
        spawnItems();
    }

    @Override
    public void tick() {
        if (isWaitingForAnswer()) return;
        super.tick();
    }

    @Override
    public void onItemEaten(Item item) { //
        pendingQuestion = questions.get(nextQuestionIndex);
        nextQuestionIndex = (nextQuestionIndex + 1) % questions.size();
    }

    public boolean isWaitingForAnswer() { return pendingQuestion != null; }

    public Question getPendingQuestion() { return pendingQuestion; }

    public void answer(String answer) { //Behandler spillerens svar
        if (pendingQuestion == null) return;

        if (pendingQuestion.isCorrect(answer)) {
            snake.grow();
        } else if (snake.getLength() <= 1) {   //Langen kan ikke være kortere end 1
            gameOver = true;
        } else {
            snake.shrink();
        }
        pendingQuestion = null;
        if (!gameOver) spawnItems();
    }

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
    public GameModeType getType() { return GameModeType.QUIZ; }
}