package com.rubrica.model;

import jakarta.persistence.*;

@Entity
@Table(name = "persona")
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String cognome;

    private String indirizzo;
    private String telefono;
    private int eta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "utente_id")
    private Utente utente;

    public Persona() {}

    public Persona(String nome, String cognome, String indirizzo, String telefono, int eta) {
        this.nome = nome;
        this.cognome = cognome;
        this.indirizzo = indirizzo;
        this.telefono = telefono;
        this.eta = eta;
    }

    public void setId(Long id)           { this.id = id; }
    public Long getId()                  { return id; }
    public Utente getUtente()            { return utente; }
    public void setUtente(Utente u)      { this.utente = u; }
    public String getNome()              { return nome; }
    public void setNome(String nome)     { this.nome = nome; }
    public String getCognome()           { return cognome; }
    public void setCognome(String c)     { this.cognome = c; }
    public String getIndirizzo()         { return indirizzo; }
    public void setIndirizzo(String i)   { this.indirizzo = i; }
    public String getTelefono()          { return telefono; }
    public void setTelefono(String t)    { this.telefono = t; }
    public int getEta()                  { return eta; }
    public void setEta(int eta)          { this.eta = eta; }

    @Override
    public String toString() {
        return nome + " " + cognome;
    }
}
