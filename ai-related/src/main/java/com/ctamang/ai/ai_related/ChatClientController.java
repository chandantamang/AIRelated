package com.ctamang.ai.ai_related;


import com.ctamang.ai.ai_related.chat.ChatClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class ChatClientController {

    @Autowired
    ChatClientService chatClientService;

    @GetMapping("/openai/chat")
    public String chatWithOpenAI(@RequestParam String message)
    {
        return chatClientService.chatWithOpenAI(message);
    }
}
