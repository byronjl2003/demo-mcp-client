package com.example.mcpclient.service;

import com.example.mcpclient.model.McpServer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.Assertions;
import org.mockito.ArgumentCaptor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.client.McpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallback;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SemanticRouterServiceTest {

    @Mock
    private McpToolCallbackProvider toolCallbackProvider;

    @Mock
    private ChatClient chatClient;

    @Mock
    private ChatClient.CallSpec callSpec;

    @Mock
    private ChatClient.PromptSpec promptSpec;

    @InjectMocks
    private SemanticRouterService semanticRouterService;

    @Test
    public void testRoute() {
        // Given
        ToolCallback mockToolCallback = new ToolCallback() {
            @Override
            public String getName() {
                return "mockTool";
            }

            @Override
            public String getDescription() {
                return "A mock tool";
            }

            @Override
            public Object call(Object input) {
                return "mock response";
            }
        };
        when(toolCallbackProvider.getToolCallbacks()).thenReturn(new ToolCallback[]{mockToolCallback});

        when(chatClient.prompt()).thenReturn(promptSpec);
        when(promptSpec.user("test prompt")).thenReturn(promptSpec);
        ArgumentCaptor<ToolCallback> captor = ArgumentCaptor.forClass(ToolCallback.class);
        when(promptSpec.tools(captor.capture())).thenReturn(promptSpec);
        when(promptSpec.call()).thenReturn(callSpec);
        when(callSpec.content()).thenReturn("mock response");

        // When
        String response = semanticRouterService.route("test prompt");

        // Then
        Assertions.assertEquals("mock response", response);
        List<ToolCallback> capturedTools = captor.getAllValues();
        Assertions.assertEquals(1, capturedTools.size());
        Assertions.assertEquals("mockTool", capturedTools.get(0).getName());
    }
}
