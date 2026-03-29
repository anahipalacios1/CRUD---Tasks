package com.tasks.crud.service;

import com.tasks.crud.entity.SubTask;
import com.tasks.crud.entity.Task;
import com.tasks.crud.repository.SubTaskRepository;
import com.tasks.crud.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SubTaskService {

    @Autowired
    private SubTaskRepository subTaskRepository;

    @Autowired
    private TaskRepository taskRepository;

    public SubTask create(Long taskId, SubTask subTask) {

        if (subTask.getTitle() == null || subTask.getTitle().isEmpty()) {
            throw new RuntimeException("Title is required");
        }

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        subTask.setTask(task);
        return subTaskRepository.save(subTask);
    }

    public Page<SubTask> getAll(Long taskId, Pageable pageable) {
        return subTaskRepository.findByTaskId(taskId, pageable);
    }

    public SubTask getById(Long id) {
        return subTaskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SubTask not found"));
    }

    public SubTask update(Long id, SubTask updated) {
        SubTask subTask = getById(id);
        subTask.setTitle(updated.getTitle());
        subTask.setDescription(updated.getDescription());
        return subTaskRepository.save(subTask);
    }

    public void delete(Long id) {
        subTaskRepository.deleteById(id);
    }
}