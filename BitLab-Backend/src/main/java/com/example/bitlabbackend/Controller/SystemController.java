package com.example.bitlabbackend.Controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/system")
public class SystemController {

    @GetMapping("/status")
    public Map<String, String> status() {
        return Map.of(
                "ec2", "online",
                "qnxVm", "connected"
        );
    }
}