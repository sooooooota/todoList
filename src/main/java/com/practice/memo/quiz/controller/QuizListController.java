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
 *
 * 画面遷移（メニュータブから開く GET /quiz/list）は動作する状態にしてあります。
 * 一覧の Model 受け渡し・削除処理の箇所を TODO に沿って実装してください。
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
        // =========================================================
        // TODO (QuizListController-1): 取得した問題一覧を Model に渡そう
        //   ヒント: model.addAttribute("questions", questions);
        // =========================================================
        List<QuizQuestion> questions = quizListService.getAllQuestions();

        return "quiz/list";
    }

    /**
     * 問題を削除する（URL: POST /quiz/list/delete/{id}）
     */
    @PostMapping("/delete/{id}")
    public String deleteQuestion(@PathVariable Long id) {
        // =========================================================
        // TODO (QuizListController-2): 指定IDの問題を削除しよう
        //   ヒント: quizListService.deleteQuestion(id);
        // =========================================================
        return "redirect:/quiz/list";
    }

}
