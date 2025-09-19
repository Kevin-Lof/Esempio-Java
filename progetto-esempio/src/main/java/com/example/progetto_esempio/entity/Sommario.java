package com.example.progetto_esempio.entity;

public class Sommario {
    /**
     * ============================================================================
     * CONCLUSIONE E RIEPILOGO FINALE
     * ============================================================================
     *
     * Questo progetto dimostra un'applicazione Spring Boot completa e funzionale
     * che implementa un sistema di gestione utenti con architettura enterprise.
     *
     * ✅ FUNZIONALITÀ IMPLEMENTATE:
     *
     * 1. API REST COMPLETE:
     *    - CRUD operations (Create, Read, Update, Delete)
     *    - Ricerca avanzata con parametri multipli
     *    - Operazioni batch per alta produttività
     *    - Export dati in formato JSON
     *    - Report statistici dettagliati
     *    - Health check per monitoraggio
     *    - Gestione errori robusta
     *
     * 2. PERSISTENZA DATI:
     *    - Mapping Object-Relational con JPA/Hibernate
     *    - Query automatiche derivate dai nomi metodi
     *    - Query personalizzate JPQL e SQL native
     *    - Validazione multi-livello (database + applicazione)
     *    - Gestione automatica timestamp
     *    - Transazioni ACID
     *
     * 3. ARCHITETTURA ENTERPRISE:
     *    - Separazione responsabilità in layer distinti
     *    - Dependency Injection per disaccoppiamento
     *    - Pattern Repository per astrazione dati
     *    - Service layer per logica business
     *    - Controller layer per gestione HTTP
     *
     * 4. QUALITÀ E TESTING:
     *    - Test unitari completi con MockMvc
     *    - Coverage scenari successo ed errore
     *    - Test edge cases e gestione eccezioni
     *    - Isolamento componenti con mock
     *    - Arrange-Act-Assert pattern
     *
     * 5. CONFIGURAZIONE E DEPLOYMENT:
     *    - Configurazione esternalizzata e profilata
     *    - Logging configurabile per debug
     *    - Server embedded per deployment semplificato
     *    - JAR eseguibile self-contained
     *
     * ============================================================================
     * ENDPOINT API COMPLETI DISPONIBILI
     * ============================================================================
     *
     * BASE URL: http://localhost:8081/api/users
     *
     * 📋 OPERAZIONI CRUD BASE:
     *
     * POST   /api/users
     *        Crea nuovo utente
     *        Body: {"nome":"Mario","cognome":"Rossi","email":"mario@test.com","eta":30}
     *        Response: 201 Created con utente + ID generato
     *
     * GET    /api/users
     *        Lista tutti gli utenti
     *        Response: 200 OK con array JSON utenti
     *
     * GET    /api/users/{id}
     *        Recupera utente specifico per ID
     *        Example: GET /api/users/1
     *        Response: 200 OK con utente o 404 Not Found
     *
     * PUT    /api/users/{id}
     *        Aggiorna utente esistente
     *        Body: dati utente completi
     *        Response: 200 OK con utente aggiornato
     *
     * DELETE /api/users/{id}
     *        Elimina utente per ID
     *        Response: 204 No Content o 404 Not Found
     *
     * 🔍 OPERAZIONI DI RICERCA:
     *
     * GET    /api/users/email/{email}
     *        Cerca utente per email
     *        Example: GET /api/users/email/mario@test.com
     *
     * GET    /api/users/cerca?nome=Mario&etaMin=20&etaMax=40
     *        Ricerca avanzata con parametri multipli
     *        Parametri: nome, etaMin, etaMax (tutti opzionali)
     *
     * GET    /api/users/giovani
     *        Lista utenti ordinati per età crescente
     *
     * GET    /api/users/dominio/{dominio}
     *        Trova utenti per dominio email
     *        Example: GET /api/users/dominio/gmail.com
     *
     * 📊 OPERAZIONI STATISTICHE E REPORT:
     *
     * GET    /api/users/statistiche
     *        Statistiche base: totale, maggiorenni, età media
     *
     * GET    /api/users/report
     *        Report completo con statistiche avanzate
     *        Include: distribuzioni domini, utenti per mese, min/max età
     *
     * GET    /api/users/export
     *        Export tutti utenti in formato semplificato
     *
     * ⚡ OPERAZIONI BATCH E MANUTENZIONE:
     *
     * POST   /api/users/batch
     *        Crea multipli utenti in una operazione
     *        Body: array di utenti JSON
     *        Response: report dettagliato successi/errori
     *
     * POST   /api/users/aggiorna-timestamp
     *        Aggiorna timestamp tutti gli utenti (manutenzione)
     *
     * DELETE /api/users/senza-eta
     *        Rimuove utenti senza età specificata (pulizia)
     *
     * 🏥 MONITORING E UTILITÀ:
     *
     * GET    /api/users/health
     *        Health check stato API
     *
     * GET    /api/users/disponibilita-email?email=test@test.com&escludiId=1
     *        Verifica disponibilità email (utile per validazioni frontend)
     *
     * ============================================================================
     * TECNOLOGIE UTILIZZATE E MOTIVAZIONI
     * ============================================================================
     *
     * 🚀 SPRING BOOT 3.2.0:
     * Perché: Framework enterprise Java più maturo e diffuso
     * - Auto-configuration riduce boilerplate
     * - Ecosistema completo di librerie integrate
     * - Deployment semplificato con server embedded
     * - Comunità attiva e documentazione eccellente
     *
     * ☕ JAVA 17 LTS:
     * Perché: Versione moderna, stabile e supportata a lungo termine
     * - Performance migliorate rispetto a versioni precedenti
     * - Nuove funzionalità linguaggio (records, pattern matching)
     * - Sicurezza migliorata
     * - Supporto vendor garantito fino al 2029
     *
     * 🗄️ SPRING DATA JPA + HIBERNATE:
     * Perché: Standard de-facto per persistenza in Java
     * - ORM maturo e performante
     * - Query automatiche da nomi metodi
     * - Gestione trasparente transazioni
     * - Portabilità tra database diversi
     * - Cache integrata e ottimizzazioni
     *
     * 💾 H2 DATABASE:
     * Perché: Ideale per sviluppo, test e prototipi
     * - Zero configuration setup
     * - Console web integrata
     * - Compatibile con SQL standard
     * - Perfetto per ambienti di sviluppo
     * - Facilmente sostituibile con PostgreSQL/MySQL in produzione
     *
     * 🌐 SPRING MVC + REST:
     * Perché: Standard per API REST in Java
     * - Annotazioni intuitive per mapping HTTP
     * - Serializzazione JSON automatica
     * - Validazione integrata
     * - Gestione errori strutturata
     * - Support per Content Negotiation
     *
     * 📦 MAVEN:
     * Perché: Build tool maturo e standardizzato
     * - Gestione dipendenze dichiarativa
     * - Lifecycle build ben definito
     * - Plugin ecosystem ricchissimo
     * - Integrazione IDE universale
     * - Repository central per librerie
     *
     * 🧪 JUNIT 5 + MOCKITO:
     * Perché: Standard per testing in Java
     * - Sintassi moderna e espressiva
     * - Mocking potente per isolamento test
     * - Integrazione Spring Boot ottimale
     * - Report coverage dettagliati
     * - Parallel execution per performance
     *
     * ============================================================================
     * PATTERN E PRINCIPI ARCHITETTURALI
     * ============================================================================
     *
     * 🏗️ LAYERED ARCHITECTURE:
     *
     * Controller Layer (Presentation):
     * - Responsabilità: gestione HTTP, serializzazione, validazione input
     * - Tecnologie: Spring MVC, Jackson, Bean Validation
     * - Principio: thin layer, nessuna logica business
     *
     * Service Layer (Business Logic):
     * - Responsabilità: regole business, orchestrazione, transazioni
     * - Tecnologie: Spring Service, Spring Transaction
     * - Principio: dove vive la logica applicativa
     *
     * Repository Layer (Data Access):
     * - Responsabilità: persistenza, query database
     * - Tecnologie: Spring Data JPA, Hibernate
     * - Principio: astrazione accesso dati
     *
     * Entity Layer (Domain Model):
     * - Responsabilità: modello dei dati, validazioni, mapping
     * - Tecnologie: JPA annotations, Bean Validation
     * - Principio: rappresentazione domain objects
     *
     * 🎯 DESIGN PATTERNS APPLICATI:
     *
     * 1. REPOSITORY PATTERN:
     *    - Astrazione per accesso ai dati
     *    - Interfaccia comune per operazioni CRUD
     *    - Implementazione automatica Spring Data
     *    - Testabilità con mock
     *
     * 2. DEPENDENCY INJECTION:
     *    - Inversione controllo delle dipendenze
     *    - Disaccoppiamento tra componenti
     *    - Configurazione centralizzata
     *    - Facilita testing e mocking
     *
     * 3. DATA TRANSFER OBJECT (DTO):
     *    - Entità User funge anche da DTO per API
     *    - Separazione rappresentazione interna/esterna
     *    - In progetti complessi si usano DTO dedicati
     *
     * 4. TEMPLATE METHOD:
     *    - SpringApplication.run() implementa template avvio
     *    - Auto-configuration segue template pattern
     *    - Estensibilità tramite callback e configuration
     *
     * 5. OBSERVER PATTERN:
     *    - Eventi Spring per notifiche inter-componenti
     *    - Callback JPA (@PrePersist, @PreUpdate)
     *    - Loose coupling tra componenti
     *
     * ⚖️ PRINCIPI SOLID IMPLEMENTATI:
     *
     * S - Single Responsibility Principle:
     * ✅ Controller: solo gestione HTTP
     * ✅ Service: solo logica business
     * ✅ Repository: solo accesso dati
     * ✅ Entity: solo modellazione dati
     *
     * O - Open/Closed Principle:
     * ✅ Interfacce aperte per estensione
     * ✅ Implementazioni chiuse per modifiche
     * ✅ Nuove funzionalità via nuovi Service/Controller
     *
     * L - Liskov Substitution Principle:
     * ✅ Repository sostituibile con implementazioni diverse
     * ✅ Service layer sostituibile mantenendo contratti
     *
     * I - Interface Segregation Principle:
     * ✅ Interfacce specifiche per ogni responsabilità
     * ✅ Client dipendono solo da ciò che usano
     *
     * D - Dependency Inversion Principle:
     * ✅ Controller dipende da Service (astrazione)
     * ✅ Service dipende da Repository (interfaccia)
     * ✅ Moduli high-level non dipendono da dettagli
     *
     * ============================================================================
     * BEST PRACTICES IMPLEMENTATE
     * ============================================================================
     *
     * 📝 CLEAN CODE:
     * ✅ Naming conventions significative e consistenti
     * ✅ Metodi piccoli e focalizzati su single responsibility
     * ✅ Commenti dettagliati per educational purpose
     * ✅ Gestione esplicita delle eccezioni
     * ✅ Eliminazione code duplication
     *
     * 🔒 SICUREZZA:
     * ✅ Validazione input server-side multi-livello
     * ✅ SQL injection prevention tramite JPA
     * ✅ CORS configurato per richieste cross-domain
     * ✅ Configurazione database sicura per sviluppo
     * ⚠️ TODO: autenticazione JWT, authorization, rate limiting
     *
     * 📊 PERFORMANCE:
     * ✅ Query ottimizzate con indici automatici JPA
     * ✅ Transazioni appropriate per consistenza
     * ✅ Connection pooling gestito da Spring Boot
     * ✅ JSON serialization ottimizzata con Jackson
     * ⚠️ TODO: caching Redis, pagination, lazy loading
     *
     * 🧪 TESTING:
     * ✅ Unit tests per ogni componente critico
     * ✅ Integration tests con MockMvc
     * ✅ Mocking delle dipendenze per isolamento
     * ✅ Coverage scenari edge case ed errori
     * ✅ Arrange-Act-Assert pattern consistente
     *
     * 📋 DOCUMENTATION:
     * ✅ JavaDoc completo per ogni classe e metodo
     * ✅ Commenti inline per logiche complesse
     * ✅ README con istruzioni setup e deploy
     * ✅ Esempi API request/response
     * ⚠️ TODO: OpenAPI/Swagger documentation
     *
     * ⚙️ CONFIGURATION:
     * ✅ Configurazione esternalizzata in properties
     * ✅ Profili per ambienti diversi (dev, test, prod)
     * ✅ Logging configurabile per troubleshooting
     * ✅ Graceful shutdown per deployment safe
     * ✅ Health checks per monitoring
     *
     * ============================================================================
     * COMANDI OPERATIVI E DEPLOYMENT
     * ============================================================================
     *
     * 🛠️ SVILUPPO LOCALE:
     *
     * # Compilazione e test
     * mvn clean compile test
     *
     * # Avvio applicazione sviluppo (con hot reload)
     * mvn spring-boot:run
     *
     * # Packaging JAR eseguibile
     * mvn clean package
     *
     * # Esecuzione da JAR
     * java -jar target/lezione-spring-boot-1.0.0.jar
     *
     * # Avvio con profilo specifico
     * java -jar target/lezione-spring-boot-1.0.0.jar --spring.profiles.active=prod
     *
     * # Override configurazioni via comando
     * java -jar app.jar --server.port=9090 --spring.datasource.url=jdbc:h2:file:./data
     *
     * 🌍 ACCESSO SERVIZI:
     *
     * # Applicazione principale
     * http://localhost:8081
     *
     * # Console database H2
     * http://localhost:8081/h2-console
     * JDBC URL: jdbc:h2:mem:testdb
     * Username: sa
     * Password: (vuoto)
     *
     * # Health check
     * curl http://localhost:8081/api/users/health
     *
     * # Test API con curl
     * curl -X GET http://localhost:8081/api/users
     * curl -X POST http://localhost:8081/api/users \
     *      -H "Content-Type: application/json" \
     *      -d '{"nome":"Mario","cognome":"Rossi","email":"mario@test.com","eta":30}'
     *
     * 📦 DOCKER DEPLOYMENT (estensione futura):
     *
     * # Dockerfile esempio
     * FROM openjdk:17-jre-slim
     * COPY target/lezione-spring-boot-1.0.0.jar app.jar
     * EXPOSE 8081
     * ENTRYPOINT ["java","-jar","/app.jar"]
     *
     * # Build e run container
     * docker build -t lezione-spring-boot .
     * docker run -p 8081:8081 lezione-spring-boot
     *
     * ============================================================================
     * ROADMAP E POSSIBILI ESTENSIONI
     * ============================================================================
     *
     * 🔐 SICUREZZA AVANZATA:
     * - Autenticazione JWT con Spring Security
     * - Autorizzazione role-based (USER, ADMIN, MODERATOR)
     * - Rate limiting per prevenire abuse
     * - Audit logging per compliance
     * - Password hashing con BCrypt
     * - OAuth2 integration (Google, GitHub)
     *
     * 📄 PAGINAZIONE E FILTERING:
     * - Paginazione risultati con Spring Data/**
     * ============================================================================
     * SOMMARIO COMPLETO DEL PROGETTO SPRING BOOT
     * Progetto di esempio per lezione Java Spring Boot
     * ============================================================================
     *
     * Questo documento contiene una spiegazione completa di tutto ciò che abbiamo
     * creato nel progetto Spring Boot per la gestione degli utenti.
     *
     * OBIETTIVO DEL PROGETTO:
     * Creare un'applicazione web REST per gestire utenti con operazioni CRUD
     * (Create, Read, Update, Delete) utilizzando Spring Boot, JPA/Hibernate e H2.
     */

// ============================================================================
// 1. STRUTTURA DEL PROGETTO
// ============================================================================

/**
 * La struttura del progetto segue le convenzioni Maven e Spring Boot:
 *
 * lezione-spring-boot/
 * ├── pom.xml                           # Configurazione Maven e dipendenze
 * ├── src/
 * │   ├── main/
 * │   │   ├── java/
 * │   │   │   └── com/esempio/lezione/
 * │   │   │       ├── LezioneSpringBootApplication.java  # Classe main
 * │   │   │       ├── entity/
 * │   │   │       │   └── User.java                      # Entità JPA
 * │   │   │       ├── repository/
 * │   │   │       │   └── UserRepository.java            # Repository/DAO
 * │   │   │       ├── service/
 * │   │   │       │   └── UserService.java               # Logica business
 * │   │   │       └── controller/
 * │   │   │           └── UserController.java            # Controller REST
 * │   │   └── resources/
 * │   │       └── application.properties                 # Configurazioni
 * │   └── test/
 * │       └── java/
 * │           └── com/esempio/lezione/
 * │               └── controller/
 * │                   └── UserControllerTest.java        # Test unitari
 *
 * Questa struttura rispetta il principio di "separazione delle responsabilità":
 * - Entity: modelli di dati che rappresentano le tabelle del database
 * - Repository: interfacce per l'accesso ai dati (Data Access Object)
 * - Service: logica di business dell'applicazione
 * - Controller: gestione delle richieste HTTP e risposte REST
 */

// ============================================================================
// 2. DIPENDENZE E CONFIGURAZIONE MAVEN (pom.xml)
// ============================================================================

/**
 * Il file pom.xml definisce le dipendenze del progetto:
 *
 * DIPENDENZE PRINCIPALI:
 *
 * 1. spring-boot-starter-parent (3.2.0)
 *    - Parent project che fornisce gestione delle versioni
 *    - Configurazioni predefinite per Spring Boot
 *    - Plugin e profili comuni
 *
 * 2. spring-boot-starter-web
 *    - Include Spring MVC per API REST
 *    - Server Tomcat embedded
 *    - Jackson per serializzazione JSON
 *    - Validazioni automatiche
 *
 * 3. spring-boot-starter-data-jpa
 *    - Spring Data JPA per persistenza
 *    - Hibernate come ORM (Object-Relational Mapping)
 *    - Gestione automatica delle transazioni
 *    - Repository pattern implementato automaticamente
 *
 * 4. h2 (database)
 *    - Database in-memory per sviluppo e test
 *    - Non richiede installazione separata
 *    - Console web per visualizzazione dati
 *
 * 5. spring-boot-starter-validation
 *    - Hibernate Validator per validazioni
 *    - Annotazioni come @NotNull, @Email, @Size
 *
 * 6. spring-boot-starter-test
 *    - JUnit 5 per test unitari
 *    - Mockito per mock objects
 *    - Spring Test per test di integrazione
 *
 * PERCHÉ QUESTE DIPENDENZE:
 * - Starter dependencies: includono tutto il necessario per una funzionalità
 * - Versioni compatibili gestite automaticamente
 * - Configurazione automatica (auto-configuration) di Spring Boot
 */

// ============================================================================
// 3. CLASSE PRINCIPALE (LezioneSpringBootApplication.java)
// ============================================================================

/**
 * La classe principale è il punto di ingresso dell'applicazione:
 *
 * @SpringBootApplication:
 * - Combina @Configuration, @EnableAutoConfiguration, @ComponentScan
 * - @Configuration: indica che la classe contiene bean Spring
 * - @EnableAutoConfiguration: abilita configurazione automatica di Spring Boot
 * - @ComponentScan: cerca automaticamente componenti Spring nel package
 *
 * SpringApplication.run():
 * - Crea il contesto Spring (ApplicationContext)
 * - Registra tutti i bean trovati
 * - Avvia il server web embedded (Tomcat)
 * - Configura automaticamente DataSource, JPA, etc.
 * - Rende l'applicazione pronta per richieste HTTP
 *
 * COSA SUCCEDE ALL'AVVIO:
 * 1. Spring Boot legge il classpath e le dipendenze
 * 2. Configura automaticamente componenti (database, web server, etc.)
 * 3. Scansiona i package per trovare componenti (@Controller, @Service, etc.)
 * 4. Crea le tabelle del database basandosi sulle entità JPA
 * 5. Avvia Tomcat sulla porta configurata (default 8080)
 * 6. L'applicazione è pronta a ricevere richieste HTTP
 */

// ============================================================================
// 4. ENTITÀ JPA (User.java)
// ============================================================================

/**
 * L'entità User rappresenta la tabella 'users' nel database:
 *
 * ANNOTAZIONI JPA:
 *
 * @Entity:
 * - Marca la classe come entità JPA
 * - Hibernate creerà automaticamente la tabella corrispondente
 *
 * @Table(name = "users"):
 * - Specifica il nome della tabella nel database
 * - Se omessa, usa il nome della classe
 *
 * @Id e @GeneratedValue:
 * - @Id marca il campo come chiave primaria
 * - @GeneratedValue(strategy = IDENTITY) usa auto-increment del database
 *
 * @Column:
 * - Configura le proprietà della colonna (nullable, length, unique)
 * - nullable = false: vincolo NOT NULL
 * - unique = true: vincolo UNIQUE
 * - length = 50: limita VARCHAR a 50 caratteri
 *
 * ANNOTAZIONI DI VALIDAZIONE:
 *
 * @NotBlank:
 * - Campo obbligatorio, non può essere null, vuoto o solo spazi
 * - Validazione lato applicazione prima del salvataggio
 *
 * @Email:
 * - Valida formato email con espressioni regolari
 * - Controlla pattern come user@domain.com
 *
 * @Size(min, max):
 * - Valida lunghezza stringhe
 * - min = 2: minimo 2 caratteri
 * - max = 50: massimo 50 caratteri
 *
 * @Min e @Max:
 * - Validazione valori numerici
 * - @Min(18): età minima 18 anni
 * - @Max(120): età massima 120 anni
 *
 * CALLBACK METHODS:
 *
 * @PrePersist:
 * - Metodo chiamato prima di INSERT
 * - Setta automaticamente dataCreazione e ultimoAggiornamento
 *
 * @PreUpdate:
 * - Metodo chiamato prima di UPDATE
 * - Aggiorna automaticamente ultimoAggiornamento
 *
 * PERCHÉ QUESTA STRUTTURA:
 * - Separazione tra struttura database e validazione business
 * - Gestione automatica timestamp
 * - Validazione sia a livello database che applicazione
 * - Metodi equals/hashCode per confronti e collezioni
 * - toString per debug e logging
 */

// ============================================================================
// 5. REPOSITORY (UserRepository.java)
// ============================================================================

/**
 * Il repository gestisce l'accesso ai dati:
 *
 * ESTENSIONE DI JpaRepository<User, Long>:
 * - User: tipo dell'entità gestita
 * - Long: tipo della chiave primaria
 * - Fornisce automaticamente metodi CRUD:
 *   * save(entity): salva o aggiorna
 *   * findById(id): cerca per ID
 *   * findAll(): recupera tutte le entità
 *   * deleteById(id): elimina per ID
 *   * count(): conta le entità
 *   * existsById(id): verifica esistenza
 *
 * QUERY METHODS (derivate dal nome):
 * Spring Data JPA genera automaticamente query SQL basandosi sul nome del metodo:
 *
 * - findByEmail(String email) → SELECT * FROM users WHERE email = ?
 * - findByNome(String nome) → SELECT * FROM users WHERE nome = ?
 * - findByNomeAndCognome → WHERE nome = ? AND cognome = ?
 * - findByEtaGreaterThan → WHERE eta > ?
 * - findByEtaBetween → WHERE eta BETWEEN ? AND ?
 * - findByNomeContainingIgnoreCase → WHERE LOWER(nome) LIKE LOWER(?)
 * - existsByEmail → SELECT COUNT(*) > 0 FROM users WHERE email = ?
 * - countByEtaGreaterThan → SELECT COUNT(*) FROM users WHERE eta > ?
 *
 * QUERY PERSONALIZZATE CON @Query:
 * Per query complesse si usa JPQL (Java Persistence Query Language):
 *
 * - JPQL lavora con entità Java invece che tabelle SQL
 * - Sintassi simile a SQL ma object-oriented
 * - Parametri nominati con :nomeParametro
 * - Funzioni come LOWER(), CONCAT(), CURRENT_TIMESTAMP
 *
 * QUERY SQL NATIVE:
 * Per query molto complesse si può usare SQL puro:
 * - nativeQuery = true nell'annotazione @Query
 * - Utile per statistiche, aggregazioni complesse
 * - Meno portabile tra database diversi
 *
 * @Modifying:
 * - Necessaria per query UPDATE/DELETE
 * - Indica che la query modifica dati
 * - Deve essere usata con @Transactional
 *
 * VANTAGGI DEL REPOSITORY PATTERN:
 * - Astrazione dell'accesso ai dati
 * - Query generate automaticamente
 * - Type safety a compile time
 * - Facilità di test con mock
 * - Separazione tra logica business e accesso dati
 */

// ============================================================================
// 6. SERVIZIO (UserService.java)
// ============================================================================

/**
 * Il servizio contiene la logica di business:
 *
 * @Service:
 * - Marca la classe come servizio Spring
 * - Registrata automaticamente come bean
 * - Iniettabile in altri componenti
 *
 * @Transactional:
 * - Gestione automatica delle transazioni database
 * - Se un metodo lancia eccezione, rollback automatico
 * - readOnly = true per ottimizzazioni su operazioni di lettura
 *
 * DEPENDENCY INJECTION:
 * @Autowired inietta automaticamente UserRepository:
 * - Spring gestisce il ciclo di vita delle dipendenze
 * - Disaccoppiamento tra servizio e implementazione repository
 * - Facilita test unitari con mock
 *
 * LOGICA DI BUSINESS:
 * Il servizio implementa regole business come:
 * - Validazione unicità email
 * - Controllo età minima
 * - Normalizzazione dati (email lowercase)
 * - Gestione errori e eccezioni
 * - Operazioni composite (es: controlli + salvataggio)
 *
 * GESTIONE ECCEZIONI:
 * - IllegalArgumentException per errori di validazione
 * - NoSuchElementException per entità non trovate
 * - Eccezioni specifiche per diversi tipi di errore
 *
 * METODI STATISTICI:
 * - Incapsulano logica di calcolo (età media, conteggi)
 * - Riutilizzabili in più punti dell'applicazione
 * - Possono combinare più chiamate al repository
 *
 * PERCHÉ IL LAYER SERVICE:
 * - Separazione responsabilità: controller gestisce HTTP, service gestisce business
 * - Riutilizzo logica in più controller o componenti
 * - Test più semplici della logica isolata
 * - Transazioni gestite correttamente
 * - Punto centrale per regole di business
 */

// ============================================================================
// 7. CONTROLLER REST (UserController.java)
// ============================================================================

/**
 * Il controller gestisce le richieste HTTP e le API REST:
 *
 * @RestController:
 * - Combina @Controller e @ResponseBody
 * - Tutti i metodi restituiscono dati (JSON) invece che view
 * - Serializzazione/deserializzazione automatica via Jackson
 *
 * @RequestMapping("/api/users"):
 * - Path base per tutte le API del controller
 * - Tutte le URL iniziano con /api/users
 * - Organizzazione RESTful delle API
 *
 * @CrossOrigin:
 * - Permette richieste da domini diversi (CORS)
 * - Necessario per frontend su domini/porte differenti
 * - In produzione specificare domini consentiti
 *
 * MAPPING HTTP:
 *
 * @PostMapping:
 * - Gestisce richieste HTTP POST per creazione risorse
 * - POST /api/users per creare nuovo utente
 * - @RequestBody deserializza JSON in oggetto Java
 * - @Valid attiva validazione automatica
 *
 * @GetMapping:
 * - Gestisce richieste HTTP GET per lettura risorse
 * - GET /api/users per lista completa
 * - GET /api/users/{id} per utente specifico
 * - @PathVariable estrae parametri da URL
 * - @RequestParam estrae parametri da query string
 *
 * @PutMapping:
 * - Gestisce richieste HTTP PUT per aggiornamento completo
 * - PUT /api/users/{id} aggiorna utente esistente
 * - Sostituisce completamente la risorsa
 *
 * @DeleteMapping:
 * - Gestisce richieste HTTP DELETE per eliminazione
 * - DELETE /api/users/{id} elimina utente
 *
 * RESPONSEENTITY:
 * Permette controllo completo della risposta HTTP:
 * - Status code (200 OK, 201 Created, 404 Not Found, etc.)
 * - Headers personalizzati
 * - Corpo della risposta
 * - Gestione errori appropriata
 *
 * CODICI DI STATO HTTP:
 * - 200 OK: operazione riuscita con dati
 * - 201 Created: risorsa creata con successo
 * - 204 No Content: operazione riuscita senza dati da restituire
 * - 400 Bad Request: errori di validazione o dati non validi
 * - 404 Not Found: risorsa non trovata
 * - 500 Internal Server Error: errori interni del server
 *
 * GESTIONE ERRORI:
 * - Try-catch per gestire eccezioni specifiche
 * - Mapping eccezioni su codici HTTP appropriati
 * - In produzione: @ControllerAdvice per gestione centralizzata
 *
 * API REST DESIGN:
 * - Convenzioni RESTful per URL e metodi HTTP
 * - Endpoint intuitivi e prevedibili
 * - Risposte consistenti con JSON
 * - Parametri di ricerca via query string
 * - Path variables per identificatori
 */

// ============================================================================
// 8. CONFIGURAZIONE (application.properties)
// ============================================================================

/**
 * Il file application.properties configura l'applicazione:
 *
 * CONFIGURAZIONE SERVER:
 * - server.port=8081: porta del server web
 * - server.shutdown=graceful: shutdown elegante
 *
 * CONFIGURAZIONE DATABASE H2:
 * - spring.datasource.url=jdbc:h2:mem:testdb: database in memoria
 * - spring.datasource.username/password: credenziali database
 * - spring.h2.console.enabled=true: abilita console web H2
 *
 * CONFIGURAZIONE JPA/HIBERNATE:
 * - spring.jpa.hibernate.ddl-auto=create-drop: ricrea tabelle a ogni avvio
 * - spring.jpa.show-sql=true: mostra query SQL nei log
 * - spring.jpa.properties.hibernate.format_sql=true: formatta SQL
 *
 * CONFIGURAZIONE LOGGING:
 * - logging.level.root=INFO: livello log globale
 * - logging.level.com.esempio.lezione=DEBUG: log dettagliati per il nostro codice
 * - logging.level.org.hibernate.SQL=DEBUG: mostra query SQL
 *
 * CONFIGURAZIONE JACKSON (JSON):
 * - spring.jackson.date-format: formato date nelle risposte JSON
 * - spring.jackson.serialization.indent-output=true: JSON indentato
 *
 * CONFIGURAZIONI PERSONALIZZATE:
 * - app.eta-minima=18: configurazione business personalizzata
 * - spring.profiles.active=dev: profilo attivo
 *
 * VANTAGGI CONFIGURAZIONE ESTERNA:
 * - Modifiche senza ricompilazione
 * - Configurazioni diverse per ambienti (dev, test, prod)
 * - Override via variabili ambiente o argomenti comando
 * - Gestione centralizzata di tutte le impostazioni
 */

// ============================================================================
// 9. TEST UNITARI (UserControllerTest.java)
// ============================================================================

/**
 * I test verificano il corretto funzionamento del controller:
 *
 * @WebMvcTest(UserController.class):
 * - Carica solo il contesto necessario per testare il controller
 * - Più veloce di @SpringBootTest
 * - Include MockMvc per simulare richieste HTTP
 *
 * @MockBean:
 * - Crea mock di UserService
 * - Permette test isolato del controller
 * - Configurable per simulare diversi scenari
 *
 * MockMvc:
 * - Simula richieste HTTP senza avviare server reale
 * - Testa mapping URL, serializzazione JSON, validazioni
 * - Verifica status code e contenuto risposte
 *
 * STRUTTURA TEST:
 *
 * @BeforeEach:
 * - Inizializza dati comuni per ogni test
 * - Reset stato prima di ogni test
 *
 * Arrange-Act-Assert pattern:
 * - Arrange: prepara dati e mock behavior
 * - Act: esegue operazione da testare
 * - Assert: verifica risultati attesi
 *
 * TIPI DI TEST:
 * - Test successo: verificano funzionamento corretto
 * - Test errori: verificano gestione eccezioni
 * - Test validazione: verificano controlli dati input
 * - Test edge cases: verificano casi limite
 *
 * VERIFICATIONS:
 * - Status code HTTP corretto
 * - Content-Type appropriato
 * - Struttura JSON risposta
 * - Valori specifici nei campi
 * - Chiamate corrette ai servizi
 *
 * VANTAGGI TEST UNITARI:
 * - Rilevano regressioni rapidamente
 * - Documentano comportamento atteso
 * - Facilitano refactoring sicuro
 * - Aumentano confidenza nel codice
 * - Feedback rapido durante sviluppo
 */

// ============================================================================
// 10. FLUSSO COMPLETO DI UNA RICHIESTA
// ============================================================================

/**
 * Ecco cosa succede quando un client fa una richiesta POST per creare utente:
 *
 * 1. RICHIESTA HTTP:
 *    POST /api/users
 *    Content-Type: application/json
 *    {
 *      "nome": "Mario",
 *      "cognome": "Rossi",
 *      "email": "mario.rossi@email.com",
 *      "eta": 30
 *    }
 *
 * 2. TOMCAT EMBEDDED:
 *    - Riceve la richiesta HTTP sulla porta 8081
 *    - Parsing headers e body della richiesta
 *
 * 3. SPRING MVC DISPATCHER:
 *    - Analizza URL /api/users e metodo POST
 *    - Trova il controller UserController
 *    - Identifica metodo creaUtente()
 *
 * 4. DESERIALIZZAZIONE JSON:
 *    - Jackson converte JSON in oggetto User
 *    - Popola automaticamente i campi dell'entità
 *
 * 5. VALIDAZIONE AUTOMATICA:
 *    - @Valid attiva Hibernate Validator
 *    - Controlla @NotBlank, @Email, @Size su campi User
 *    - Se validazione fallisce, restituisce 400 Bad Request
 *
 * 6. CONTROLLER:
 *    - UserController.creaUtente() riceve oggetto User validato
 *    - Gestisce try-catch per eccezioni
 *    - Chiama userService.creaUtente(user)
 *
 * 7. SERVICE (LOGICA BUSINESS):
 *    - UserService.creaUtente() riceve l'utente
 *    - Controlla unicità email via userRepository.existsByEmail()
 *    - Valida età minima (regola business)
 *    - Se tutto OK, chiama userRepository.save(user)
 *
 * 8. REPOSITORY:
 *    - UserRepository.save() delega a JPA/Hibernate
 *    - Spring Data JPA genera automaticamente query SQL
 *
 * 9. HIBERNATE/JPA:
 *    - @PrePersist setta dataCreazione e ultimoAggiornamento
 *    - Genera SQL: INSERT INTO users (nome, cognome, email, eta, data_creazione, ultimo_aggiornamento) VALUES (?, ?, ?, ?, ?, ?)
 *    - Esegue query sul database H2
 *
 * 10. DATABASE H2:
 *     - Esegue INSERT nella tabella users
 *     - Genera automaticamente ID (auto-increment)
 *     - Restituisce righe affected e ID generato
 *
 * 11. RITORNO DAL DATABASE:
 *     - Hibernate popola User con ID generato
 *     - UserRepository restituisce User completo al service
 *     - UserService restituisce User al controller
 *
 * 12. CONTROLLER RISPOSTA:
 *     - UserController crea ResponseEntity
 *     - Status 201 Created
 *     - Body con User completo (incluso ID)
 *
 * 13. SERIALIZZAZIONE JSON:
 *     - Jackson converte User in JSON
 *     - Applica formato date configurato
 *     - Gestisce null values e formatting
 *
 * 14. RISPOSTA HTTP:
 *     HTTP/1.1 201 Created
 *     Content-Type: application/json
 *     {
 *       "id": 1,
 *       "nome": "Mario",
 *       "cognome": "Rossi",
 *       "email": "mario.rossi@email.com",
 *       "eta": 30,
 *       "dataCreazione": "2024-01-15T10:30:00",
 *       "ultimoAggiornamento": "2024-01-15T10:30:00"
 *     }
 *
 * 15. CLIENT:
 *     - Riceve risposta 201 con nuovo utente
 *     - Può utilizzare ID per future operazioni
 */

// ============================================================================
// 11. ARCHITETTURA E PATTERN UTILIZZATI
// ============================================================================

/**
 * LAYERED ARCHITECTURE (Architettura a Livelli):
 *
 * 1. PRESENTATION LAYER (Controller):
 *    - UserController
 *    - Gestisce HTTP, validazione input, gestione errori
 *    - Non contiene logica business
 *
 * 2. BUSINESS LAYER (Service):
 *    - UserService
 *    - Contiene logica business e regole applicative
 *    - Orchestrazione delle operazioni
 *    - Gestione transazioni
 *
 * 3. PERSISTENCE LAYER (Repository):
 *    - UserRepository
 *    - Accesso ai dati e query database
 *    - Astrazione del database
 *
 * 4. DATABASE LAYER:
 *    - H2 Database
 *    - Memorizzazione persistente dei dati
 *
 * VANTAGGI ARCHITETTURA LAYERED:
 * - Separazione delle responsabilità
 * - Facilità di test di ogni layer
 * - Riutilizzo componenti
 * - Manutenibilità e scalabilità
 * - Possibilità di modificare implementazioni singoli layer
 *
 * DESIGN PATTERNS UTILIZZATI:
 *
 * 1. REPOSITORY PATTERN:
 *    - UserRepository astrae accesso ai dati
 *    - Interfaccia comune per operazioni CRUD
 *    - Implementazione generata automaticamente da Spring Data
 *
 * 2. DEPENDENCY INJECTION:
 *    - @Autowired per iniettare dipendenze
 *    - Inversione del controllo (IoC)
 *    - Disaccoppiamento tra componenti
 *
 * 3. ACTIVE RECORD (tramite JPA):
 *    - Entità User contiene sia dati che behavior (callbacks)
 *    - @PrePersist, @PreUpdate per logica automatica
 *
 * 4. DATA TRANSFER OBJECT (DTO) - implicito:
 *    - Entità User usata anche come DTO per API
 *    - In progetti complessi si usano DTO separati
 *
 * 5. TEMPLATE METHOD (Spring Boot):
 *    - SpringApplication.run() implementa template per avvio
 *    - Auto-configuration segue template pattern
 *
 * PRINCIPI SOLID RISPETTATI:
 *
 * S - Single Responsibility:
 *   - Controller: solo gestione HTTP
 *   - Service: solo logica business
 *   - Repository: solo accesso dati
 *
 * O - Open/Closed:
 *   - Interfacce aperte per estensione
 *   - Implementazioni chiuse per modifiche
 *
 * L - Liskov Substitution:
 *   - Repository può essere sostituito con implementazioni diverse
 *
 * I - Interface Segregation:
 *   - Interfacce specifiche per ogni responsabilità
 *
 * D - Dependency Inversion:
 *   - Controller dipende da Service (astrazione)
 *   - Service dipende da Repository (interfaccia)
 */

// ============================================================================
// 12. TECNOLOGIE E STRUMENTI UTILIZZATI
// ============================================================================

/**
 * JAVA 17:
 * - Versione LTS (Long Term Support) moderna e stabile
 * - Record classes, pattern matching, text blocks
 * - Performance migliorate e sicurezza aumentata
 *
 * SPRING BOOT 3.2.0:
 * - Framework per applicazioni Java enterprise
 * - Auto-configuration per setup rapido
 * - Server embedded, nessuna configurazione manuale
 * - Starter dependencies per funzionalità comuni
 *
 * SPRING MVC:
 * - Framework per applicazioni web REST
 * - Model-View-Controller pattern
 * - Annotazioni per mapping HTTP
 * - Serializzazione JSON automatica
 *
 * SPRING DATA JPA:
 * - Astrazione su JPA/Hibernate
 * - Repository pattern implementato automaticamente
 * - Query derivate dal nome metodi
 * - Query personalizzate JPQL/SQL
 *
 * HIBERNATE:
 * - ORM (Object-Relational Mapping)
 * - Mapping automatico oggetti Java ↔ tabelle SQL
 * - Gestione automatica SQL
 * - Cache di primo e secondo livello
 *
 * H2 DATABASE:
 * - Database relazionale in-memory
 * - Perfetto per sviluppo e test
 * - Console web per amministrazione
 * - Compatibile con MySQL/PostgreSQL syntax
 *
 * JACKSON:
 * - Libreria per serializzazione JSON
 * - Conversione automatica oggetti Java ↔ JSON
 * - Configurabile per formati data, null handling
 * - Integrata in Spring Boot
 *
 * HIBERNATE VALIDATOR:
 * - Implementazione Bean Validation (JSR 303/380)
 * - Annotazioni per validazione (@NotNull, @Email, etc.)
 * - Validazione automatica in Spring MVC
 * - Messaggi di errore personalizzabili
 *
 * MAVEN:
 * - Build tool per gestione progetto Java
 * - Gestione dipendenze automatica
 * - Lifecycle di build standardizzato
 * - Plugin per packaging, test, deployment
 *
 * JUNIT 5:
 * - Framework per test unitari Java
 * - Annotazioni per organizzazione test
 * - Assertions per verifiche
 * - Test lifecycle management
 *
 * MOCKITO:
 * - Framework per mock objects
 * - Simula comportamento dipendenze nei test
 * - Verifica chiamate metodi
 * - Configurazione behavior mock
 */

// ============================================================================
// 13. COMANDI E OPERAZIONI PRINCIPALI
// ============================================================================

/**
 * COMANDI MAVEN:
 *
 * mvn clean compile
 * - Pulisce target directory e compila il progetto
 *
 * mvn spring-boot:run
 * - Avvia l'applicazione Spring Boot in modalità sviluppo
 * - Ricaricamento automatico modifiche (con DevTools)
 *
 * mvn test
 * - Esegue tutti i test unitari
 * - Report risultati in target/surefire-reports
 *
 * mvn package
 * - Crea JAR eseguibile in target/
 * - Include tutte le dipendenze (fat JAR)
 *
 * java -jar target/lezione-spring-boot-1.0.0.jar
 * - Esegue l'applicazione da JAR
 *
 * ENDPOINT API DISPONIBILI:
 *
 * POST /api/users
 * - Crea nuovo utente
 * - Body: JSON con dati utente
 * - Response: 201 Created con utente + ID
 *
 * GET /api/users
 * - Lista tutti gli utenti
 * - Response: 200 OK con array JSON utenti
 *
 * GET /api/users/{id}
 * - Recupera utente specifico per ID
 * - Response: 200 OK con utente o 404 Not Found
 *
 * GET /api/users/email/{email}
 * - Cerca utente per email
 * - Response: 200 OK con utente o 404 Not Found
 *
 * GET /api/users/cerca?nome=Mario&etaMin=20&etaMax=40
 * - Ricerca utenti con parametri
 * - Response: 200 OK con array risultati
 *
 * PUT /api/users/{id}
 * - Aggiorna utente esistente
 * - Body: JSON con nuovi dati
 * - Response: 200 OK con utente aggiornato
 *
 * DELETE /api/users/{id}
 * - Elimina utente per ID
 * - Response: 204 No Content
 *
 * GET /api/users/statistiche
 * - Statistiche utenti (totale, età media, etc.)
 * - Response: 200 OK con JSON statistiche
 *
 * GET /api/users/health
 * - Health check API
 * - Response: 200 OK con status applicazione
 *
 * CONSOLE H2:
 * - URL: http://localhost:8081/h2-console
 * - JDBC URL: jdbc:h2:mem:testdb
 * - Username: sa
 * - Password: (vuota)
 */

// ============================================================================
// 14. BEST PRACTICES IMPLEMENTATE
// ============================================================================

/**
 * STRUTTURA PROGETTO:
 * ✓ Package organization per funzionalità
 * ✓ Separazione layer (controller, service, repository, entity)
 * ✓ Naming conventions Java standard
 *
 * CODICE:
 * ✓ Commenti dettagliati su ogni classe e metodo
 * ✓ Gestione eccezioni appropriata
 * ✓ Validazione input a più livelli
 * ✓ Uso Optional per evitare NullPointerException
 * ✓ Transazioni per operazioni database
 *
 * API DESIGN:
 * ✓ Convenzioni REST per URL e HTTP methods
 * ✓ Status code HTTP appropriati
 * ✓ Consistenza formato risposte JSON
 * ✓ Parametri query per ricerche
 * ✓ Path variables per identificatori
 *
 * TESTING:
 * ✓ Test unitari per controller
 * ✓ Mock dependencies per test isolati
 * ✓ Coverage scenari successo ed errore
 * ✓ Arrange-Act-Assert pattern
 *
 * CONFIGURAZIONE:
 * ✓ Configurazione esternalizzata in properties
 * ✓ Profili per ambienti diversi (dev, test, prod)
 * ✓ Logging configurabile per debug
 * ✓ Graceful shutdown
 *
 * SICUREZZA (base):
 * ✓ Validazione input server-side
 * ✓ CORS configurato
 * ✓ SQL injection prevenuta da JPA
 * ✓ Configurazione database sicura per sviluppo
 */

// ============================================================================
// 15. POSSIBILI ESTENSIONI E MIGLIORAMENTI
// ============================================================================

/**
 * FUNZIONALITÀ AGGIUNTIVE:
 *
 * 1. SICUREZZA:
 *    - Autenticazione JWT
 *    - Autorizzazione basata su ruoli
 *    - Password encryption
 *    - Rate limiting
 *
 * 2. PAGINAZIONE:
 *    - Paginazione risultati con Pageable
 *    - Sorting dinamico
 *    - Filtri avanzati
 *
 * 3. CACHE:
 *    - Cache Redis per query frequenti
 *    - Cache locale con @Cacheable
 *
 * 4. MONITORING:
 *    - Spring Boot Actuator
 *    - Metriche applicazione
 *    - Health checks personalizzati
 *
 * 5. DOCUMENTAZIONE API:
 *    - OpenAPI 3 / Swagger
 *    - Documentazione interattiva
 *
 * 6. GESTIONE FILE:
 *    - Upload avatar utenti
 *    - Gestione file multipart
 *
 * 7. NOTIFICHE:
 *    - Invio email benvenuto
 *    - Notifiche async con queues
 *
 * 8. DATABASE PRODUZIONE:
 *    - PostgreSQL o MySQL
 *    - Connection pooling
 *    - Migration scripts con Flyway
 *
 * 9. CONTAINERIZZAZIONE:
 *    - Docker images
 *    - Docker Compose per stack completo
 *
 * 10. CI/CD:
 *     - GitHub Actions
 *     - Automated testing
 *     - Deployment automatizzato
 */

}
