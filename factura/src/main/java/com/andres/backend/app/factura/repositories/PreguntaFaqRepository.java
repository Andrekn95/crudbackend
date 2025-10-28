package com.andres.backend.app.factura.repositories;

import com.andres.backend.app.factura.models.entities.PreguntaFaq;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PreguntaFaqRepository extends JpaRepository<PreguntaFaq, Long> {
}