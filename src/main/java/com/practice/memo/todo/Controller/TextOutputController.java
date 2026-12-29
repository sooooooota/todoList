package com.practice.memo.todo.Controller;

import com.practice.memo.todo.Service.TextOutputService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TextOutputController {
    
  @Autowired
    private TextOutputService textOutputService;
    
  @PostMapping("/text")
    public void showTextOutput(HttpServletResponse response) {
      textOutputService.displayText(response);
    }
}

