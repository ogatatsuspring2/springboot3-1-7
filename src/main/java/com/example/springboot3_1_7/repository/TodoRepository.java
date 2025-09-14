package com.example.springboot3_1_7.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springboot3_1_7.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo,Integer> {
}
