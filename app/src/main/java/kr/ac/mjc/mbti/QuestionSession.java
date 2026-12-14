package kr.ac.mjc.mbti;

import java.util.ArrayList;
import java.util.Collections;

final class QuestionSession {
    private final ArrayList<Integer> order;
    private final ArrayList<String> answers = new ArrayList<>();
    private boolean transitioning;

    QuestionSession(int available, int limit) {
        ArrayList<Integer> indices = new ArrayList<>();
        for (int i = 0; i < available; i++) indices.add(i);
        Collections.shuffle(indices);
        order = new ArrayList<>(indices.subList(0, Math.min(available, limit)));
    }

    int size() { return order.size(); }
    int position() { return answers.size(); }
    int currentQuestion() { return order.get(position()); }
    boolean isComplete() { return position() == size(); }
    boolean isTransitioning() { return transitioning; }
    ArrayList<Integer> questionIndices() { return new ArrayList<>(order); }
    ArrayList<String> answers() { return new ArrayList<>(answers); }

    boolean answer(int option) {
        if (transitioning || isComplete()) return false;
        answers.add(currentQuestion() + ":" + option);
        transitioning = true;
        return true;
    }

    void finishTransition() {
        transitioning = false;
    }

    boolean previous() {
        if (transitioning || answers.isEmpty()) return false;
        answers.remove(position() - 1);
        return true;
    }
}
