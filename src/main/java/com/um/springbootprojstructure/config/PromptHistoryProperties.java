package com.um.springbootprojstructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "user.prompt")
public class PromptHistoryProperties {

    /**
     * A multi-line string containing the prompt/input history.
     * Stored in application.properties and appended to ./user-prompt.log on startup.
     */
    private String history = "";

    public String getHistory() {
        return history;
    }

    public void setHistory(String history) {
        this.history = history;
    }
}
