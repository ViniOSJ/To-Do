package com.example.todo.controller;

import com.example.todo.entity.Priority;
import com.example.todo.entity.Task;
import com.example.todo.repository.TaskRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin
public class TaskController {
    private final TaskRepository tasks;

    public TaskController(TaskRepository tasks) { this.tasks = tasks; }

    @GetMapping
    public List<Task> list() { return tasks.findAllByOrderByCompletedAscCreatedAtDesc(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task create(@Valid @RequestBody Task task) {
        task.setId(null);
        task.setCompleted(false);
        return tasks.save(task);
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @Valid @RequestBody Task input) {
        Task task = find(id);
        task.setTitle(input.getTitle());
        task.setDescription(input.getDescription());
        task.setPriority(input.getPriority() == null ? Priority.MEDIUM : input.getPriority());
        task.setDueDate(input.getDueDate());
        task.setCompleted(input.isCompleted());
        return tasks.save(task);
    }

    @PatchMapping("/{id}/completed")
    public Task setCompleted(@PathVariable Long id, @RequestBody CompletionRequest request) {
        Task task = find(id);
        task.setCompleted(request.completed());
        return tasks.save(task);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { tasks.delete(find(id)); }

    private Task find(Long id) {
        return tasks.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarefa não encontrada"));
    }

    public record CompletionRequest(boolean completed) {}
}
