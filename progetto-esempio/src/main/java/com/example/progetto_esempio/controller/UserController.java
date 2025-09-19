// Package per i controller - gestiscono le richieste HTTP
// I controller sono il punto di ingresso per le API REST
package com.example.progetto_esempio.controller;

// Import delle classi del nostro progetto
import com.example.progetto_esempio.entity.User;
import com.example.progetto_esempio.service.UserService;

// Import per le annotazioni Spring Web
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Import per la validazione
import jakarta.validation.Valid;

// Import per le collezioni Java
import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

// Import per le eccezioni
import java.util.NoSuchElementException;

/**
 * Controller REST per la gestione degli utenti
 *
 * Questo controller espone API REST per operazioni CRUD sugli utenti.
 * Segue le convenzioni RESTful:
 * - GET per operazioni di lettura
 * - POST per creazione di nuove risorse
 * - PUT per aggiornamento completo di risorse esistenti
 * - DELETE per eliminazione di risorse
 *
 * Il controller si occupa di:
 * - Ricevere le richieste HTTP
 * - Validare i dati in input
 * - Delegare la logica di business al servizio
 * - Gestire gli errori e le eccezioni
 * - Restituire le risposte HTTP con i codici di stato appropriati
 */
// @RestController combina @Controller e @ResponseBody
// Indica che questo è un controller REST e tutti i metodi restituiscono dati JSON
@RestController
// @RequestMapping definisce il path base per tutte le API di questo controller
// Tutte le URL inizieranno con /api/users
@RequestMapping("/api/users")
// @CrossOrigin permette richieste da domini diversi (CORS)
// Necessario se il frontend è su un dominio/porta diversa dal backend
@CrossOrigin(origins = "*") // In produzione specificate i domini consentiti
public class UserController {

    /**
     * Servizio per la logica di business degli utenti
     *
     * Il controller delega tutta la logica di business al servizio.
     * Questo rispetta il principio di separazione delle responsabilità:
     * - Controller: gestisce HTTP, validazione input, gestione errori
     * - Service: logica di business, regole, orchestrazione
     * - Repository: accesso ai dati
     */
    @Autowired
    private UserService userService;

    // ==========================================
    // ENDPOINT DI CREAZIONE
    // ==========================================

    /**
     * Crea un nuovo utente
     *
     * Endpoint: POST /api/users
     * Content-Type: application/json
     *
     * Esempio di richiesta:
     * POST /api/users
     * {
     *   "nome": "Mario",
     *   "cognome": "Rossi",
     *   "email": "mario.rossi@email.com",
     *   "eta": 30
     * }
     *
     * @param user l'utente da creare (deserializzato automaticamente da JSON)
     * @return ResponseEntity<User> risposta con utente creato e codice 201 Created
     */
    // @PostMapping indica che questo metodo gestisce richieste HTTP POST
    // Il path è relativo a quello definito in @RequestMapping della classe
    @PostMapping
    public ResponseEntity<User> creaUtente(
            // @RequestBody indica che il parametro deve essere deserializzato dal corpo della richiesta
            // @Valid attiva la validazione automatica basata sulle annotazioni
            // dell'entità User (@NotBlank, @Email, @Size, etc.)
            @Valid @RequestBody User user) {

        try {
            // Deleghiamo la creazione al servizio che contiene la logica di business
            // Il servizio si occuperà di validare unicità email e altre regole
            User nuovoUtente = userService.creaUtente(user);

            // ResponseEntity.status() permette di specificare il codice di stato HTTP
            // HttpStatus.CREATED (201) è il codice appropriato per risorse create
            // Il corpo della risposta contiene l'utente appena creato con ID generato
            return ResponseEntity.status(HttpStatus.CREATED).body(nuovoUtente);

        } catch (IllegalArgumentException e) {
            // IllegalArgumentException viene lanciata per errori di validazione business
            // (email duplicata, età non valida, etc.)
            // Restituiamo 400 Bad Request con messaggio di errore
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(null); // In produzione potreste restituire un DTO con l'errore
        } catch (Exception e) {
            // Gestiamo eventuali altri errori non previsti
            // In produzione implementereste un @ControllerAdvice per gestione centralizzata errori
            System.err.println("Errore durante creazione utente: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    // ==========================================
    // ENDPOINT DI LETTURA
    // ==========================================

    /**
     * Recupera tutti gli utenti
     *
     * Endpoint: GET /api/users
     *
     * Esempio di richiesta:
     * GET /api/users
     *
     * Risposta di esempio:
     * [
     *   {
     *     "id": 1,
     *     "nome": "Mario",
     *     "cognome": "Rossi",
     *     "email": "mario.rossi@email.com",
     *     "eta": 30,
     *     "dataCreazione": "2024-01-15T10:30:00",
     *     "ultimoAggiornamento": "2024-01-15T10:30:00"
     *   }
     * ]
     *
     * @return ResponseEntity<List<User>> lista di tutti gli utenti
     */
    // @GetMapping gestisce richieste HTTP GET
    // Senza parametri di path, risponde a GET /api/users
    @GetMapping
    public ResponseEntity<List<User>> ottieniTuttiGliUtenti() {
        try {
            // Deleghiamo al servizio il recupero di tutti gli utenti
            List<User> utenti = userService.trovaTuttiGliUtenti();

            // Controlliamo se la lista è vuota
            if (utenti.isEmpty()) {
                // 204 No Content indica successo ma nessun dato da restituire
                return ResponseEntity.noContent().build();
            }

            // 200 OK con la lista degli utenti nel corpo della risposta
            return ResponseEntity.ok(utenti);

        } catch (Exception e) {
            System.err.println("Errore durante recupero utenti: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    /**
     * Recupera un utente per ID
     *
     * Endpoint: GET /api/users/{id}
     *
     * Esempio di richiesta:
     * GET /api/users/1
     *
     * @param id l'ID dell'utente da recuperare (estratto dall'URL)
     * @return ResponseEntity<User> l'utente trovato o 404 se non esiste
     */
    // @GetMapping con parametro {id} gestisce GET con path variable
    // {id} è un placeholder che viene mappato sul parametro del metodo
    @GetMapping("/{id}")
    public ResponseEntity<User> ottieniUtentePerId(
            // @PathVariable estrae il valore {id} dall'URL e lo mappa sul parametro
            // Spring converte automaticamente la stringa URL in Long
            @PathVariable Long id) {

        try {
            // Il servizio restituisce Optional<User> per gestire il caso "non trovato"
            Optional<User> utente = userService.trovaUtentePerId(id);

            // Se l'Optional contiene un valore, restituiamo 200 OK con l'utente
            if (utente.isPresent()) {
                return ResponseEntity.ok(utente.get());
            } else {
                // Se l'Optional è vuoto, restituiamo 404 Not Found
                return ResponseEntity.notFound().build();
            }

        } catch (IllegalArgumentException e) {
            // ID non valido (null, negativo, etc.)
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            System.err.println("Errore durante recupero utente ID " + id + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    /**
     * Cerca un utente per email
     *
     * Endpoint: GET /api/users/email/{email}
     *
     * Esempio di richiesta:
     * GET /api/users/email/mario.rossi@email.com
     *
     * @param email l'email dell'utente da cercare
     * @return ResponseEntity<User> l'utente trovato o 404 se non esiste
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<User> ottieniUtentePerEmail(
            @PathVariable String email) {

        try {
            Optional<User> utente = userService.trovaUtentePerEmail(email);

            return utente.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());

            // Il codice sopra è equivalente a:
            // if (utente.isPresent()) {
            //     return ResponseEntity.ok(utente.get());
            // } else {
            //     return ResponseEntity.notFound().build();
            // }

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            System.err.println("Errore durante ricerca per email " + email + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    // ==========================================
    // ENDPOINT DI RICERCA CON QUERY PARAMETERS
    // ==========================================

    /**
     * Cerca utenti per nome (ricerca parziale)
     *
     * Endpoint: GET /api/users/cerca?nome={nome}
     *
     * Esempio di richiesta:
     * GET /api/users/cerca?nome=Mario
     *
     * @param nome il nome da cercare (può essere parziale)
     * @return ResponseEntity<List<User>> lista degli utenti che corrispondono
     */
    @GetMapping("/cerca")
    public ResponseEntity<List<User>> cercaUtenti(
            // @RequestParam estrae parametri dalla query string (?nome=valore)
            // required = false rende il parametro opzionale
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Integer etaMin,
            @RequestParam(required = false) Integer etaMax) {

        try {
            List<User> utenti;

            // Logica di ricerca basata sui parametri forniti
            if (nome != null && !nome.trim().isEmpty()) {
                // Ricerca per nome se fornito
                utenti = userService.cercaUtentiPerNome(nome);
            } else if (etaMin != null && etaMax != null) {
                // Ricerca per fascia di età se fornita
                utenti = userService.trovaUtentiPerFasciaEta(etaMin, etaMax);
            } else {
                // Se nessun parametro di ricerca, restituiamo tutti
                utenti = userService.trovaTuttiGliUtenti();
            }

            if (utenti.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(utenti);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            System.err.println("Errore durante ricerca utenti: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    // ==========================================
    // ENDPOINT DI AGGIORNAMENTO
    // ==========================================

    /**
     * Aggiorna un utente esistente
     *
     * Endpoint: PUT /api/users/{id}
     * Content-Type: application/json
     *
     * Esempio di richiesta:
     * PUT /api/users/1
     * {
     *   "nome": "Mario",
     *   "cognome": "Verdi",
     *   "email": "mario.verdi@email.com",
     *   "eta": 31
     * }
     *
     * @param id l'ID dell'utente da aggiornare
     * @param user i nuovi dati dell'utente
     * @return ResponseEntity<User> l'utente aggiornato o errore appropriato
     */
    // @PutMapping gestisce richieste HTTP PUT per aggiornamenti completi
    @PutMapping("/{id}")
    public ResponseEntity<User> aggiornaUtente(
            @PathVariable Long id,
            @Valid @RequestBody User user) {

        try {
            // Deleghiamo l'aggiornamento al servizio
            User utenteAggiornato = userService.aggiornaUtente(id, user);

            // 200 OK con l'utente aggiornato
            return ResponseEntity.ok(utenteAggiornato);

        } catch (NoSuchElementException e) {
            // Utente non trovato - 404 Not Found
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException e) {
            // Errori di validazione business - 400 Bad Request
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            System.err.println("Errore durante aggiornamento utente ID " + id + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    // ==========================================
    // ENDPOINT DI ELIMINAZIONE
    // ==========================================

    /**
     * Elimina un utente
     *
     * Endpoint: DELETE /api/users/{id}
     *
     * Esempio di richiesta:
     * DELETE /api/users/1
     *
     * @param id l'ID dell'utente da eliminare
     * @return ResponseEntity<Void> risposta senza corpo, solo codice di stato
     */
    // @DeleteMapping gestisce richieste HTTP DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminaUtente(@PathVariable Long id) {

        try {
            // Il servizio restituisce boolean per indicare se l'eliminazione è avvenuta
            boolean eliminato = userService.eliminaUtente(id);

            if (eliminato) {
                // 204 No Content indica eliminazione avvenuta con successo
                return ResponseEntity.noContent().build();
            } else {
                // 404 Not Found se l'utente non esisteva
                return ResponseEntity.notFound().build();
            }

        } catch (IllegalArgumentException e) {
            // ID non valido - 400 Bad Request
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            System.err.println("Errore durante eliminazione utente ID " + id + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // ==========================================
    // ENDPOINT STATISTICI E UTILITÀ
    // ==========================================

    /**
     * Ottieni statistiche degli utenti
     *
     * Endpoint: GET /api/users/statistiche
     *
     * Esempio di risposta:
     * {
     *   "totaleUtenti": 150,
     *   "utentiMaggiorenni": 140,
     *   "etaMedia": 35.5
     * }
     *
     * @return ResponseEntity<Map<String, Object>> mappa con le statistiche
     */
    @GetMapping("/statistiche")
    public ResponseEntity<Map<String, Object>> ottieniStatistiche() {
        try {
            // Creiamo una mappa per le statistiche
            Map<String, Object> statistiche = new HashMap<>();

            // Popoliamo le statistiche usando i metodi del servizio
            statistiche.put("totaleUtenti", userService.contaTuttiGliUtenti());
            statistiche.put("utentiMaggiorenni", userService.contaUtentiMaggiorenni());

            // Calcoliamo l'età media (semplificato)
            List<User> tuttiUtenti = userService.trovaTuttiGliUtenti();
            double etaMedia = tuttiUtenti.stream()
                    .filter(u -> u.getEta() != null) // Filtriamo utenti senza età
                    .mapToInt(User::getEta)
                    .average()
                    .orElse(0.0);
            statistiche.put("etaMedia", Math.round(etaMedia * 100.0) / 100.0); // 2 decimali

            return ResponseEntity.ok(statistiche);

        } catch (Exception e) {
            System.err.println("Errore durante calcolo statistiche: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    /**
     * Verifica disponibilità email
     *
     * Endpoint: GET /api/users/disponibilita-email?email={email}&escludiId={id}
     *
     * Utile per validazioni lato client durante la registrazione o modifica profilo
     *
     * @param email l'email da verificare
     * @param escludiId ID utente da escludere dal controllo (opzionale, per aggiornamenti)
     * @return ResponseEntity<Map<String, Boolean>> {"disponibile": true/false}
     */
    @GetMapping("/disponibilita-email")
    public ResponseEntity<Map<String, Boolean>> verificaDisponibilitaEmail(
            @RequestParam String email,
            @RequestParam(required = false) Long escludiId) {

        try {
            boolean disponibile = userService.emailDisponibile(email, escludiId);

            Map<String, Boolean> risposta = new HashMap<>();
            risposta.put("disponibile", disponibile);

            return ResponseEntity.ok(risposta);

        } catch (Exception e) {
            System.err.println("Errore durante verifica email: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    /**
     * Endpoint per test di salute dell'API
     *
     * Endpoint: GET /api/users/health
     *
     * Utile per verificare che l'API sia operativa
     *
     * @return ResponseEntity<Map<String, String>> stato dell'API
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "OK");
        status.put("service", "User API");
        status.put("timestamp", java.time.LocalDateTime.now().toString());

        return ResponseEntity.ok(status);
    }

    // ==========================================
    // ENDPOINT DI UTILITÀ AVANZATI
    // ==========================================

    /**
     * Trova gli utenti più giovani
     *
     * Endpoint: GET /api/users/giovani
     *
     * @return ResponseEntity<List<User>> utenti ordinati per età crescente
     */
    @GetMapping("/giovani")
    public ResponseEntity<List<User>> ottieniUtentiPiuGiovani() {
        try {
            List<User> utentiGiovani = userService.trovaUtentiPiuGiovani();

            if (utentiGiovani.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(utentiGiovani);

        } catch (Exception e) {
            System.err.println("Errore durante recupero utenti giovani: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    /**
     * Trova utenti per dominio email
     *
     * Endpoint: GET /api/users/dominio/{dominio}
     *
     * Esempio: GET /api/users/dominio/gmail.com
     *
     * @param dominio il dominio email da cercare
     * @return ResponseEntity<List<User>> utenti con quel dominio
     */
    @GetMapping("/dominio/{dominio}")
    public ResponseEntity<List<User>> ottieniUtentiPerDominio(@PathVariable String dominio) {
        try {
            // Aggiungiamo @ se non presente
            String dominioCompleto = dominio.startsWith("@") ? dominio : "@" + dominio;

            List<User> utenti = userService.trovaUtentiPerDominioEmail(dominioCompleto);

            if (utenti.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(utenti);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            System.err.println("Errore durante ricerca per dominio " + dominio + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    // ==========================================
    // ENDPOINT DI MANUTENZIONE E AMMINISTRAZIONE
    // ==========================================

    /**
     * Aggiorna timestamp di tutti gli utenti
     *
     * Endpoint: POST /api/users/aggiorna-timestamp
     *
     * Operazione di manutenzione che aggiorna il campo ultimoAggiornamento
     * di tutti gli utenti nel sistema.
     *
     * @return ResponseEntity<Map<String, Object>> numero di utenti aggiornati
     */
    @PostMapping("/aggiorna-timestamp")
    public ResponseEntity<Map<String, Object>> aggiornaTimestampTuttiUtenti() {
        try {
            int utentiAggiornati = userService.aggiornaTimestampTuttiUtenti();

            Map<String, Object> risultato = new HashMap<>();
            risultato.put("utentiAggiornati", utentiAggiornati);
            risultato.put("operazione", "aggiorna-timestamp");
            risultato.put("timestamp", java.time.LocalDateTime.now().toString());

            return ResponseEntity.ok(risultato);

        } catch (Exception e) {
            System.err.println("Errore durante aggiornamento timestamp: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    /**
     * Elimina utenti senza età specificata
     *
     * Endpoint: DELETE /api/users/senza-eta
     *
     * ATTENZIONE: Operazione di pulizia che elimina permanentemente
     * tutti gli utenti che non hanno l'età specificata.
     *
     * @return ResponseEntity<Map<String, Object>> numero di utenti eliminati
     */
    @DeleteMapping("/senza-eta")
    public ResponseEntity<Map<String, Object>> eliminaUtentiSenzaEta() {
        try {
            int utentiEliminati = userService.pulisciUtentiSenzaEta();

            Map<String, Object> risultato = new HashMap<>();
            risultato.put("utentiEliminati", utentiEliminati);
            risultato.put("operazione", "pulizia-utenti-senza-eta");
            risultato.put("timestamp", java.time.LocalDateTime.now().toString());

            return ResponseEntity.ok(risultato);

        } catch (Exception e) {
            System.err.println("Errore durante eliminazione utenti senza età: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    // ==========================================
    // ENDPOINT DI BATCH OPERATIONS
    // ==========================================

    /**
     * Crea più utenti in una sola operazione
     *
     * Endpoint: POST /api/users/batch
     * Content-Type: application/json
     *
     * Esempio di richiesta:
     * POST /api/users/batch
     * [
     *   {
     *     "nome": "Mario",
     *     "cognome": "Rossi",
     *     "email": "mario.rossi@email.com",
     *     "eta": 30
     *   },
     *   {
     *     "nome": "Luigi",
     *     "cognome": "Verdi",
     *     "email": "luigi.verdi@email.com",
     *     "eta": 25
     *   }
     * ]
     *
     * @param utenti lista di utenti da creare
     * @return ResponseEntity<Map<String, Object>> risultato operazione batch
     */
    @PostMapping("/batch")
    public ResponseEntity<Map<String, Object>> creaUtentiBatch(
            @Valid @RequestBody List<User> utenti) {

        try {
            Map<String, Object> risultato = new HashMap<>();
            List<User> utentiCreati = new ArrayList<>();
            List<String> errori = new ArrayList<>();

            // Iteriamo attraverso ogni utente da creare
            for (int i = 0; i < utenti.size(); i++) {
                try {
                    User utente = utenti.get(i);
                    User nuovoUtente = userService.creaUtente(utente);
                    utentiCreati.add(nuovoUtente);
                } catch (Exception e) {
                    // Raccogliamo gli errori senza fermare l'elaborazione
                    errori.add("Utente " + (i + 1) + ": " + e.getMessage());
                }
            }

            // Prepariamo la risposta
            risultato.put("utentiCreati", utentiCreati.size());
            risultato.put("errori", errori.size());
            risultato.put("dettagliUtenti", utentiCreati);

            if (!errori.isEmpty()) {
                risultato.put("dettagliErrori", errori);
            }

            // Status code basato sui risultati
            if (utentiCreati.isEmpty()) {
                // Nessun utente creato - tutti gli errori
                return ResponseEntity.badRequest().body(risultato);
            } else if (errori.isEmpty()) {
                // Tutti gli utenti creati con successo
                return ResponseEntity.status(HttpStatus.CREATED).body(risultato);
            } else {
                // Creazione parziale - alcuni successi, alcuni errori
                return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT).body(risultato);
            }

        } catch (Exception e) {
            System.err.println("Errore durante creazione batch: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    // ==========================================
    // ENDPOINT DI EXPORT E REPORTING
    // ==========================================

    /**
     * Esporta tutti gli utenti in formato JSON semplificato
     *
     * Endpoint: GET /api/users/export
     *
     * Restituisce una versione semplificata di tutti gli utenti
     * utile per export o backup.
     *
     * @return ResponseEntity<List<Map<String, Object>>> utenti in formato semplificato
     */
    @GetMapping("/export")
    public ResponseEntity<List<Map<String, Object>>> esportaUtenti() {
        try {
            List<User> tuttiUtenti = userService.trovaTuttiGliUtenti();

            // Creiamo una versione semplificata per l'export
            List<Map<String, Object>> utentiSemplificati = tuttiUtenti.stream()
                    .map(user -> {
                        Map<String, Object> userMap = new HashMap<>();
                        userMap.put("id", user.getId());
                        userMap.put("nomeCompleto", user.getNome() + " " + user.getCognome());
                        userMap.put("email", user.getEmail());
                        userMap.put("eta", user.getEta());
                        userMap.put("dataCreazione", user.getDataCreazione());
                        return userMap;
                    })
                    .collect(java.util.stream.Collectors.toList());

            if (utentiSemplificati.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(utentiSemplificati);

        } catch (Exception e) {
            System.err.println("Errore durante export utenti: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    /**
     * Report dettagliato con statistiche avanzate
     *
     * Endpoint: GET /api/users/report
     *
     * Fornisce un report completo sugli utenti del sistema
     * con statistiche dettagliate e distribuzioni.
     *
     * @return ResponseEntity<Map<String, Object>> report completo
     */
    @GetMapping("/report")
    public ResponseEntity<Map<String, Object>> generaReportCompleto() {
        try {
            Map<String, Object> report = new HashMap<>();

            // Statistiche base
            report.put("totaleUtenti", userService.contaTuttiGliUtenti());
            report.put("utentiMaggiorenni", userService.contaUtentiMaggiorenni());

            // Lista tutti gli utenti per calcoli avanzati
            List<User> tuttiUtenti = userService.trovaTuttiGliUtenti();

            // Calcoli statistici avanzati
            if (!tuttiUtenti.isEmpty()) {
                // Età media
                double etaMedia = tuttiUtenti.stream()
                        .filter(u -> u.getEta() != null)
                        .mapToInt(User::getEta)
                        .average()
                        .orElse(0.0);
                report.put("etaMedia", Math.round(etaMedia * 100.0) / 100.0);

                // Età minima e massima
                tuttiUtenti.stream()
                        .filter(u -> u.getEta() != null)
                        .mapToInt(User::getEta)
                        .min()
                        .ifPresent(min -> report.put("etaMinima", min));

                tuttiUtenti.stream()
                        .filter(u -> u.getEta() != null)
                        .mapToInt(User::getEta)
                        .max()
                        .ifPresent(max -> report.put("etaMassima", max));

                // Distribuzione domini email
                Map<String, Long> distribuzioniDomini = tuttiUtenti.stream()
                        .collect(java.util.stream.Collectors.groupingBy(
                                user -> user.getEmail().substring(user.getEmail().indexOf("@")),
                                java.util.stream.Collectors.counting()
                        ));
                report.put("distribuzioniDominiEmail", distribuzioniDomini);

                // Utenti per mese di creazione
                Map<String, Long> utentiPerMese = tuttiUtenti.stream()
                        .collect(java.util.stream.Collectors.groupingBy(
                                user -> user.getDataCreazione().getMonth().toString(),
                                java.util.stream.Collectors.counting()
                        ));
                report.put("utentiPerMeseCreazione", utentiPerMese);
            }

            // Metadati del report
            report.put("dataGenerazione", java.time.LocalDateTime.now());
            report.put("tipoReport", "completo");
            report.put("versione", "1.0");

            return ResponseEntity.ok(report);

        } catch (Exception e) {
            System.err.println("Errore durante generazione report: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}