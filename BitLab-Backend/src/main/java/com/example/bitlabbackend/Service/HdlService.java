package com.example.bitlabbackend.Service;
import com.example.bitlabbackend.Dto.HdlRequest;
import org.springframework.stereotype.Service;

import java.nio.file.*;
import java.util.Map;

@Service
public class HdlService {

    public Map<String, Object> compile(HdlRequest request) {

        try {
            String baseDir = request.getLanguage().equalsIgnoreCase("verilog")
                    ? "verilog/temp/"
                    : "vhdl/temp/";

            Files.createDirectories(Paths.get(baseDir));

            Path filePath = Paths.get(baseDir + request.getFilename());
            Files.write(filePath, request.getCode().getBytes());

            // simulate compile
            Thread.sleep(1000);

            return Map.of(
                    "status", "success",
                    "vcdJson", "{ \"signal\": [] }"
            );

        } catch (Exception e) {
            return Map.of(
                    "status", "failed",
                    "message", e.getMessage()
            );
        }
    }
}