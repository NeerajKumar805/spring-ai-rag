package com.spring_ai_rag.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring_ai_rag.demo.service.ChatService;

@RestController
@RequestMapping("/ai")
public class ChatController {

	private final ChatService chatService;

	public ChatController(ChatService chatService) {
		this.chatService = chatService;
	}

	@GetMapping("/ask")
	public String ask(@RequestParam("q") String q) {
		return chatService.ask(q);
	}

}