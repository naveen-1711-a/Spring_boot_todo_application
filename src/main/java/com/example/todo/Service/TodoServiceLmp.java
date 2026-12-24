package com.example.todo.Service;

import org.springframework.stereotype.Service;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import com.example.todo.repository.TodoRepository;

@Service
public class TodoServiceLmp implements TodoService {
    private final TodoRepository todoRepository;

    public TodoServiceLmp(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Override
    public TodoModel postTodo(TodoRequest request) {
        TodoModel todo = new TodoModel();
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setCompleted(request.isCompleted());
        return todoRepository.save(todo);
    }

    @Override
    public TodoModel getTodoById(Long id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
    }

    @Override
    public TodoModel updateTodo(Long id, TodoRequest request) {
        TodoModel todo = getTodoById(id);
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setCompleted(request.isCompleted());
        return todoRepository.save(todo);
    }

    @Override
    public void deleteTodo(Long id) {
        TodoModel todo = getTodoById(id);
        todoRepository.delete(todo);
    }
}
