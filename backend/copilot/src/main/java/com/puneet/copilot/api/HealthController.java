package com.puneet.copilot.api;


import com.puneet.copilot.shared.dto.HealthResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public HealthResponse health(){
        return  new HealthResponse("UP","AI Engineering Co pilot");
    };

}