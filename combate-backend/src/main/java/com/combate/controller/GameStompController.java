package com.combate.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class GameStompController {

    @MessageMapping("/hello")
    @SendTo("/topic/greetings")
    public String handle(String message) {
        return "Mensagem recebida: " + message;
    }
}