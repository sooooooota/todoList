package com.practice.memo.quiz.service;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.practice.memo.quiz.entity.QuizQuestion;
import com.practice.memo.quiz.repository.QuizRepository;

/**
 * 作成したクイズ問題一覧画面のビジネスロジックを担当する Service
 */
@Service
public class QuizListService {

    private final QuizRepository quizRepository;

    public QuizListService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    /**
     * 登録されている全クイズ問題を取得する
     */
    public List<QuizQuestion> getAllQuestions() {
        List<QuizQuestion> questions = quizRepository.findAll();
        if (!questions.isEmpty()) {
            return questions;
        }
        return Collections.emptyList();
    }

    /**
     * クイズ問題を削除する
     */
    public void deleteQuestion(Long id) {
        // =========================================================
        // TODO (QuizListService-1): quizRepository.deleteById(id) で削除しよう
        // =========================================================
    }

}
