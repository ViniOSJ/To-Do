package com.example.todo.controller;

import com.example.todo.entity.Task;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin
public class TaskController {


    @GetMapping

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    }

    @PutMapping("/{id}")
    }

    @PatchMapping("/{id}/completed")
    public Task setCompleted(@PathVariable Long id, @RequestBody CompletionRequest request) {
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    }

    public record CompletionRequest(boolean completed) {}
}
