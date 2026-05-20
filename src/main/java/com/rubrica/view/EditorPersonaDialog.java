package com.rubrica.view;

import com.rubrica.model.Persona;
import com.rubrica.presenter.IPersonaPresenter;

import javax.swing.*;
import java.awt.*;

public class EditorPersonaDialog extends JDialog implements IEditorView {

    private final IPersonaPresenter presenter;

    // true se stiamo creando, false se stiamo modificando
    private boolean isNuova;

    // Id della persona in modifica (null se nuova)
    private Long idCorrente;

    // --- Campi del form ---
    private JTextField txtNome;
    private JTextField txtCognome;
    private JTextField txtIndirizzo;
    private JTextField txtTelefono;
    private JTextField txtEta;

    private JButton btnSalva;
    private JButton btnAnnulla;

    public EditorPersonaDialog(JFrame parent, IPersonaPresenter presenter) {
        super(parent, "Editor Persona", true); // modal
        this.presenter = presenter;
        inizializzaUI();
    }

    private void inizializzaUI() {
        setSize(350, 280);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout(5, 5));

        // Form con GridLayout: label + campo per ogni riga
        JPanel panelForm = new JPanel(new GridLayout(5, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        panelForm.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        panelForm.add(txtNome);

        panelForm.add(new JLabel("Cognome:"));
        txtCognome = new JTextField();
        panelForm.add(txtCognome);

        panelForm.add(new JLabel("Indirizzo:"));
        txtIndirizzo = new JTextField();
        panelForm.add(txtIndirizzo);

        panelForm.add(new JLabel("Telefono:"));
        txtTelefono = new JTextField();
        panelForm.add(txtTelefono);

        panelForm.add(new JLabel("Età:"));
        txtEta = new JTextField();
        panelForm.add(txtEta);

        add(panelForm, BorderLayout.CENTER);

        // Bottoni
        JPanel panelBottoni = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnSalva   = new JButton("Salva");
        btnAnnulla = new JButton("Annulla");
        panelBottoni.add(btnSalva);
        panelBottoni.add(btnAnnulla);
        add(panelBottoni, BorderLayout.SOUTH);

        collegaListener();
    }

    private void collegaListener() {
        btnSalva.addActionListener(e -> {
           if(txtNome.getText().isBlank() || txtCognome.getText().isBlank()){
                JOptionPane.showMessageDialog(this, "Nome e cognome sono obbligatori", "Errore", JOptionPane.ERROR_MESSAGE);
                return;
           }
           presenter.salvaPersona(getPersona(), isNuova);
           chiudi();
        });

        btnAnnulla.addActionListener(e -> chiudi());
    }

    // --- Implementazione IEditorView ---

    @Override
    public void setPersona(Persona persona) {
        if (persona == null) {
            isNuova = true;
            idCorrente = null;
            txtNome.setText("");
            txtCognome.setText("");
            txtIndirizzo.setText("");
            txtTelefono.setText("");
            txtEta.setText("");
        } else {
            isNuova = false;
            idCorrente = persona.getId();
            txtNome.setText(persona.getNome());
            txtCognome.setText(persona.getCognome());
            txtIndirizzo.setText(persona.getIndirizzo());
            txtTelefono.setText(persona.getTelefono());
            txtEta.setText(String.valueOf(persona.getEta()));
        }
    }

    @Override
    public Persona getPersona() {
        Persona p = new Persona(
            txtNome.getText(),
            txtCognome.getText(),
            txtIndirizzo.getText(),
            txtTelefono.getText(),
            Integer.parseInt(txtEta.getText()) 
        );
        if(!isNuova){
            p.setId(idCorrente);
        }
        return p;
    }

    @Override
    public void chiudi() {
        dispose();
    }
}
