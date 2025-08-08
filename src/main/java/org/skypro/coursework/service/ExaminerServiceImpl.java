package org.skypro.coursework.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.skypro.coursework.domain.Question;
import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final JavaQuestionService questionService;

    public ExaminerServiceImpl(JavaQuestionService questionService) {
        this.questionService = questionService;
        initializeQuestions(); // Инициализация базы вопросов при создании сервиса
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Amount must be positive!"
            );
        }

        Collection<Question> allQuestions = questionService.getAll();
        if (amount > allQuestions.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Requested amount exceeds available questions!"
            );
        }

        Set<Question> result = new HashSet<>();
        while (result.size() < amount) {
            result.add(questionService.getRandomQuestion());
        }
        return result;
    }

    private void initializeQuestions() {


        questionService.add("Что такое Java?", "Язык программирования");
        questionService.add("Что такое JVM?", "Виртуальная машина Java");
        questionService.add("Что такое ООП?", "Объектно-ориентированное программирование");
        questionService.add("Назовите основные принципы ООП", "Инкапсуляция, наследование, полиморфизм");
        questionService.add("Что такое коллекция в Java?", "Набор объектов, хранящихся как единое целое");
        questionService.add("Чем отличается ArrayList от LinkedList?", "ArrayList - массив, LinkedList - связанный список");
        questionService.add("Что такое Spring Framework?", "Фреймворк для создания Java-приложений");
        questionService.add("Что такое DI в Spring?", "Dependency Injection - внедрение зависимостей");
        questionService.add("Что такое REST?", "Архитектурный стиль для создания веб-сервисов");
        questionService.add("Что такое аннотация @Autowired?", "Для автоматического связывания компонентов Spring");
    }
}