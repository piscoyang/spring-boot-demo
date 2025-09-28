package com.example.demo;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.Socket;

/**
 * This component checks if the React frontend is running on port 3000 when the backend starts.
 * If not, it runs 'npm start' in the frontend directory to launch the React app automatically.
 */
@Component
public class FrontendStartupChecker implements ApplicationListener<ApplicationReadyEvent> {
    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        if (!isFrontendRunning()) {
            startFrontend();
        }
    }

    private boolean isFrontendRunning() {
        try (Socket socket = new Socket("localhost", 3000)) {
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private void startFrontend() {
        try {
            // Adjust the path if your frontend directory is elsewhere
            String frontendPath = "C:/Users/11928/IdeaProjects/spring-boot-demo/frontend";
            ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "npm start");
            pb.directory(new java.io.File(frontendPath));
            pb.inheritIO(); // Show output in the console
            pb.start();
            System.out.println("Started React frontend (npm start) automatically.");
        } catch (IOException e) {
            System.err.println("Failed to start React frontend: " + e.getMessage());
        }
    }
}

