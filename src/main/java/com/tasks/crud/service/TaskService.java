package com.tasks.crud.service;

import com.tasks.crud.entity.Task;
import com.tasks.crud.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    //CREAR TAREA
    public Task create(Task task) {
        if (task.getTitle() == null || task.getTitle().isEmpty()) {
            throw new RuntimeException("Title is required");
        }
        return taskRepository.save(task);
    }

    //LISTAR TODAS
    public Page<Task> getAll(int page, int limit, String sortBy, String order, String category) {

        Sort sort = order.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, limit, sort);

        if (category != null && !category.isEmpty()) {
            return taskRepository.findByCategory(category, pageable);
        }

        return taskRepository.findAll(pageable);
    }

    //Obtener una tarea por ID.
    public Task getById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    //Actualizar una tarea
    public Task update(Long id, Task updated) {
        Task task = getById(id);
        task.setTitle(updated.getTitle());
        task.setDescription(updated.getDescription());
        task.setCategory(updated.getCategory());
        return taskRepository.save(task);
    }

    //Eliminar una tarea.
    public void delete(Long id) {
        taskRepository.deleteById(id);
    }
}