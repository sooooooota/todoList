package com.practice.memo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.practice.memo.Entity.todo;
import com.practice.memo.Repository.TodoRepository;

@Controller
public class TodoController {

    // タスクを保存するリスト
    @Autowired
    private TodoRepository todoRepository;

    
    @GetMapping("/")
    
    public String showList(Model model) {
        List<todo> todoList = todoRepository.findAll();
        // タスク一覧をModelに渡す
       model.addAttribute("todos", todoList);
       return "index";
    }

    @PostMapping("/add")
    public String addTodo(
            @RequestParam String title,
            @RequestParam String description) {
        // リストにタスクを追加
        todo newTodo = new todo();
        newTodo.setTitle(title);
        newTodo.setDescription(description);
        todoRepository.save(newTodo);
        return "redirect:/";
    }
    
    @PostMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        // タスクをリストから削除
        todoRepository.deleteById(id);
        return "redirect:/";
    }
}
