package com.example.billing.controller;



import com.example.billing.resposeDto.DashboardResponse;
import com.example.billing.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping("/v1")
    public DashboardResponse dashboard(){
        return service.getDashboard();
    }
}