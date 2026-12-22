package com.example.todo.service;

import com.example.todo.entity.Priority;
import com.example.todo.entity.Task;
import com.example.todo.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public List<Task> listTasks() {
        return taskRepository.findAllByOrderByCompletedAscCreatedAtDesc();
    }

    public Task createTask(Task task) {
        task.setId(null);
        task.setCompleted(false);
        if (task.getPriority() == null) {
            task.setPriority(Priority.MEDIUM);
        }
        return taskRepository.save(task);
    }

    @Transactional(readOnly = true)
    public Task findTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarefa não encontrada"));
    }

    public Task updateTask(Long id, Task updatedTask) {
        Task task = findTaskById(id);
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setPriority(updatedTask.getPriority() == null ? Priority.MEDIUM : updatedTask.getPriority());
        task.setDueDate(updatedTask.getDueDate());
        task.setCompleted(updatedTask.isCompleted());
        return taskRepository.save(task);
    }

    public Task setCompleted(Long id, boolean completed) {
        Task task = findTaskById(id);
        task.setCompleted(completed);
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.delete(findTaskById(id));
    }
}
