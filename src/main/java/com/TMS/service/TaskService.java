package com.TMS.service;

import java.util.List;

import com.TMS.dto.TaskRequest;
import com.TMS.entity.Task;

public interface TaskService {

    Task createTask(TaskRequest request);

    List<Task> getAllTasks();

    Task updateTask(Long id, TaskRequest request);

    void deleteTask(Long id);
}