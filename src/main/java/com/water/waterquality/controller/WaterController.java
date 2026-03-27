package com.water.waterquality.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.water.waterquality.model.WaterData;
import com.water.waterquality.repository.WaterRepository;
import com.water.waterquality.service.PredictionService;

@Controller
public class WaterController {

    @Autowired
    private WaterRepository repo;

    @Autowired
    private PredictionService service;

    @GetMapping("/")
    public String home(Model model, jakarta.servlet.http.HttpSession session) {

        Object user = session.getAttribute("user");

        if(user == null) {
            return "redirect:/login"; // 🔒 block access
        }

        model.addAttribute("data", repo.findAll());
        return "dashboard";
    }
    
    @GetMapping("/add")
    public String addPage(jakarta.servlet.http.HttpSession session) {

        if(session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        return "add";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute WaterData data) {

        String quality = service.predict(
                data.getPh(),
                data.getTurbidity(),
                data.getTds()
        );

        data.setQuality(quality);
        repo.save(data);

        return "redirect:/";
    }
}
