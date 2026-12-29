package com.practice.memo.quiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.memo.quiz.entity.QuizQuestion;

/**
 * quiz_question テーブルへアクセスするための Repository
 *
 * JpaRepository を継承するだけで、save / findAll / findById / deleteById などが使えます。
 */
public interface QuizRepository extends JpaRepository<QuizQuestion, Long> {

    // =========================================================
    // TODO (Repository-1): 必要になったらカスタム検索メソッドを追加しよう（任意）
    //   例:
    //   - ジャンルで絞り込む: List<QuizQuestion> findByCategory(String category);
    //   - 件数を取得する:     long count();  ※これは最初から使えます
    // =========================================================

}
