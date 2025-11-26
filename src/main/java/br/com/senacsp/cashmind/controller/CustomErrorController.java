package br.com.senacsp.cashmind.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CustomErrorController {

    @GetMapping("/error")
    public String handleError(@RequestParam(required = false) Integer status, Model model) {
        if (status != null) {
            model.addAttribute("status", status);
        } else {
            model.addAttribute("status", 500); // Default to generic error
        }
        return "error";
    }
}
