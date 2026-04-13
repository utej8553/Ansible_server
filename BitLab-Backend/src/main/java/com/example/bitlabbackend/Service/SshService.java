package com.example.bitlabbackend.Service;
import com.example.bitlabbackend.WebSocket.QnxWebSocketHandler;
import com.jcraft.jsch.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.*;

@Service
@RequiredArgsConstructor
public class SshService {

    private final QnxWebSocketHandler socketHandler;

    public void executeOnQnx(String buildId) {

        try {
            JSch jsch = new JSch();
            jsch.addIdentity("qnx.pem");

            Session session = jsch.getSession("root", "QNX_VM_IP", 22);
            session.setConfig("StrictHostKeyChecking", "no");
            session.connect();

            ChannelExec channel = (ChannelExec) session.openChannel("exec");
            channel.setCommand("/tmp/app");

            InputStream in = channel.getInputStream();
            channel.connect();

            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            String line;

            while ((line = reader.readLine()) != null) {
                socketHandler.send(buildId, line + "\n");
            }

            channel.disconnect();
            session.disconnect();

        } catch (Exception e) {
            socketHandler.send(buildId, "SSH Error: " + e.getMessage());
        }
    }
}