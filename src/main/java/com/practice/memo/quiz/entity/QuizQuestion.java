package com.practice.memo.quiz.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

import lombok.Data;

/**
 * 早押しクイズの「1問分」のデータ構造（Entity）
 *
 * 既存のメモ機能（com.practice.memo.todo.Entity.Todo）とは完全に独立したテーブルになります。
 * ※ 起動エラーを防ぐため @Entity と主キー id だけあらかじめ用意しています。
 */
@Entity
@Table(name = "quiz_question")
@Data
public class QuizQuestion {

    /** 主キー（自動採番） */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    // =========================================================
    // TODO (Entity-1): 問題文を保存するフィールドを追加しよう
    //   ヒント: @Column(nullable = false, length = 500) など
    //   例: private String questionText;
    // =========================================================
    /** 問題文 */
    @Column(nullable = false, length = 500)
    private String question;

    // =========================================================
    // TODO (Entity-2): 正解の文字列を保存するフィールドを追加しよう
    //   ヒント: @Column(nullable = false)
    //   例: private String answer;
    // =========================================================
    /** 答え */
    @Column(nullable = false, length = 200)
    private String answer;
    // =========================================================
    // TODO (Entity-3): 必要なら追加項目を自分で設計してみよう（任意）
    //   例:
    //   - ジャンル / カテゴリ (category)
    //   - 解説 (explanation)
    //   - 登録日時 (createdAt)
    // =========================================================
    /** 解説 */
    @Column(length = 500)
    private String explanation;
    
    /** ジャンル（複数選択） */
    @ElementCollection
    @CollectionTable(name = "quiz_question_category", joinColumns = @JoinColumn(name = "quiz_question_id"))
    @Column(name = "category", nullable = false, length = 50)
    private List<String> category = new ArrayList<>();
    
    /** 別解 */
    @Column(length = 200)
    private String otherAnswer;
}
