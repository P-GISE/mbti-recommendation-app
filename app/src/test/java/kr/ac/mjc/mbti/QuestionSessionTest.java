package kr.ac.mjc.mbti;

import static org.junit.Assert.*;

import java.util.HashSet;
import org.junit.Test;

public class QuestionSessionTest {
    @Test
    public void twoTapsAndBackDuringAnimationRecordOnlyTheFirstAnswer() {
        QuestionSession session = new QuestionSession(30, 10);
        int first = session.currentQuestion();
        assertTrue(session.answer(0));
        assertFalse(session.answer(1));
        assertFalse(session.previous());
        assertTrue(session.isTransitioning());
        session.finishTransition();
        assertEquals(1, session.position());
        assertEquals(first + ":0", session.answers().get(0));
        assertNotEquals(first, session.currentQuestion());

        assertTrue(session.previous());
        assertFalse(session.previous());
        assertEquals(first, session.currentQuestion());
        assertTrue(session.answer(1));
        assertEquals(first + ":1", session.answers().get(0));
    }

    @Test
    public void lastQuestionCannotSubmitTwice() {
        QuestionSession session = new QuestionSession(30, 10);
        assertEquals(10, new HashSet<>(session.questionIndices()).size());
        for (int i = 0; i < 10; i++) {
            assertFalse(session.isComplete());
            assertTrue(session.answer(i % 2));
            assertFalse(session.answer(i % 2));
            session.finishTransition();
            assertEquals(session.questionIndices().get(i) + ":" + (i % 2), session.answers().get(i));
        }
        assertTrue(session.isComplete());
        assertFalse(session.answer(0));
        assertEquals(10, session.answers().size());
    }

    @Test
    public void usesOnlyQuestionsAvailableInTheCategory() {
        for (int count : new int[]{5, 10}) {
            QuestionSession session = new QuestionSession(count, 10);
            assertEquals(count, session.size());
            assertEquals(count, new HashSet<>(session.questionIndices()).size());
            for (int index : session.questionIndices()) assertTrue(index >= 0 && index < count);
        }
    }
}
