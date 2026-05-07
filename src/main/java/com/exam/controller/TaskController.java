package com.exam.controller;

import com.exam.model.TaskItem;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final List<TaskItem> taskList = new ArrayList<>();

    public TaskController() {
        taskList.add(new TaskItem("Hoàn thành báo cáo SRS", LocalDate.now().plusDays(3), "HIGH"));
        taskList.add(new TaskItem("Fix bug giao diện đăng nhập", LocalDate.now().plusDays(1), "MEDIUM"));
        taskList.add(new TaskItem("Lên kế hoạch team building", LocalDate.now().plusDays(7), "LOW"));
    }

    @GetMapping
    public String showTaskList(Model model) {
        model.addAttribute("tasks", taskList);
        return "task-list";
    }

    @GetMapping("/new")
    public String showTaskForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    @PostMapping
    public String saveTask(
            @Valid @ModelAttribute("taskItem") TaskItem taskItem,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "task-form";
        }

        taskList.add(taskItem);

        return "redirect:/tasks";
    }
}