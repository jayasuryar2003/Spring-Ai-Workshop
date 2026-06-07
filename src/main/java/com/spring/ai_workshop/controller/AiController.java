package com.spring.ai_workshop.controller;

import com.spring.ai_workshop.service.AudioService;
import com.spring.ai_workshop.service.ChatService;
import com.spring.ai_workshop.service.ImageService;
import org.springframework.ai.image.ImageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AiController {
    @Autowired
    private ChatService chatservice;
    @Autowired
    private AudioService audioService;
    @Autowired
    private ImageService imageService;


    @GetMapping("/ask-ai")
    public String askAi(@RequestParam String prompt) {
        return chatservice.askAI(prompt);
    }

    @GetMapping("/generate-audio")
    public String generateAudio(@RequestParam String text) {
        return audioService.convertTextToSpeech(text);
    }



    @GetMapping("/generate-image")
    public String generateImage(@RequestParam String prompt) {
        return imageService.generateImage(prompt);
    }
}
