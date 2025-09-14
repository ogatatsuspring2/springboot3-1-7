package com.example.springboot3_1_7.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.springboot3_1_7.entity.Todo;
import com.example.springboot3_1_7.form.TodoData;
import com.example.springboot3_1_7.service.TodoService;
import com.example.springboot3_1_7.supprot.TodoUtils;

@Controller
public class TodoController {
  
  
  
  private final TodoService todoService;
  private final TodoUtils todoUtils;
  
  
  
  public TodoController( TodoService todoService, TodoUtils todoUtils ) {
    this.todoService = todoService;
    this.todoUtils = todoUtils;
  }
  
  
  
  @GetMapping( "/todo" )
  public String showTodoList( Model model ) {
    List<Todo> todoList = todoService.getAll();
    model.addAttribute( "todoList", todoList );
    return "todoList";
  }
  
  
  
  @GetMapping( "/todo/create" )
  public String createTodo( Model model ) {
    model.addAttribute( new TodoData() );
    return "todoForm";
  }
  
  
  
  @PostMapping( "/todo/create" )
  public String createTodo( 
    @ModelAttribute @Validated TodoData todoData,
    BindingResult result,
    Model model ) {
    
    if ( todoService.create( todoData, result ) ) {
      return "redirect:/todo";
    } else {
      return "todoForm";
    }
    
  }
  
  
  
  @PostMapping( "/todo/cancel" )
  public String cancel() {
    return "redirect:/todo";
  }
  
  

}
