package com.puneet.copilot.chat.controller;

import com.puneet.copilot.ai.service.RepositoryChatService;
import com.puneet.copilot.shared.dto.ChatRequest;
import com.puneet.copilot.shared.dto.ChatResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/chat")
@CrossOrigin(origins = "http://localhost:5173")
public class RepositoryChatController {
    private final RepositoryChatService chatService;

    public RepositoryChatController(RepositoryChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {

        return chatService.chat(request);
    }

}
