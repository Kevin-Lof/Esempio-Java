// Package per i servizi - contengono la logica di business
// I servizi orchestrano le operazioni e implementano le regole di business
package com.example.progetto_esempio.service;

// Import delle classi del nostro progetto
import com.example.progetto_esempio.entity.User;
import com.example.progetto_esempio.entity.User;
import com.example.progetto_esempio.repository.UserRepository;

// Import delle eccezioni Spring e Java
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Import per le collezioni e utilities Java
import java.util.List;
import java.util.Optional;

// Import per le eccezioni personalizzate
import java.util.NoSuchElementException;
import java.time.LocalDateTime;

/**
 * Servizio per la gestione degli utenti
 *
 * I servizi implementano la logica di business dell'applicazione.
 * Questo servizio fornisce operazioni di alto livello per gestire gli utenti,
 * incapsulando la logica di business e coordinando l'accesso ai dati.
 *
 * Separare la logica di business dai controller e dai repository permette:
 * - Riutilizzo della logica in più punti dell'applicazione
 * - Test più facili della logica di business
 * - Manutenzione e modifiche più semplici
 * - Rispetto del principio di Single Responsibility
 */
// @Service indica che questa classe è un servizio Spring
// Spring la registrerà automaticamente come bean nel contesto applicativo
@Service
// @Transactional a livello di classe rende tutti i metodi transazionali
// Se un metodo lancia un'eccezione, tutte le operazioni database vengono rollback
@Transactional
public class UserService {

    /**
     * Repository per l'accesso ai dati degli utenti
     *
     * Viene iniettato automaticamente da Spring tramite @Autowired.
     * Questo è il pattern Dependency Injection che permette di:
     * - Disaccoppiare il servizio dall'implementazione specifica del repository
     * - Facilitare i test (possiamo iniettare un mock)
     * - Gestire automaticamente il ciclo di vita delle dipendenze
     */
    @Autowired
    private UserRepository userRepository;

    // Nota: @Autowired può essere omesso se c'è un solo costruttore (Spring Boot 2.0+)
    // In alternativa si può usare l'iniezione via costruttore che è più testabile:
    // public UserService(UserRepository userRepository) {
    //     this.userRepository = userRepository;
    // }

    /**
     * Crea un nuovo utente nel sistema
     *
     * Questo metodo implementa la logica di business per la creazione di utenti:
     * 1. Valida che l'email non sia già in uso
     * 2. Salva l'utente nel database
     * 3. Restituisce l'utente salvato con ID generato
     *
     * @param user l'utente da creare (senza ID)
     * @return User l'utente salvato con ID generato
     * @throws IllegalArgumentException se l'email è già in uso
     */
    public User creaUtente(User user) {
        // Validazione business: verifica unicità email
        // existsByEmail è più efficiente di findByEmail per controlli di esistenza
        if (userRepository.existsByEmail(user.getEmail())) {
            // Lanciamo un'eccezione se l'email è già utilizzata
            // Questo interromperà la transazione e farà rollback di eventuali modifiche
            throw new IllegalArgumentException(
                    "Esiste già un utente con email: " + user.getEmail()
            );
        }

        // Validazione aggiuntiva: controllo età minima (regola di business)
        if (user.getEta() != null && user.getEta() < 18) {
            throw new IllegalArgumentException(
                    "L'età deve essere almeno 18 anni. Età fornita: " + user.getEta()
            );
        }

        // Salvataggio dell'utente
        // Il metodo save() di JpaRepository:
        // 1. Se l'ID è null, esegue INSERT (nuovo record)
        // 2. Se l'ID esiste, esegue UPDATE (modifica record esistente)
        // 3. Restituisce l'entità salvata con ID popolato
        User utenteSalvato = userRepository.save(user);

        // Log dell'operazione (in un'applicazione reale usereste un logger)
        System.out.println("Creato nuovo utente con ID: " + utenteSalvato.getId());

        return utenteSalvato;
    }

    /**
     * Trova un utente per ID
     *
     * Metodo di lettura semplice che delega al repository.
     * @Transactional(readOnly = true) ottimizza per operazioni di sola lettura.
     *
     * @param id l'ID dell'utente da cercare
     * @return Optional<User> che può contenere l'utente o essere vuoto
     */
    @Transactional(readOnly = true) // Ottimizzazione per operazioni di sola lettura
    public Optional<User> trovaUtentePerId(Long id) {
        // Validazione input: ID non può essere null o negativo
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID utente non valido: " + id);
        }

        // Delega al repository per il recupero
        // findById restituisce Optional per gestire il caso "non trovato"
        return userRepository.findById(id);
    }

    /**
     * Trova un utente per email
     *
     * Metodo utile per login o verifica esistenza utente.
     *
     * @param email l'email dell'utente da cercare
     * @return Optional<User> che può contenere l'utente o essere vuoto
     */
    @Transactional(readOnly = true)
    public Optional<User> trovaUtentePerEmail(String email) {
        // Validazione input: email non può essere null o vuota
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email non può essere vuota");
        }

        // Normalizzazione: convertiamo in lowercase per ricerca case-insensitive
        String emailNormalizzata = email.trim().toLowerCase();

        return userRepository.findByEmail(emailNormalizzata);
    }

    /**
     * Recupera tutti gli utenti del sistema
     *
     * Metodo per listare tutti gli utenti. In un'applicazione reale
     * implementereste la paginazione per evitare di caricare troppi dati.
     *
     * @return List<User> lista di tutti gli utenti
     */
    @Transactional(readOnly = true)
    public List<User> trovaTuttiGliUtenti() {
        // findAll() recupera tutti i record della tabella
        // In produzione dovreste usare findAll(Pageable) per la paginazione
        List<User> utenti = userRepository.findAll();

        System.out.println("Trovati " + utenti.size() + " utenti nel sistema");

        return utenti;
    }

    /**
     * Aggiorna un utente esistente
     *
     * Questo metodo implementa la logica di aggiornamento:
     * 1. Verifica che l'utente esista
     * 2. Valida che la nuova email non sia già in uso (se cambiata)
     * 3. Aggiorna i campi modificabili
     * 4. Salva le modifiche
     *
     * @param id l'ID dell'utente da aggiornare
     * @param nuoviDati i nuovi dati dell'utente
     * @return User l'utente aggiornato
     * @throws NoSuchElementException se l'utente non esiste
     */
    public User aggiornaUtente(Long id, User nuoviDati) {
        // Recuperiamo l'utente esistente
        // orElseThrow() lancia un'eccezione se l'Optional è vuoto
        User utenteEsistente = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Utente non trovato con ID: " + id
                ));

        // Validazione business: se l'email è cambiata, verifichiamo unicità
        if (!utenteEsistente.getEmail().equals(nuoviDati.getEmail())) {
            if (userRepository.existsByEmail(nuoviDati.getEmail())) {
                throw new IllegalArgumentException(
                        "Email già in uso: " + nuoviDati.getEmail()
                );
            }
        }

        // Validazione età (se specificata)
        if (nuoviDati.getEta() != null && nuoviDati.getEta() < 18) {
            throw new IllegalArgumentException(
                    "L'età deve essere almeno 18 anni"
            );
        }

        // Aggiorniamo i campi modificabili
        // Non aggiorniamo ID, dataCreazione (immutabili)
        // ultimoAggiornamento viene gestito automaticamente da @PreUpdate
        utenteEsistente.setNome(nuoviDati.getNome());
        utenteEsistente.setCognome(nuoviDati.getCognome());
        utenteEsistente.setEmail(nuoviDati.getEmail());
        utenteEsistente.setEta(nuoviDati.getEta());

        // Salvataggio delle modifiche
        User utenteAggiornato = userRepository.save(utenteEsistente);

        System.out.println("Aggiornato utente ID: " + id);

        return utenteAggiornato;
    }

    /**
     * Elimina un utente per ID
     *
     * Metodo che implementa la logica di eliminazione con controlli.
     *
     * @param id l'ID dell'utente da eliminare
     * @return boolean true se l'utente è stato eliminato, false se non esisteva
     */
    public boolean eliminaUtente(Long id) {
        // Validazione input
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID utente non valido: " + id);
        }

        // Verifichiamo che l'utente esista prima di eliminarlo
        if (!userRepository.existsById(id)) {
            System.out.println("Tentativo di eliminare utente inesistente: " + id);
            return false;
        }

        // Qui potremmo implementare logiche aggiuntive:
        // - Soft delete (flaggare come eliminato invece di cancellare)
        // - Controlli su dipendenze (l'utente ha ordini, commenti, etc?)
        // - Audit logging dell'eliminazione

        // Eliminazione fisica dal database
        userRepository.deleteById(id);

        System.out.println("Eliminato utente ID: " + id);

        return true;
    }

    // ==========================================
    // METODI DI RICERCA AVANZATA
    // ==========================================

    /**
     * Cerca utenti per nome o cognome (ricerca parziale)
     *
     * Utilizza il metodo custom del repository per ricerca flessibile.
     *
     * @param nome stringa da cercare in nome o cognome
     * @return List<User> utenti che corrispondono alla ricerca
     */
    @Transactional(readOnly = true)
    public List<User> cercaUtentiPerNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome di ricerca non può essere vuoto");
        }

        // Utilizziamo il metodo custom del repository
        return userRepository.findByNomeOrCognomeContaining(nome.trim());
    }

    /**
     * Trova utenti in una fascia di età
     *
     * @param etaMin età minima (inclusa)
     * @param etaMax età massima (inclusa)
     * @return List<User> utenti nella fascia di età
     */
    @Transactional(readOnly = true)
    public List<User> trovaUtentiPerFasciaEta(Integer etaMin, Integer etaMax) {
        if (etaMin == null || etaMax == null) {
            throw new IllegalArgumentException("Età minima e massima sono obbligatorie");
        }

        if (etaMin > etaMax) {
            throw new IllegalArgumentException("Età minima non può essere maggiore di quella massima");
        }

        return userRepository.findByEtaBetween(etaMin, etaMax);
    }

    /**
     * Trova utenti per dominio email (es: tutti gli utenti @gmail.com)
     *
     * @param dominio il dominio email da cercare (es: "@gmail.com")
     * @return List<User> utenti con quel dominio
     */
    @Transactional(readOnly = true)
    public List<User> trovaUtentiPerDominioEmail(String dominio) {
        if (dominio == null || dominio.trim().isEmpty()) {
            throw new IllegalArgumentException("Dominio non può essere vuoto");
        }

        // Assicuriamoci che inizi con @
        String dominioNormalizzato = dominio.startsWith("@") ?
                dominio : "@" + dominio;

        return userRepository.findByEmailEndingWith(dominioNormalizzato);
    }

    // ==========================================
    // METODI STATISTICI E DI BUSINESS
    // ==========================================

    /**
     * Conta il numero totale di utenti
     *
     * @return long numero totale di utenti
     */
    @Transactional(readOnly = true)
    public long contaTuttiGliUtenti() {
        return userRepository.count();
    }

    /**
     * Conta utenti maggiorenni (età > 18)
     *
     * @return long numero di utenti maggiorenni
     */
    @Transactional(readOnly = true)
    public long contaUtentiMaggiorenni() {
        return userRepository.countByEtaGreaterThan(18);
    }

    /**
     * Trova gli utenti più giovani del sistema
     *
     * @return List<User> lista degli utenti ordinata per età crescente
     */
    @Transactional(readOnly = true)
    public List<User> trovaUtentiPiuGiovani() {
        return userRepository.findUtentiPiuGiovani();
    }

    /**
     * Validazione email duplicata
     *
     * Metodo di utility per validare che un'email non sia già in uso.
     * Utile durante la creazione o l'aggiornamento di utenti.
     *
     * @param email l'email da validare
     * @param escludiId ID da escludere dal controllo (per aggiornamenti)
     * @return boolean true se l'email è disponibile
     */
    @Transactional(readOnly = true)
    public boolean emailDisponibile(String email, Long escludiId) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        Optional<User> utenteEsistente = userRepository.findByEmail(email.trim().toLowerCase());

        // Se non esiste nessun utente con quell'email, è disponibile
        if (utenteEsistente.isEmpty()) {
            return true;
        }

        // Se esiste ma è lo stesso utente che stiamo aggiornando, è OK
        if (escludiId != null && utenteEsistente.get().getId().equals(escludiId)) {
            return true;
        }

        // Altrimenti l'email è già in uso
        return false;
    }

    /**
     * Aggiorna il timestamp di ultimo aggiornamento per tutti gli utenti
     *
     * Esempio di operazione batch che utilizza query personalizzate.
     * Utile per operazioni di manutenzione o sincronizzazione.
     *
     * @return int numero di utenti aggiornati
     */
    public int aggiornaTimestampTuttiUtenti() {
        // Questo metodo utilizza la query @Modifying del repository
        return userRepository.aggiornaTimestampTuttiUtenti();
    }

    /**
     * Metodo per la pulizia dei dati - elimina utenti senza età
     *
     * Esempio di operazione di manutenzione del database.
     * In produzione dovreste implementare soft delete o archiviazione.
     *
     * @return int numero di utenti eliminati
     */
    public int pulisciUtentiSenzaEta() {
        // Operazione potenzialmente distruttiva - log dettagliato
        int utentiDaEliminare = (int) userRepository.count() -
                (int) userRepository.countByEtaGreaterThan(-1);

        System.out.println("Sto per eliminare " + utentiDaEliminare + " utenti senza età");

        int utentiEliminati = userRepository.eliminaUtentiSenzaEta();

        System.out.println("Eliminati " + utentiEliminati + " utenti senza età");

        return utentiEliminati;
    }
}