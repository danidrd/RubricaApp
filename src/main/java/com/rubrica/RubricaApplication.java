package com.rubrica;

import com.rubrica.presenter.PersonaPresenter;
import com.rubrica.repository.UtenteRepository;
import com.rubrica.service.PersonaService;
import com.rubrica.view.LoginDialog;
import com.rubrica.view.MainFrame;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import javax.swing.*;

@SpringBootApplication
public class RubricaApplication {

    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "false");

        // Avvia Spring senza web server
        SpringApplication app = new SpringApplication(RubricaApplication.class);
        app.setWebApplicationType(WebApplicationType.NONE);
        ConfigurableApplicationContext ctx = app.run(args);

        // Recupera i bean Spring
        PersonaService service       = ctx.getBean(PersonaService.class);
        UtenteRepository utenteRepo  = ctx.getBean(UtenteRepository.class);

        // Avvia Swing sull'Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            // Mostra prima il login
            LoginDialog login = new LoginDialog(utenteRepo);
            login.setVisible(true); // bloccante: aspetta che l'utente prema Login o chiuda

            if (!login.isLoginRiuscito()) {
                System.exit(0); // login fallito o finestra chiusa → esci
            }

            MainFrame mainFrame = new MainFrame();
            PersonaPresenter presenter = new PersonaPresenter(mainFrame, service, login.getUtenteLoggato());
            mainFrame.setPresenter(presenter);

            mainFrame.setVisible(true);
            presenter.caricaPersone();
        });
    }
}
