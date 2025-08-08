package org.skypro.coursework.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.coursework.domain.Question;
import org.springframework.web.server.ResponseStatusException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @Test
    void getQuestions_ShouldThrow_WhenNotEnoughQuestions() {

        when(questionService.getAll())
                .thenReturn(Set.of(new Question("Q1", "A1")));


        assertThrows(ResponseStatusException.class,
                () -> examinerService.getQuestions(2),
                "Задаём по запросу больше вопросов, чем доступно");
    }

    @Test
    void getQuestions_ShouldReturnQuestions_WhenEnoughExist() {

        when(questionService.getAll())
                .thenReturn(Set.of(
                        new Question("Q1", "A1"),
                        new Question("Q2", "A2")
                ));
        when(questionService.getRandomQuestion())
                .thenReturn(new Question("Q1", "A1"))
                .thenReturn(new Question("Q2", "A2"));


        var result = examinerService.getQuestions(2);


        assertEquals(2, result.size());
        verify(questionService, times(2)).getRandomQuestion();
    }

    @Test
    void getQuestions_ShouldThrow_WhenZeroAmount() {
        assertThrows(ResponseStatusException.class,
                () -> examinerService.getQuestions(0),
                "Сумма равна нулю");
    }
}
