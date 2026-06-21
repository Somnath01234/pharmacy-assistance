package com.pharmacy.assistance.controllers;

import com.pharmacy.assistance.components.ChatRequest;
import com.pharmacy.assistance.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/ask")
    public ResponseEntity<String> ask(@RequestBody ChatRequest request) {
        return ResponseEntity.ok(chatService.ask(request));
    }
}
