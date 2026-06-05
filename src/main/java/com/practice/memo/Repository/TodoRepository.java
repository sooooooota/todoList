package com.practice.memo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.memo.Entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {

}
