package com.practice.memo.quiz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.practice.memo.quiz.entity.QuizQuestion;
import com.practice.memo.quiz.service.QuizListService;

/**
 * 作成したクイズ問題一覧画面の Controller
 */
@Controller
@RequestMapping("/quiz/list")
public class QuizListController {

    @Autowired
    private QuizListService quizListService;

    /**
     * 問題一覧画面を表示（URL: GET /quiz/list）
     */
    @GetMapping
    public String showQuestionListPage(Model model) {
        List<QuizQuestion> questions = quizListService.getAllQuestions();
        model.addAttribute("questions", questions);
        return "quiz/list";
    }

    /**
     * 問題を削除する（URL: POST /quiz/list/delete/{id}）
     */
    @PostMapping("/delete/{id}")
    public String deleteQuestion(@PathVariable Long id) {
        quizListService.deleteQuestion(id);
        return "redirect:/quiz/list";
    }

}
