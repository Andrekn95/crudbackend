package com.andres.backend.app.factura.controllers;

import com.andres.backend.app.factura.models.entities.PreguntaFaq;
import com.andres.backend.app.factura.services.ChatbotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/chatbot")
@CrossOrigin(origins = "*")
public class ChatbotController {

    private final ChatbotService chatbotService;

    @Autowired
    public ChatbotController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    @GetMapping("/preguntas")
    public ResponseEntity<List<PreguntaFaq>> obtenerPreguntas() {
        List<PreguntaFaq> preguntas = chatbotService.obtenerTodasLasPreguntas();
        return ResponseEntity.ok(preguntas);
    }

    @GetMapping("/preguntas/all")
    public ResponseEntity<List<PreguntaFaq>> findAll() {
        return ResponseEntity.ok(chatbotService.obtenerTodasLasPreguntas());
    }
}