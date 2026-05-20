package com.rubrica.presenter;

import com.rubrica.model.Persona;
import com.rubrica.model.Utente;
import com.rubrica.service.PersonaService;
import com.rubrica.view.EditorPersonaDialog;
import com.rubrica.view.IMainView;

import javax.swing.*;
import java.util.List;

public class PersonaPresenter implements IPersonaPresenter {

    private final IMainView mainView;
    private final PersonaService service;
    private final Utente utenteCorrente;

    private List<Persona> personeCorrente;

    public PersonaPresenter(IMainView mainView, PersonaService service, Utente utenteCorrente) {
        this.mainView       = mainView;
        this.service        = service;
        this.utenteCorrente = utenteCorrente;
    }

    @Override
    public void caricaPersone() {
        personeCorrente = service.trovaTutte(utenteCorrente);
        mainView.mostraPersone(personeCorrente);
    }

    @Override
    public void nuovaPersona() {
        EditorPersonaDialog editor = new EditorPersonaDialog((JFrame) mainView, this);
        editor.setPersona(null);
        editor.setVisible(true);
    }

    @Override
    public void modificaPersona(int indiceSelezionato) {
        if (indiceSelezionato == -1) {
            mainView.mostraErrore("Seleziona una persona da modificare");
            return;
        }
        Persona persona = personeCorrente.get(indiceSelezionato);
        EditorPersonaDialog editor = new EditorPersonaDialog((JFrame) mainView, this);
        editor.setPersona(persona);
        editor.setVisible(true);
    }

    @Override
    public void eliminaPersona(int indiceSelezionato) {
        if (indiceSelezionato == -1) {
            mainView.mostraErrore("Seleziona una persona da eliminare");
            return;
        }
        Persona persona = personeCorrente.get(indiceSelezionato);
        int risposta = JOptionPane.showConfirmDialog(
            (JFrame) mainView,
            "Eliminare " + persona.getNome() + " " + persona.getCognome() + "?",
            "Conferma eliminazione",
            JOptionPane.YES_NO_OPTION
        );
        if (risposta == JOptionPane.YES_OPTION) {
            service.elimina(persona.getId());
            caricaPersone();
        }
    }

    @Override
    public void salvaPersona(Persona persona, boolean isNuova) {
        persona.setUtente(utenteCorrente);
        service.salva(persona);
        caricaPersone();
    }
}
