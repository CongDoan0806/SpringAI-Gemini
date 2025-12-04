package com.example.ai_gemini_intergrate.controller;

import com.example.ai_gemini_intergrate.dto.ChatRequest;
import com.example.ai_gemini_intergrate.service.GeminiService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {
    private final GeminiService geminiService;
    
    public ChatController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }
    @CrossOrigin(origins = "*")
    @PostMapping("/chat")
    public String chat(@RequestBody ChatRequest request) {
        return geminiService.chat(request.message());
    }
}
