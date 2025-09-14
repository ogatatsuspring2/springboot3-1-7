package com.example.springboot3_1_7.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.example.springboot3_1_7.entity.Todo;
import com.example.springboot3_1_7.form.TodoData;
import com.example.springboot3_1_7.repository.TodoRepository;
import com.example.springboot3_1_7.service.TodoService;
import com.example.springboot3_1_7.supprot.TodoUtils;

@Service
public class TodoServiceImpl implements TodoService {
  
  
  
  private final TodoRepository todoRepository;
  private final TodoUtils todoUtils;
  
  
  
  public TodoServiceImpl( TodoRepository todoRepository, TodoUtils todoUtils ) {
    this.todoRepository = todoRepository;
    this.todoUtils = todoUtils;
  }
  
  
  
  @Override
  public List<Todo> getAll() {
    return (List<Todo>)todoRepository.findAll();
  }
  
  
  
  @Override
  public boolean create( TodoData todoData, BindingResult result ) {
    boolean isValid = todoUtils.isValid( todoData, result );
    if ( !result.hasErrors() && isValid ) {
      Todo todo = todoUtils.Form2Entity( todoData );
      todoRepository.saveAndFlush( todo );
      return true;
    } else {
      return false;
    }
    
  }
 
  

}
