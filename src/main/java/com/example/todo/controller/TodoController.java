package com.example.todo.controller;

import com.example.todo.entity.Todo;
import com.example.todo.service.TodoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

    @Autowired
    private TodoServiceImpl service;

    @GetMapping
    public List<Todo> getALlTodos() {
        return service.getAllTodos();
    }

    @GetMapping("/{id}")
    public Todo getTodo(@PathVariable Long id) {
        return service.getTodoById(id);
    }

    @PostMapping
    public Todo addTodo(@RequestBody Todo todo) {
        return service.saveTodo(todo);
    }

    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable Long id) {
        service.deleteTodoById(id);
    }

    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable Long id, @RequestBody Todo todo) {
        Todo existing = service.getTodoById(id);
        if (existing != null) {
            existing.setTitle(todo.getTitle());
            existing.setCompleted(todo.isCompleted());
            return service.saveTodo(existing);
        } else {
            return null;
        }
    }
}
