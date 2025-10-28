package com.andres.backend.app.factura.services;

import com.andres.backend.app.factura.models.entities.PreguntaFaq;
import com.andres.backend.app.factura.repositories.PreguntaFaqRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ChatbotService {

    private final PreguntaFaqRepository preguntaFaqRepository;

    @Autowired
    public ChatbotService(PreguntaFaqRepository preguntaFaqRepository) {
        this.preguntaFaqRepository = preguntaFaqRepository;
    }

    @Transactional(readOnly = true)
    public List<PreguntaFaq> obtenerTodasLasPreguntas() {
        return preguntaFaqRepository.findAll();
    }
}