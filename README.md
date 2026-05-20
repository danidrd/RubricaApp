# RubricaApp

Applicazione desktop per la gestione di una rubrica telefonica personale. Ogni utente ha un proprio account e una rubrica privata, separata da quella degli altri utenti.

Sviluppata in Java con interfaccia grafica Swing e persistenza su database MySQL tramite Spring Data JPA.

---

## Funzionalità

- Login e registrazione utente
- Visualizzazione dei contatti in una tabella (nome, cognome, telefono)
- Aggiunta, modifica ed eliminazione di contatti
- Ogni contatto memorizza: nome, cognome, indirizzo, telefono, età
- Rubriche separate per utente — ogni account vede solo i propri contatti
- Persistenza su MySQL: i dati sopravvivono al riavvio dell'applicazione

---

## Architettura

Il progetto segue il pattern **MVP (Model-View-Presenter)**:

```
┌─────────┐        ┌───────────┐        ┌─────────┐
│  View   │ ──────▶│ Presenter │ ──────▶│  Model  │
│ (Swing) │◀────── │           │◀────── │ (JPA)   │
└─────────┘        └───────────┘        └─────────┘
```

- **Model** (`com.rubrica.model`): entità JPA `Persona` e `Utente`
- **Repository** (`com.rubrica.repository`): interfacce Spring Data JPA per l'accesso al DB
- **Service** (`com.rubrica.service`): logica di business, filtra i contatti per utente
- **Presenter** (`com.rubrica.presenter`): coordina View e Service, gestisce i flussi applicativi
- **View** (`com.rubrica.view`): componenti Swing (`MainFrame`, `EditorPersonaDialog`, `LoginDialog`); comunicano col Presenter tramite interfacce (`IMainView`, `IEditorView`)

Spring Boot viene usato **senza web server** (`WebApplicationType.NONE`) — gestisce solo il contesto applicativo, l'injection delle dipendenze e la connessione al database.

### Stack tecnologico

| Componente | Tecnologia |
|---|---|
| Linguaggio | Java 17 |
| Framework | Spring Boot 3.2 |
| Persistenza | Spring Data JPA / Hibernate |
| Database | MySQL 8+ |
| Interfaccia grafica | Java Swing |
| Build | Maven |

---

## Struttura del progetto

```
src/main/java/com/rubrica/
├── RubricaApplication.java         # Entry point
├── model/
│   ├── Persona.java                # Entità contatto
│   └── Utente.java                 # Entità utente
├── repository/
│   ├── PersonaRepository.java
│   └── UtenteRepository.java
├── service/
│   └── PersonaService.java
├── presenter/
│   ├── IPersonaPresenter.java      # Contratto presenter
│   └── PersonaPresenter.java
└── view/
    ├── IMainView.java              # Contratto finestra principale
    ├── IEditorView.java            # Contratto editor contatto
    ├── MainFrame.java              # Finestra principale con tabella
    ├── EditorPersonaDialog.java    # Dialog inserimento/modifica contatto
    └── LoginDialog.java            # Dialog login e registrazione
```

---

## Requisiti

- Java 17 o superiore
- MySQL 8 o superiore

---

## Installazione ed esecuzione

### 1. Creare il database

Eseguire lo script SQL sul proprio sistema MySQL:

```bash
mysql -u root -p < schema_database.sql
```

### 2. Configurare le credenziali

Aprire `credenziali_database.properties` e inserire i dati di connessione al proprio MySQL:

```properties
db.host=localhost
db.port=3306
db.username=root
db.password=tuapassword
```

### 3. Avviare l'applicazione

Posizionare `Rubrica.jar` e `credenziali_database.properties` nella stessa cartella, poi eseguire:

```bash
java -jar Rubrica.jar
```

> Il file `.properties` deve trovarsi nella stessa directory da cui si avvia il JAR.

### Credenziali di default

Lo script SQL crea un utente di default per il primo accesso:

| Username | Password |
|---|---|
| admin | admin123 |

È possibile creare nuovi account direttamente dalla schermata di login tramite il pulsante **Registrati**.

---

## Build dal sorgente

```bash
git clone <url-repository>
cd RubricaApp
mvn package -DskipTests
```

Il JAR viene generato in `target/rubrica-app-1.0.0.jar`.
