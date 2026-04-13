package com.example.bitlabbackend.Controller;


import com.example.bitlabbackend.Dto.QnxBuildRequest;
import com.example.bitlabbackend.Service.QnxService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/qnx")
@RequiredArgsConstructor
public class QnxController {

    private final QnxService qnxService;

    @PostMapping("/build")
    public Map<String, String> build(@RequestBody QnxBuildRequest request) {
        String buildId = qnxService.startBuild(request);
        return Map.of("buildId", buildId);
    }
}
