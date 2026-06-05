package com.practice.memo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.memo.Entity.Todo;
import com.practice.memo.Repository.TodoRepository;

@Service
public class TodoService {
        // ここにビジネスロジックを実装することができます。
        // 例えば、タスクの追加、削除、更新などの処理を行うメソッドを定義できます。
    @Autowired
    private TodoRepository todoRepository;
    
    public List<Todo> getAllTodos() {
        // タスクを取得するロジックをここに実装
        return todoRepository.findAll();
    }
    
    public void addTodo(String title, String description) {
        // タスクを追加するロジックをここに実装
        if (title == null || title.trim().isEmpty() || description == null || description.trim().isEmpty()) {
            return; // タイトルが空の場合はタスクを追加しない
        }
        Todo newTodo = new Todo();
        newTodo.setTitle(title);
        newTodo.setDescription(description);
        todoRepository.save(newTodo);
    }
    public void deleteTodo(Long id) {
        // タスクを削除するロジックをここに実装
        todoRepository.deleteById(id);
    }
}
