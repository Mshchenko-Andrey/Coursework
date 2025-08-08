package org.skypro.coursework.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.skypro.coursework.domain.Question;
import org.skypro.coursework.service.JavaQuestionService;
import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {
    private final JavaQuestionService service;

    public JavaQuestionController(JavaQuestionService service) {
        this.service = service;
    }

    @GetMapping("/add")
    public ResponseEntity<Question> add(
            @RequestParam String question,
            @RequestParam String answer) {
        return ResponseEntity.ok(service.add(question, answer));
    }

    @GetMapping
    public ResponseEntity<Collection<Question>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/remove")
    public ResponseEntity<Question> remove(
            @RequestParam String question,
            @RequestParam String answer) {
        Question removed = service.remove(new Question(question, answer));
        return removed != null ? ResponseEntity.ok(removed) : ResponseEntity.notFound().build();
    }
}
