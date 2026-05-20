package com.rubrica.presenter;

import com.rubrica.model.Persona;

/**
 * Contratto del Presenter.
 * I listener dei bottoni in MainFrame chiamano SOLO questi metodi.
 */
public interface IPersonaPresenter {

    /** Carica dal DB e aggiorna la tabella. Chiamato all'avvio. */
    void caricaPersone();

    /** Apre EditorPersonaDialog con campi vuoti. */
    void nuovaPersona();

    /**
     * Apre EditorPersonaDialog precompilato con i dati della persona
     * all'indice selezionato. Mostra errore se indice == -1.
     */
    void modificaPersona(int indiceSelezionato);

    /**
     * Chiede conferma all'utente, poi elimina la persona all'indice selezionato.
     * Mostra errore se indice == -1.
     */
    void eliminaPersona(int indiceSelezionato);

    /**
     * Salva (insert o update) la persona e ricarica la tabella.
     * Chiamato dal bottone "Salva" di EditorPersonaDialog.
     *
     * @param persona  l'oggetto costruito dalla view
     * @param isNuova  true → insert, false → update
     */
    void salvaPersona(Persona persona, boolean isNuova);
}
