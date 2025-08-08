package org.skypro.coursework.controller;

import org.springframework.web.bind.annotation.*;
import org.skypro.coursework.domain.Question;
import org.skypro.coursework.service.ExaminerService;
import java.util.Collection;

@RestController
@RequestMapping("/exam")
public class ExamController {
    private final ExaminerService examinerService;

    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
        System.out.println("ExamController initialized!"); // Добавлено для отладки
    }

    @GetMapping("/get/{amount}")
    public Collection<Question> getQuestions(@PathVariable int amount) {
        System.out.println("Received request for " + amount + " questions"); // Отладочный вывод
        return examinerService.getQuestions(amount);
    }
}
