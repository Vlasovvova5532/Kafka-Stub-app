package com.example.stubApplication.Controller;

import com.example.stubApplication.DTO.MessageRequest;
import com.example.stubApplication.Service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController
{
   private final MessageService messageService;

    public MessageController(MessageService messageService)
    {
        this.messageService = messageService;
    }

    @PostMapping("/post-message")
    public ResponseEntity<String> postMessage(@RequestBody MessageRequest messageRequest)
    {
        try
        {
            messageService.postMessage(messageRequest);
            return ResponseEntity.ok("OK");
        }
        catch (Exception e)
        {
            return ResponseEntity.status(500).body("ERROR");
        }
    }
}

