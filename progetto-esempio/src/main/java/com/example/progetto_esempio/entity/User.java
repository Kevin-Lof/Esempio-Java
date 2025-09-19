package com.example.progetto_esempio.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entità User - rappresenta la tabella 'users' nel database
 *
 * Un'entità JPA è una classe Java che rappresenta una tabella del database.
 * Ogni istanza di questa classe corrisponde a una riga nella tabella.
 *
 * Questa classe definisce la struttura dei dati per gli utenti del sistema.
 */
// @Entity indica che questa classe è un'entità JPA
// Hibernate creerà automaticamente la tabella corrispondente nel database
@Entity
// @Table specifica il nome della tabella nel database
// Se omessa, JPA userebbe il nome della classe (User) come nome tabella
@Table(name = "users")
public class User {

    /**
     * Chiave primaria della tabella
     *
     * Ogni entità JPA deve avere un identificatore univoco.
     * Questo campo rappresenta la Primary Key della tabella.
     */
    // @Id indica che questo campo è la chiave primaria
    @Id
    // @GeneratedValue specifica come viene generato il valore della chiave primaria
    // GenerationType.IDENTITY: il database genera automaticamente valori incrementali
    // Questo è ideale per database come H2, MySQL, PostgreSQL
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // @Column fornisce dettagli aggiuntivi sulla colonna del database
    // nullable = false: la colonna non può contenere valori NULL
    @Column(nullable = false)
    private Long id;

    /**
     * Nome dell'utente
     *
     * Campo obbligatorio con validazione sulla lunghezza.
     */
    // @NotBlank: validazione che verifica che il campo non sia null, vuoto o contenga solo spazi
    // Questa è una validazione lato applicazione che viene eseguita prima di salvare
    @NotBlank(message = "Il nome non può essere vuoto")
    // @Size: validazione sulla lunghezza della stringa
    // min = 2: minimo 2 caratteri, max = 50: massimo 50 caratteri
    @Size(min = 2, max = 50, message = "Il nome deve essere tra 2 e 50 caratteri")
    // @Column: configurazione della colonna nel database
    // nullable = false: vincolo di NOT NULL a livello database
    // length = 50: limita la lunghezza della colonna VARCHAR a 50 caratteri
    @Column(nullable = false, length = 50)
    private String nome;

    /**
     * Cognome dell'utente
     *
     * Campo obbligatorio con le stesse validazioni del nome.
     */
    @NotBlank(message = "Il cognome non può essere vuoto")
    @Size(min = 2, max = 50, message = "Il cognome deve essere tra 2 e 50 caratteri")
    @Column(nullable = false, length = 50)
    private String cognome;

    /**
     * Email dell'utente
     *
     * Campo obbligatorio e univoco con validazione del formato email.
     */
    @NotBlank(message = "L'email non può essere vuota")
    // @Email: validazione che verifica che il formato sia quello di un'email valida
    // Utilizza espressioni regolari per verificare il formato (es: user@domain.com)
    @Email(message = "Formato email non valido")
    // @Column con unique = true: crea un vincolo UNIQUE nel database
    // Questo impedisce di avere due utenti con la stessa email
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    /**
     * Età dell'utente
     *
     * Campo opzionale con validazione sui valori numerici.
     */
    // @Min e @Max: validazione sui valori numerici
    // L'età deve essere compresa tra 18 e 120 anni
    @Min(value = 18, message = "L'età deve essere almeno 18 anni")
    @Max(value = 120, message = "L'età non può superare 120 anni")
    // Campo opzionale: nullable = true (default), quindi può essere NULL nel database
    private Integer eta;

    /**
     * Timestamp di creazione dell'utente
     *
     * Campo automaticamente popolato al momento della creazione.
     */
    // @Column con updatable = false: impedisce che questo campo venga modificato negli update
    // Una volta settato al momento della creazione, rimarrà invariato
    @Column(name = "data_creazione", updatable = false)
    private LocalDateTime dataCreazione;

    /**
     * Timestamp dell'ultimo aggiornamento
     *
     * Campo automaticamente aggiornato ad ogni modifica dell'entità.
     */
    @Column(name = "ultimo_aggiornamento")
    private LocalDateTime ultimoAggiornamento;

    /**
     * Costruttore vuoto richiesto da JPA
     *
     * JPA/Hibernate richiede un costruttore senza parametri per creare le istanze
     * tramite reflection. Questo costruttore viene utilizzato internamente.
     */
    public User() {
        // Costruttore vuoto necessario per JPA
        // JPA usa questo costruttore per creare oggetti quando recupera dati dal database
    }

    /**
     * Costruttore con parametri per creare nuovi utenti
     *
     * Costruttore di convenienza per creare facilmente nuovi utenti.
     * Non include id (generato automaticamente) e timestamp (gestiti automaticamente).
     *
     * @param nome il nome dell'utente
     * @param cognome il cognome dell'utente
     * @param email l'email dell'utente
     * @param eta l'età dell'utente (opzionale)
     */
    public User(String nome, String cognome, String email, Integer eta) {
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.eta = eta;
        // dataCreazione e ultimoAggiornamento saranno settati dai metodi @PrePersist e @PreUpdate
    }

    /**
     * Metodo chiamato automaticamente prima di salvare l'entità nel database
     *
     * @PrePersist è un'annotazione JPA che fa eseguire questo metodo
     * automaticamente prima di ogni operazione di INSERT nel database.
     */
    @PrePersist
    protected void onCreate() {
        // LocalDateTime.now() ottiene il timestamp corrente
        // Questo metodo viene chiamato automaticamente da JPA prima del primo salvataggio
        dataCreazione = LocalDateTime.now();
        ultimoAggiornamento = LocalDateTime.now();
    }

    /**
     * Metodo chiamato automaticamente prima di aggiornare l'entità
     *
     * @PreUpdate è un'annotazione JPA che fa eseguire questo metodo
     * automaticamente prima di ogni operazione di UPDATE nel database.
     */
    @PreUpdate
    protected void onUpdate() {
        // Aggiorna solo il timestamp di ultimo aggiornamento
        // dataCreazione rimane invariata (come specificato con updatable = false)
        ultimoAggiornamento = LocalDateTime.now();
    }

    // === GETTER E SETTER ===
    // I getter e setter sono necessari per:
    // - JPA per accedere ai campi tramite reflection
    // - Spring per la serializzazione/deserializzazione JSON
    // - Il codice dell'applicazione per accedere ai dati

    /**
     * Getter per l'ID
     * @return l'identificatore univoco dell'utente
     */
    public Long getId() {
        return id;
    }

    /**
     * Setter per l'ID
     * Normalmente non utilizzato nel codice applicativo perché l'ID è auto-generato
     * @param id l'identificatore da assegnare
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Getter per il nome
     * @return il nome dell'utente
     */
    public String getNome() {
        return nome;
    }

    /**
     * Setter per il nome
     * @param nome il nome da assegnare all'utente
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Getter per il cognome
     * @return il cognome dell'utente
     */
    public String getCognome() {
        return cognome;
    }

    /**
     * Setter per il cognome
     * @param cognome il cognome da assegnare all'utente
     */
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    /**
     * Getter per l'email
     * @return l'email dell'utente
     */
    public String getEmail() {
        return email;
    }

    /**
     * Setter per l'email
     * @param email l'email da assegnare all'utente
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Getter per l'età
     * @return l'età dell'utente (può essere null)
     */
    public Integer getEta() {
        return eta;
    }

    /**
     * Setter per l'età
     * @param eta l'età da assegnare all'utente
     */
    public void setEta(Integer eta) {
        this.eta = eta;
    }

    /**
     * Getter per la data di creazione
     * @return il timestamp di quando l'utente è stato creato
     */
    public LocalDateTime getDataCreazione() {
        return dataCreazione;
    }

    /**
     * Getter per l'ultimo aggiornamento
     * @return il timestamp dell'ultimo aggiornamento dell'utente
     */
    public LocalDateTime getUltimoAggiornamento() {
        return ultimoAggiornamento;
    }

    // === METODI UTILITY ===

    /**
     * Override del metodo equals per confrontare oggetti User
     *
     * Questo metodo è importante per:
     * - Confronti in collezioni (Set, List.contains(), etc.)
     * - Test unitari
     * - Logica di business che deve confrontare utenti
     */
    @Override
    public boolean equals(Object obj) {
        // Se l'oggetto è lo stesso (stessa istanza in memoria)
        if (this == obj) return true;
        // Se l'oggetto è null o di classe diversa
        if (obj == null || getClass() != obj.getClass()) return false;
        // Cast sicuro dopo aver verificato il tipo
        User user = (User) obj;
        // Confronto basato sull'ID (se presente) o sull'email (campo univoco)
        // Objects.equals gestisce correttamente i valori null
        return Objects.equals(id, user.id) && Objects.equals(email, user.email);
    }

    /**
     * Override del metodo hashCode per la generazione di hash
     *
     * Deve essere coerente con equals(): se due oggetti sono equals,
     * devono avere lo stesso hashCode.
     */
    @Override
    public int hashCode() {
        // Objects.hash genera un hash basato sui campi forniti
        // Utilizziamo gli stessi campi utilizzati in equals
        return Objects.hash(id, email);
    }

    /**
     * Override del metodo toString per una rappresentazione testuale leggibile
     *
     * Utile per:
     * - Debug e logging
     * - Visualizzazione nei test
     * - Output di console
     */
    @Override
    public String toString() {
        // StringBuilder è più efficiente di concatenazione di stringhe per output lunghi
        return "User{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", email='" + email + '\'' +
                ", eta=" + eta +
                ", dataCreazione=" + dataCreazione +
                ", ultimoAggiornamento=" + ultimoAggiornamento +
                '}';
    }
}
