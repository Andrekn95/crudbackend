package com.andres.backend.app.factura.models.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "preguntas_faq")
public class PreguntaFaq {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String pregunta;
    
    @Column(nullable = false)
    private String respuesta;

    // Constructores
    public PreguntaFaq() {}

    public PreguntaFaq(String pregunta, String respuesta) {
        this.pregunta = pregunta;
        this.respuesta = respuesta;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPregunta() {
        return pregunta;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }
}