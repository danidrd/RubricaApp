package com.rubrica.view;

import com.rubrica.model.Persona;

/**
 * Contratto che EditorPersonaDialog deve rispettare.
 */
public interface IEditorView {

    /**
     * Popola i campi del form con i dati della persona (usato per la modifica).
     * Per "nuovo" viene chiamato con persona == null → campi vuoti.
     */
    void setPersona(Persona persona);

    /**
     * Legge i campi del form e restituisce un oggetto Persona con i valori inseriti.
     * Se si sta modificando, l'id deve essere preservato.
     */
    Persona getPersona();

    /** Chiude la finestra di dialogo. */
    void chiudi();
}
