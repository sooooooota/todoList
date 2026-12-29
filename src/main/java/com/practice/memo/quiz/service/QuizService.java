package com.practice.memo.quiz.service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.memo.quiz.entity.QuizPlayState;
import com.practice.memo.quiz.entity.QuizQuestion;
import com.practice.memo.quiz.repository.QuizPlayStateRepository;
import com.practice.memo.quiz.repository.QuizRepository;

/**
 * 早押しクイズ画面のビジネスロジックを担当する Service
 *
 * ※ 現在は骨格のみ。各メソッドの中身は学習用に空けてあります。
 * ※ 問題の一覧取得・登録・削除は QuizAddService に分離しています。
 */
@Service
public class QuizService {
    
    @Autowired
    public QuizRepository quizRepository;

    @Autowired
    private QuizPlayStateRepository quizPlayStateRepository;

    /**
     * クイズ問題を1問ランダムで取得する
     */
    public QuizQuestion getRandomQuestion() throws IllegalStateException {
        // =========================================================
        // TODO (QuizService-1): 全件取得し、0件なら Optional.empty()、
        //   1件以上ならランダムなインデックスの1問を返そう
        //   ヒント: quizRepository.findAll() と java.util.Random / ThreadLocalRandom
        // =========================================================
        
        // すべての問題を取得
        List<QuizQuestion> quizzes = quizRepository.findAll();
        
        if (quizzes.isEmpty()) {
            throw new IllegalStateException("問題が存在しません。");
        }
        // ランダムなインデックスを生成
        int randomNum = new Random().nextInt(quizzes.size());
        QuizQuestion quiz = quizzes.get(randomNum);
        return quiz;
    }
    
    /**
     * 問題文を取得する
     */
    public String getQuestionText(QuizQuestion quiz) {
        return quiz.getQuestion();
    }
    
    /**
     * 答えを取得する
     */
    public String getAnswerText(QuizQuestion quiz) {
        return quiz.getAnswer();
    }
    

    /**
     * 回答の正誤判定を行う
     *
     * @param questionId  対象の問題ID
     * @param userAnswer  ユーザーが入力した回答
     * @return 正解なら true、不正解なら false
     */
    public boolean judgeAnswer(Long questionId, String userAnswer) {
        // =========================================================
        // TODO (QuizService-2): 正誤判定ロジックを書こう
        //   1. quizRepository.findById(questionId) で問題を取得
        //   2. 問題が存在しなければ false を返す
        //   3. 前後の空白除去（trim）や大文字小文字の違い（equalsIgnoreCase）を考慮して比較
        //   （応用）ひらがな/カタカナの揺れ吸収などに挑戦してもOK！
        // =========================================================
        Optional<QuizQuestion> quizOptional = quizRepository.findById(questionId);
        if (quizOptional.isPresent()) {
            QuizQuestion quiz = quizOptional.get();
            String correctAnswer = getAnswerText(quiz);
            if (correctAnswer != null && userAnswer != null) {
                return correctAnswer.trim().equalsIgnoreCase(userAnswer.trim());
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    /**
     * 現在の画面表示状態を取得する（未作成なら初期状態で新規作成して保存）
     */
    public QuizPlayState getOrCreatePlayState() {
        return quizPlayStateRepository.findTopByOrderByIdAsc()
                .orElseGet(() -> quizPlayStateRepository.save(new QuizPlayState()));
    }

    /**
     * 画面表示状態を保存する
     */
    public QuizPlayState savePlayState(QuizPlayState playState) {
        return quizPlayStateRepository.save(playState);
    }

    /**
     * 次の問題を取得する（2問以上ある場合は現在の問題を除外）
     */
    public QuizQuestion getNextQuestion(Long currentQuestionId) throws IllegalStateException {
        List<QuizQuestion> quizzes = quizRepository.findAll();
        if (quizzes.isEmpty()) {
            throw new IllegalStateException("問題が存在しません。");
        }
        if (currentQuestionId != null && quizzes.size() > 1) {
            List<QuizQuestion> candidates = quizzes.stream()
                    .filter(q -> !currentQuestionId.equals(q.getId()))
                    .toList();
            if (!candidates.isEmpty()) {
                return candidates.get(new Random().nextInt(candidates.size()));
            }
        }
        return quizzes.get(new Random().nextInt(quizzes.size()));
    }

    /**
     * 指定IDの問題を取得する
     */
    public Optional<QuizQuestion> findQuestionById(Long questionId) {
        if (questionId == null) {
            return Optional.empty();
        }
        return quizRepository.findById(questionId);
    }

    /**
     * 正誤数と表示中の問題をリセットする
     */
    public void resetPlayState() {
        QuizPlayState playState = getOrCreatePlayState();
        playState.setCorrectCount(0);
        playState.setWrongCount(0);
        playState.setQuizQuestion(null);
        quizPlayStateRepository.save(playState);
    }

}
