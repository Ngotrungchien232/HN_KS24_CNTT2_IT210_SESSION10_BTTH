package org.example.session10_btth.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final StudentController studentController;

    public AdminController(StudentController studentController) {
        this.studentController = studentController;
    }

    @GetMapping("/admin/requests")
    public String viewRequests(Model model) {
        model.addAttribute("requests", studentController.getRequestStore());
        model.addAttribute("resourceStore", studentController.getResourceStore());
        return "admin/requests";
    }
}