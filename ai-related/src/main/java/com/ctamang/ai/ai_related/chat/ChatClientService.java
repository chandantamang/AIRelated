package com.ctamang.ai.ai_related.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.ResponseFormat;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatClientService {

    ChatModel openAIChatModel;

    public ChatClientService(ChatModel openAIChatModel) {
        this.openAIChatModel = openAIChatModel;
    }

    public String chatWithOpenAI(String message){
        ResponseFormat responseFormat = ResponseFormat.builder()
                .type(ResponseFormat.Type.JSON_SCHEMA)
                .jsonSchema("""
                            {
                              "type": "object",
                              "properties": {
                                "title": { "type": "string" },
                                "tags": {
                                  "type": "array",
                                  "items": { "type": "string" }
                                }
                              },
                              "required": ["title", "tags"],
                              "additionalProperties": false
                            }
                        """
                ).build();

        Prompt prompt = new Prompt(
                List.of(
                        new SystemMessage("you are a shopkeeper"),
                        new UserMessage(message)
                ),

                OpenAiChatOptions.builder()
                        .model("gpt-4o-mini")
                        .responseFormat(responseFormat)
                        .build()
        );

        ChatResponse chatResponse = openAIChatModel.call(prompt);

        return chatResponse.getResult().getOutput().getText();

    }

}
