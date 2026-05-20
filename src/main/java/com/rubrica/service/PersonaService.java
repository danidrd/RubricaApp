package com.rubrica.service;

import com.rubrica.model.Persona;
import com.rubrica.model.Utente;
import com.rubrica.repository.PersonaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaService {

    private final PersonaRepository repository;

    public PersonaService(PersonaRepository repository) {
        this.repository = repository;
    }

    public List<Persona> trovaTutte(Utente utente) {
        return repository.findByUtente(utente);
    }

    public Persona salva(Persona persona) {
        return repository.save(persona);
    }

    public void elimina(Long id) {
        repository.deleteById(id);
    }
}
