package com.um.springbootprojstructure.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;

@Component
public class PromptHistoryLogger implements ApplicationRunner {

    private final PromptHistoryProperties props;

    public PromptHistoryLogger(PromptHistoryProperties props) {
        this.props = props;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String history = props.getHistory();
        if (history == null || history.isBlank()) return;

        Path logPath = Path.of("user-prompt.log"); // project root
        String entry = ""
                + "=== Prompt history appended @ " + Instant.now() + " ===\n"
                + history.strip() + "\n\n";

        Files.writeString(
                logPath,
                entry,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.WRITE,
                StandardOpenOption.APPEND
        );
    }
}
