package com.example.industrialmonitoring.controller;

import com.example.industrialmonitoring.dto.DashboardViewData;
import com.example.industrialmonitoring.service.DashboardViewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardViewController {

    private final DashboardViewService dashboardViewService;

    public DashboardViewController(DashboardViewService dashboardViewService) {
        this.dashboardViewService = dashboardViewService;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        DashboardViewData data = dashboardViewService.getDashboardData();
        model.addAttribute("summary", data.getSummary());
        model.addAttribute("equipment", data.getEquipment());
        model.addAttribute("alerts", data.getAlerts());
        return "dashboard";
    }
}
