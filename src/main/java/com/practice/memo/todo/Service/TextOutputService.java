package com.practice.memo.todo.Service;

import com.practice.memo.todo.Entity.Todo;
import com.practice.memo.todo.Repository.TodoRepository;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class TextOutputService {
    
  @Autowired
  private TodoRepository todoRepository;

  public void displayText(HttpServletResponse response) {
    List <Todo> todoList = todoRepository.findAll(); 
    if (todoList.isEmpty()) {
      return;
    }
    try {
      response.setContentType("text/plain" + "; charset=UTF-8");
      response.setHeader("Content-Disposition", "attachment; filename=memo.txt");
      PrintWriter writer = response.getWriter();
      for (Todo todo : todoList) {
        writer.write("Date: " + todo.getCreatedAt() + "\nTitle: " + 
          todo.getTitle() + "\nDescription: " + todo.getDescription() + "\n\n");
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
