package com.gestionpro.repository;

import com.gestionpro.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {
    // Aquí no se escribe nada más. JpaRepository ya hace todo el trabajo.
}