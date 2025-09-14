package com.example.springboot3_1_7.service;

import java.util.List;

import org.springframework.validation.BindingResult;

import com.example.springboot3_1_7.entity.Todo;
import com.example.springboot3_1_7.form.TodoData;

public interface TodoService {
  
  List<Todo> getAll();
  boolean create( TodoData todoData, BindingResult result );

}
