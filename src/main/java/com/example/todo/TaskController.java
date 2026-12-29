package com.example.todo;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskRepository repo;
    public TaskController(TaskRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Task> all(@RequestParam(required = false) String status) {
        if (status != null) return repo.findByStatus(status);
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Task one(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    @PostMapping
    public ResponseEntity<Task> create(@Valid @RequestBody Task task) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(task));
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @Valid @RequestBody Task task) {
        Task existing = repo.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        existing.setTitle(task.getTitle());
        existing.setStatus(task.getStatus());
        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Task existing = repo.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        repo.delete(existing);
        return ResponseEntity.noContent().build();
    }
}
