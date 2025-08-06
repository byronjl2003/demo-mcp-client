package com.example.mcpclient.service;

import com.example.mcpclient.model.McpServer;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.client.McpToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
public class SemanticRouterService {

    private final ChatClient chatClient;
    private final McpToolCallbackProvider toolCallbackProvider;

    public SemanticRouterService(ChatClient chatClient, McpToolCallbackProvider toolCallbackProvider) {
        this.chatClient = chatClient;
        this.toolCallbackProvider = toolCallbackProvider;
    }

    public String route(String prompt) {
        return chatClient.prompt()
                .user(prompt)
                .tools(toolCallbackProvider.getToolCallbacks())
                .call()
                .content();
    }
}
