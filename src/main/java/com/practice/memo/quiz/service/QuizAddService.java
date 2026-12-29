package com.practice.memo.quiz.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.memo.quiz.entity.QuizQuestion;
import com.practice.memo.quiz.repository.QuizRepository;

/**
 * 問題入力画面のビジネスロジックを担当する Service
 *
 * ※ 一覧取得・削除は QuizListService に分離しています。
 */
@Service
public class QuizAddService {
    @Autowired
    private QuizRepository quizRepository;


    /**
     * 新しいクイズ問題を登録する
     */
    public void registerQuestion(
            String question,
            String answer,
            String explanation,
            List<String> category,
            String otherAnswer) {
        // =========================================================
        // TODO (QuizAddService-1): 入力チェック & DB保存ロジックを書こう
        //   1. question / answer が null または空文字なら保存せず return
        //   2. new QuizQuestion() を作成して setter で値をセット
        //   3. explanation / category / otherAnswer もセットする（category は null チェックすると安全）
        //   4. quizRepository.save(...) で保存
        // =========================================================
        if (question == null || question.trim().isEmpty() || answer == null || answer.trim().isEmpty()) {
            return;
        }
        // QuizQuestion オブジェクトを作成して値をセット
        QuizQuestion quizQuestion = new QuizQuestion();
        quizQuestion.setQuestion(question);
        quizQuestion.setAnswer(answer);
        quizQuestion.setExplanation(explanation);
        quizQuestion.setCategory(category);
        quizQuestion.setOtherAnswer(otherAnswer);
        quizRepository.save(quizQuestion);
    }

}
