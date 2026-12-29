package com.practice.memo.quiz.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.memo.quiz.entity.QuizPlayState;

/**
 * quiz_play_state テーブルへアクセスするための Repository
 */
public interface QuizPlayStateRepository extends JpaRepository<QuizPlayState, Long> {

    /** 保存されている先頭1件の画面表示状態を取得する */
    Optional<QuizPlayState> findTopByOrderByIdAsc();

}
