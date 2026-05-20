package com.rubrica.view;

import com.rubrica.model.Utente;
import com.rubrica.repository.UtenteRepository;

import javax.swing.*;
import java.awt.*;

public class LoginDialog extends JDialog {

    private final UtenteRepository utenteRepository;
    private boolean loginRiuscito = false;
    private Utente utenteLoggato = null;

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnRegistrati;

    public LoginDialog(UtenteRepository utenteRepository) {
        super((Frame) null, "Login", true);
        this.utenteRepository = utenteRepository;
        inizializzaUI();
    }

    private void inizializzaUI() {
        setSize(300, 190);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        JPanel panelForm = new JPanel(new GridLayout(2, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        panelForm.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panelForm.add(txtUsername);
        panelForm.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panelForm.add(txtPassword);
        add(panelForm, BorderLayout.CENTER);

        JPanel panelBottoni = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnLogin      = new JButton("Login");
        btnRegistrati = new JButton("Registrati");
        panelBottoni.add(btnLogin);
        panelBottoni.add(btnRegistrati);
        add(panelBottoni, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> tentaLogin());
        btnRegistrati.addActionListener(e -> apriRegistrazione());

        // Premi Invio per fare login
        getRootPane().setDefaultButton(btnLogin);
    }

    private void tentaLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        utenteRepository.findByUsernameAndPassword(username, password).ifPresentOrElse(
            utente -> {
                utenteLoggato = utente;
                loginRiuscito = true;
                dispose();
            },
            () -> JOptionPane.showMessageDialog(this, "Username o password errati", "Errore", JOptionPane.ERROR_MESSAGE)
        );
    }

    private void apriRegistrazione() {
        JDialog regDialog = new JDialog(this, "Nuovo account", true);
        regDialog.setSize(300, 200);
        regDialog.setLocationRelativeTo(this);
        regDialog.setLayout(new BorderLayout(5, 5));

        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        form.add(new JLabel("Username:"));
        JTextField txtNewUser = new JTextField();
        form.add(txtNewUser);
        form.add(new JLabel("Password:"));
        JPasswordField txtNewPass = new JPasswordField();
        form.add(txtNewPass);
        form.add(new JLabel("Conferma password:"));
        JPasswordField txtConferma = new JPasswordField();
        form.add(txtConferma);
        regDialog.add(form, BorderLayout.CENTER);

        JButton btnCrea = new JButton("Crea account");
        regDialog.add(btnCrea, BorderLayout.SOUTH);

        btnCrea.addActionListener(ev -> {
            String username  = txtNewUser.getText().trim();
            String password  = new String(txtNewPass.getPassword());
            String conferma  = new String(txtConferma.getPassword());

            if (username.isBlank() || password.isBlank()) {
                JOptionPane.showMessageDialog(regDialog, "Username e password sono obbligatori");
                return;
            }
            if (!password.equals(conferma)) {
                JOptionPane.showMessageDialog(regDialog, "Le password non coincidono");
                return;
            }
            if (utenteRepository.findByUsername(username).isPresent()) {
                JOptionPane.showMessageDialog(regDialog, "Username già in uso");
                return;
            }

            Utente nuovo = new Utente();
            nuovo.setUsername(username);
            nuovo.setPassword(password);
            utenteRepository.save(nuovo);

            JOptionPane.showMessageDialog(regDialog, "Account creato! Ora puoi fare il login.");
            regDialog.dispose();
        });

        regDialog.setVisible(true);
    }

    public boolean isLoginRiuscito() {
        return loginRiuscito;
    }

    public Utente getUtenteLoggato() {
        return utenteLoggato;
    }
}
