package com.practice.memo.quiz.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.Data;

/**
 * 早押しクイズ画面の表示状態を保存する Entity
 *
 * 他タブへ遷移しても、リセットボタンを押すまで正誤数と表示中の問題を保持します。
 */
@Entity
@Table(name = "quiz_play_state")
@Data
public class QuizPlayState {

    /** 主キー（自動採番） */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    /** 現在画面に表示している問題（QuizQuestion と対応） */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "quiz_question_id")
    private QuizQuestion quizQuestion;

    /** 正解数 */
    @Column(nullable = false)
    private int correctCount = 0;

    /** 誤答数 */
    @Column(nullable = false)
    private int wrongCount = 0;

}
