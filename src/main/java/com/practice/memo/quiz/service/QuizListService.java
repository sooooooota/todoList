package com.practice.memo.quiz.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.practice.memo.quiz.entity.QuizPlayState;
import com.practice.memo.quiz.entity.QuizQuestion;
import com.practice.memo.quiz.repository.QuizPlayStateRepository;
import com.practice.memo.quiz.repository.QuizRepository;

/**
 * 作成したクイズ問題一覧画面のビジネスロジックを担当する Service
 */
@Service
public class QuizListService {

    private final QuizRepository quizRepository;
    private final QuizPlayStateRepository quizPlayStateRepository;

    public QuizListService(
            QuizRepository quizRepository,
            QuizPlayStateRepository quizPlayStateRepository) {
        this.quizRepository = quizRepository;
        this.quizPlayStateRepository = quizPlayStateRepository;
    }

    /**
     * 登録されている全クイズ問題を取得する
     */
    public List<QuizQuestion> getAllQuestions() {
        return quizRepository.findAll();
    }

    /**
     * クイズ問題を削除する
     * ※ プレイ画面で参照中の問題だった場合は外部キー制約エラーを防ぐため先に参照を解除する
     */
    @Transactional
    public void deleteQuestion(Long id) {
        if (id == null) {
            return;
        }
        List<QuizPlayState> states = quizPlayStateRepository.findAll();
        for (QuizPlayState state : states) {
            if (state.getQuizQuestion() != null && id.equals(state.getQuizQuestion().getId())) {
                state.setQuizQuestion(null);
                quizPlayStateRepository.save(state);
            }
        }
        quizRepository.deleteById(id);
    }

}
