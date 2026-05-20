package com.rubrica.model;

import jakarta.persistence.*;

// Extra 2: entità per il sistema di login
@Entity
@Table(name = "utente")
public class Utente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    public Utente() {}

    public Long getId()                    { return id; }
    public String getUsername()            { return username; }
    public void setUsername(String u)      { this.username = u; }
    public String getPassword()            { return password; }
    public void setPassword(String p)      { this.password = p; }
}
