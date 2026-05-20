package com.rubrica.view;

import com.rubrica.model.Persona;
import com.rubrica.presenter.IPersonaPresenter;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame implements IMainView {

    private IPersonaPresenter presenter;

    // --- Componenti UI ---
    private JTable tabella;
    private DefaultTableModel tableModel;
    private JButton btnNuovo;
    private JButton btnModifica;
    private JButton btnElimina;

    public MainFrame() {
        super("Rubrica Telefonica");
        inizializzaUI();
    }

    private void inizializzaUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Tabella: solo nome, cognome, telefono
        String[] colonne = {"Nome", "Cognome", "Telefono"};
        tableModel = new DefaultTableModel(colonne, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tabella = new JTable(tableModel);
        tabella.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(tabella), BorderLayout.CENTER);

        // Pannello bottoni in basso
        JPanel panelBottoni = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnNuovo    = new JButton("Nuovo");
        btnModifica = new JButton("Modifica");
        btnElimina  = new JButton("Elimina");
        panelBottoni.add(btnNuovo);
        panelBottoni.add(btnModifica);
        panelBottoni.add(btnElimina);
        add(panelBottoni, BorderLayout.SOUTH);

        collegaListener();
    }

    private void collegaListener() {
        btnNuovo.addActionListener(e -> {
            presenter.nuovaPersona();
        });

        btnModifica.addActionListener(e -> {
            presenter.modificaPersona(getIndiceSelezionato());
        });

        btnElimina.addActionListener(e -> {
            presenter.eliminaPersona(getIndiceSelezionato());
        });
    }

    // Chiamato dal Presenter dopo aver iniettato se stesso
    public void setPresenter(IPersonaPresenter presenter) {
        this.presenter = presenter;
    }

    // --- Implementazione IMainView ---

    @Override
    public void mostraPersone(List<Persona> persone) {
        tableModel.setRowCount(0); // svuota la tabella
        for (Persona p : persone) {
            tableModel.addRow(new Object[]{p.getNome(), p.getCognome(), p.getTelefono()});
        }
    }

    @Override
    public int getIndiceSelezionato() {
        return tabella.getSelectedRow();
    }

    @Override
    public void mostraErrore(String messaggio) {
        JOptionPane.showMessageDialog(this, messaggio, "Errore", JOptionPane.ERROR_MESSAGE);
    }
}
