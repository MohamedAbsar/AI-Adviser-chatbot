package com.ironlady.aiadvisor.controller;

import com.ironlady.aiadvisor.service.AiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin
public class ChatController {

    private final AiService aiService;

    public ChatController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping
    public String chat(@RequestBody String userMessage) {
        return aiService.getResponse(userMessage);
    }
}