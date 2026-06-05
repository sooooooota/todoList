package com.practice.memo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.memo.Entity.todo;

public interface TodoRepository extends JpaRepository<todo, Long> {

}
