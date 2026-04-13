package com.example.bitlabbackend.Service;
import com.example.bitlabbackend.Dto.QnxBuildRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.nio.file.*;
import java.util.UUID;
import com.example.bitlabbackend.WebSocket.QnxWebSocketHandler;
@Service
@RequiredArgsConstructor
public class QnxService {

    private final SshService sshService;
    private final QnxWebSocketHandler socketHandler;

    public String startBuild(QnxBuildRequest request) {

        String buildId = UUID.randomUUID().toString();
        executeAsync(request, buildId);
        return buildId;
    }

    @Async
    public void executeAsync(QnxBuildRequest request, String buildId) {

        try {
            socketHandler.send(buildId, "Compiling...\n");

            Files.createDirectories(Paths.get("qnx/temp/"));
            Path filePath = Paths.get("qnx/temp/" + request.getFilename());
            Files.write(filePath, request.getCode().getBytes());

            Thread.sleep(2000);

            socketHandler.send(buildId, "Build Success\n");
            socketHandler.send(buildId, "Running on QNX...\n");

            sshService.executeOnQnx(buildId);

        } catch (Exception e) {
            socketHandler.send(buildId, "Build Failed: " + e.getMessage());
        }
    }
}