package com.example.backend.util;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class ShellExecutor {

    public static String execute(String scriptPath, String workDir) throws IOException, InterruptedException {

        ProcessBuilder builder = new ProcessBuilder(scriptPath, workDir);
        builder.redirectErrorStream(true);

        Process process = builder.start();

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8)
        );

        StringBuilder output = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            output.append(line).append("\n");
        }

        process.waitFor();

        return output.toString();
    }
}