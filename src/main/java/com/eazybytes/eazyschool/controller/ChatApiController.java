package com.eazybytes.eazyschool.controller;


import org.springframework.web.bind.annotation.*;
import com.eazybytes.eazyschool.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;



@RestController
@RequestMapping("/api/chat")
public class ChatApiController {

    @Autowired
    private AIService aiService;

    @PostMapping
    public String chat(@RequestBody String message) {

        return aiService.ask(message);

    }
}