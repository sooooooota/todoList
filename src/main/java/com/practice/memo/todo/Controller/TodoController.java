package com.practice.memo.todo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.practice.memo.todo.Entity.Todo;
import com.practice.memo.todo.Service.TodoService;

@Controller
public class TodoController {

    // タスクを保存するリスト
    @Autowired
    private TodoService todoService;

    
    @GetMapping("/")
    public String showList(Model model) {
        List<Todo> todoList = todoService.getAllTodos();
        // タスク一覧をModelに渡す
       model.addAttribute("todos", todoList);
       return "index";
    }

    @PostMapping("/add")
    public String addTodo(
            @RequestParam String title,
            @RequestParam String description) {
        // リストにタスクを追加
        todoService.addTodo(title, description);
        return "redirect:/";
    }
    
    @PostMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        // タスクをリストから削除
        todoService.deleteTodo(id);
        return "redirect:/";
    }
}
