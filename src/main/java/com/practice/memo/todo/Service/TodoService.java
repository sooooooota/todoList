package com.practice.memo.todo.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.memo.todo.Entity.Todo;
import com.practice.memo.todo.Repository.TodoRepository;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;
    @Autowired
    private PokeApiService pokeApiService;
    
    public List<Todo> getAllTodos() {
        // タスクを取得するロジック
        return todoRepository.findAll();
    }
    
    public void addTodo(String title, String description) {
        // タスクを追加するロジック
        if (title == null || title.trim().isEmpty() || description == null || description.trim().isEmpty()) {
            return; // タイトルが空の場合はタスクを追加しない
        }
        Todo newTodo = new Todo();
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd HH:mm");
        newTodo.setTitle(title);
        newTodo.setDescription(description);
        newTodo.setCreatedAt(now.format(formatter));
        todoRepository.save(newTodo);
        String pokemon = pokeApiService.showPokemon(newTodo.getId());
        newTodo.setPokemonImageUrl(pokemon);
        todoRepository.save(newTodo);
    }
    public void deleteTodo(Long id) {
        // タスクを削除するロジック
        todoRepository.deleteById(id);
    }
}
