package com.practice.memo.todo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.memo.todo.Entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {

}
