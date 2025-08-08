package org.skypro.coursework.service;

import org.junit.jupiter.api.Test;
import org.skypro.coursework.controller.ExamController;
import org.skypro.coursework.controller.JavaQuestionController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.skypro.coursework.domain.Question;

import java.util.Set;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = {ExamController.class, JavaQuestionController.class})
class ControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExaminerService examinerService;

    @MockBean
    private JavaQuestionService javaQuestionService;

    @Test
    void getQuestions_ShouldReturnOk_WhenQuestionsExist() throws Exception {

        when(examinerService.getQuestions(anyInt()))
                .thenReturn(Set.of(
                        new Question("Q1", "A1"),
                        new Question("Q2", "A2")
                ));

        mockMvc.perform(get("/exam/get/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].question").value("Q1"));
    }
}
