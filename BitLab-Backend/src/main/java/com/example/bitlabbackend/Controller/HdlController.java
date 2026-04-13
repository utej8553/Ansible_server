package com.example.bitlabbackend.Controller;

import com.example.bitlabbackend.Dto.HdlRequest;
import com.example.bitlabbackend.Service.HdlService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/hdl")
@RequiredArgsConstructor
public class HdlController {

    private final HdlService hdlService;

    @PostMapping("/compile")
    public Map<String, Object> compile(@RequestBody HdlRequest request) {
        return hdlService.compile(request);
    }
}
