package com.tasks.crud.controller;

import com.tasks.crud.entity.SubTask;
import com.tasks.crud.service.SubTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/tasks/{taskId}/subtasks")
public class SubTaskController {

    @Autowired
    private SubTaskService subTaskService;

    @PostMapping
    public ResponseEntity<?> create(@PathVariable Long taskId, @RequestBody SubTask subTask) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(subTaskService.create(taskId, subTask));
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable Long taskId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit
    ) {
        Pageable pageable = PageRequest.of(page, limit);
        Page<SubTask> subtasks = subTaskService.getAll(taskId, pageable);

        return ResponseEntity.ok(Map.of(
                "data", subtasks.getContent(),
                "meta", Map.of(
                        "total", subtasks.getTotalElements(),
                        "page", subtasks.getNumber(),
                        "totalPages", subtasks.getTotalPages()
                )
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return ResponseEntity.ok(subTaskService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody SubTask subTask) {
        return ResponseEntity.ok(subTaskService.update(id, subTask));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        subTaskService.delete(id);
        return ResponseEntity.ok().build();
    }
}