package com.practice.memo.quiz.controller;

import java.util.List;

import java.io.IOException;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.practice.memo.quiz.service.QuizAddService;

/**
 * 問題入力画面の Controller
 *
 * 画面遷移（メニュータブから開く GET /quiz/questions）は動作する状態にしてあります。
 * ※ 作成した問題の一覧表示・削除は QuizListController に分離しています。
 */
@Controller
@RequestMapping("/quiz/questions")
public class QuizAddController {

    @Autowired
    private QuizAddService quizAddService;

    /**
     * 問題入力画面を表示（URL: GET /quiz/questions）
     */
    @GetMapping
    public String showQuestionsPage() {
        return "quiz/questions";
    }

    /**
     * 新しい問題を登録する（URL: POST /quiz/questions/add）
     */
    @PostMapping("/add")
    public String addQuestion(
            @RequestParam(required = false) String questionText,
            @RequestParam(required = false) String answer,
            @RequestParam(required = false) String explanation,
            @RequestParam(required = false) List<String> category,
            @RequestParam(required = false) String otherAnswer) {
        // =========================================================
        // TODO (QuizAddController-1): フォームの値を受け取って保存しよう
        //   1. quizAddService.registerQuestion(questionText, answer, explanation, category, otherAnswer) を呼ぶ
        //   2. 保存後に再読み込みで二重送信されないよう redirect する（PRGパターン）
        //   3. required = false は未実装時・任意項目の未入力エラー回避用。必須項目は外してもOK！
        // =========================================================
        quizAddService.registerQuestion(questionText, answer, explanation, category, otherAnswer);
        return "redirect:/quiz/questions";
    }
    
    /**
     * Excel ファイルから問題を一括登録する（URL: POST /quiz/questions/import）
     */
    @PostMapping("/import")
    public String importExcel(
            @RequestParam("excelFile") MultipartFile excelFile,
            RedirectAttributes redirectAttributes) {
        try {
            int count = quizAddService.importFromExcel(excelFile);
            redirectAttributes.addFlashAttribute("successMessage", count + "件の問題を登録しました。");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Excel ファイルの読み込みに失敗しました。");
        }
        return "redirect:/quiz/questions";
    }

}
