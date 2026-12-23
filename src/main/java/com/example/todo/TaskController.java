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
    public ResponseEntity<Task> create(@Valid @RequestBody Task t) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(t));
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @Valid @RequestBody Task nt) {
        Task t = repo.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        t.setTitle(nt.getTitle());
        t.setDescription(nt.getDescription());
        t.setStatus(nt.getStatus());
        t.setDueDate(nt.getDueDate());
        return repo.save(t);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) throw new TaskNotFoundException(id);
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}