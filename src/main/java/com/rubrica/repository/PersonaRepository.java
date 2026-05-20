package com.rubrica.repository;

import com.rubrica.model.Persona;
import com.rubrica.model.Utente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {
    List<Persona> findByUtente(Utente utente);
}
