package com.rubrica.repository;

import com.rubrica.model.Utente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UtenteRepository extends JpaRepository<Utente, Long> {
    Optional<Utente> findByUsernameAndPassword(String username, String password);
    Optional<Utente> findByUsername(String username);
}
