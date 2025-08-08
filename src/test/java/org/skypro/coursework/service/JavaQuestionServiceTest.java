package org.skypro.coursework.service;

import org.junit.jupiter.api.Test;
import org.skypro.coursework.domain.Question;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class JavaQuestionServiceTest {
    private final JavaQuestionService service = new JavaQuestionService();

    @Test
    void add_ShouldAddQuestion_WhenNewQuestion() {

        String question = "Q1";
        String answer = "A1";

        Question result = service.add(question, answer);

        assertEquals(question, result.getQuestion());
        assertEquals(answer, result.getAnswer());
        assertTrue(service.getAll().contains(result));
    }

    @Test
    void getRandomQuestion_ShouldReturnQuestion_WhenQuestionsExist() {

        service.add("Q1", "A1");
        service.add("Q2", "A2");

        Question result = service.getRandomQuestion();

        assertNotNull(result);
        assertTrue(service.getAll().contains(result));
    }

    @Test
    void remove_ShouldRemoveQuestion_WhenExists() {

        Question added = service.add("Q1", "A1");

        Question removed = service.remove(added);

        assertEquals(added, removed);
        assertFalse(service.getAll().contains(added));
    }
}
