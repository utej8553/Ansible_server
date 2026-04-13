package com.example.backend.service;

import com.example.backend.dto.ExecutionRequest;
import com.example.backend.dto.ExecutionResponse;
import com.example.backend.util.ShellExecutor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.util.Base64;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ExecutionService {

    public ExecutionResponse execute(ExecutionRequest request) throws Exception {

        String workDir = "workspace/" + UUID.randomUUID();
        File dir = new File(workDir);
        dir.mkdirs();

        if (request.getLanguage().equalsIgnoreCase("verilog")) {

            writeFile(workDir + "/design.v", request.getDesignCode());
            writeFile(workDir + "/tb.v", request.getTestbenchCode());

            String logs = ShellExecutor.execute("scripts/run_verilog.sh", workDir);

            String vcd = encodeIfExists(workDir + "/dump.vcd");

            return ExecutionResponse.builder()
                    .status("success")
                    .logs(logs)
                    .vcdBase64(vcd)
                    .build();
        }

        if (request.getLanguage().equalsIgnoreCase("vhdl")) {

            writeFile(workDir + "/design.vhdl", request.getDesignCode());
            writeFile(workDir + "/tb.vhdl", request.getTestbenchCode());

            String logs = ShellExecutor.execute("scripts/run_vhdl.sh", workDir);

            String vcd = encodeIfExists(workDir + "/dump.vcd");

            return ExecutionResponse.builder()
                    .status("success")
                    .logs(logs)
                    .vcdBase64(vcd)
                    .build();
        }

        if (request.getLanguage().equalsIgnoreCase("qnx")) {

            writeFile(workDir + "/main.c", request.getDesignCode());

            String logs = ShellExecutor.execute("scripts/run_qnx.sh", workDir);

            return ExecutionResponse.builder()
                    .status("success")
                    .logs(logs)
                    .build();
        }

        throw new RuntimeException("Invalid language");
    }

    private void writeFile(String path, String content) throws Exception {
        FileWriter writer = new FileWriter(path);
        writer.write(content);
        writer.close();
    }

    private String encodeIfExists(String path) throws Exception {
        File file = new File(path);
        if (!file.exists()) return null;

        byte[] bytes = Files.readAllBytes(file.toPath());
        return Base64.getEncoder().encodeToString(bytes);
    }
}