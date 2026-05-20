package com.rubrica.view;

import com.rubrica.model.Persona;

import java.util.List;

/**
 * Contratto che MainFrame deve rispettare.
 * Il Presenter lavora SOLO su questa interfaccia, mai sulla classe concreta.
 */
public interface IMainView {

    /** Aggiorna la JTable con la lista passata. */
    void mostraPersone(List<Persona> persone);

    /**
     * Restituisce l'indice di riga selezionato nella tabella,
     * oppure -1 se nessuna riga è selezionata.
     */
    int getIndiceSelezionato();

    /** Mostra un JOptionPane di errore con il messaggio dato. */
    void mostraErrore(String messaggio);
}
