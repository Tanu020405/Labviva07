package com.tanishq.CRUD.service;

import com.tanishq.CRUD.model.Todo;
import com.tanishq.CRUD.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;

    public Todo createTodo(Todo todo) {
        if (todo.getStatus() == null) {
            todo.setStatus(false);
        }
        return todoRepository.save(todo);
    }

    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    public Optional<Todo> getTodoById(Integer id) {
        return todoRepository.findById(id);
    }

    public Todo updateTodo(Integer id, Todo updatedTodo) {
        return todoRepository.findById(id).map(todo -> {
            todo.setName(updatedTodo.getName());
            todo.setTitle(updatedTodo.getTitle());
            if (updatedTodo.getStatus() != null) {
                todo.setStatus(updatedTodo.getStatus());
            }
            return todoRepository.save(todo);
        }).orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
    }

    public void deleteTodo(Integer id) {
        todoRepository.deleteById(id);
    }
}
