package com.example.progetto_esempio.repository;


import com.example.progetto_esempio.entity.User;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.swing.*;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

//Repository per l'entità User
//        *
//        * Un Repository è un pattern che incapsula la logica di accesso ai dati.
// * Spring Data JPA fornisce implementazioni automatiche dei metodi CRUD standard.
//        *
//        * Questo interface estende JpaRepository che fornisce metodi pronti all'uso per:
//        * - save(): salvare o aggiornare un'entità
//        * - findById(): trovare un'entità per ID
//        * - findAll(): recuperare tutte le entità
// * - deleteById(): eliminare un'entità per ID
//        * - count(): contare il numero di entità
// * - existsById(): verificare se un'entità esiste
//        */
// @Repository indica che questa interface è un componente di accesso ai dati
// Spring la registrerà automaticamente come bean e fornirà un'implementazione
@Repository
public class UserRepository implements JpaRepository<User, Long> {
    // JpaRepository<User, Long> significa:
    // - User: il tipo di entità gestita da questo repository
    // - Long: il tipo della chiave primaria dell'entità

    // ==========================================
    // METODI DI QUERY DERIVATI
    // ==========================================
    // Spring Data JPA può generare automaticamente le query SQL
    // basandosi sul nome del metodo seguendo convenzioni specifiche

    /**
     * Trova un utente per email
     * <p>
     * Metodo di query derivata: Spring Data JPA genera automaticamente la query SQL:
     * "SELECT * FROM users WHERE email = ?"
     * <p>
     * Il prefisso "findBy" indica un'operazione SELECT
     * "Email" corrisponde al campo "email" dell'entità User
     *
     * @param email l'email da cercare
     * @return Optional<User> - può contenere l'utente trovato o essere vuoto se non esiste
     * Optional evita NullPointerException e forza a gestire il caso "non trovato"
     */
    public Optional<User> findByEmail(String email) {
        return null;
    }

    /**
     * Trova tutti gli utenti per nome
     * <p>
     * Query derivata che genera: "SELECT * FROM users WHERE nome = ?"
     * Restituisce una lista perché potrebbero esserci più utenti con lo stesso nome
     *
     * @param nome il nome da cercare
     * @return List<User> - lista degli utenti trovati (può essere vuota)
     */
    List<User> findByNome(String nome) {
        return null;
    }

    /**
     * Trova tutti gli utenti per cognome
     * <p>
     * Query derivata: "SELECT * FROM users WHERE cognome = ?"
     *
     * @param cognome il cognome da cercare
     * @return List<User> - lista degli utenti con quel cognome
     */
    List<User> findByCognome(String cognome) {
        return null;
    }

    /**
     * Trova utenti per nome e cognome
     * <p>
     * Query derivata con condizione AND:
     * "SELECT * FROM users WHERE nome = ? AND cognome = ?"
     * <p>
     * La keyword "And" nel nome del metodo crea la condizione AND nella query
     *
     * @param nome    il nome da cercare
     * @param cognome il cognome da cercare
     * @return List<User> - lista degli utenti con nome e cognome specificati
     */
    List<User> findByNomeAndCognome(String nome, String cognome) {
        return null;
    }

    /**
     * Trova utenti con età maggiore di un valore specifico
     * <p>
     * Query derivata con condizione di confronto:
     * "SELECT * FROM users WHERE eta > ?"
     * <p>
     * "GreaterThan" crea la condizione > nella query SQL
     * Altre opzioni: LessThan (<), GreaterThanEqual (>=), LessThanEqual (<=)
     *
     * @param eta l'età minima (esclusa)
     * @return List<User> - lista degli utenti con età maggiore del valore
     */
    List<User> findByEtaGreaterThan(Integer eta) {
        return null;
    }

    /**
     * Trova utenti con età compresa tra due valori
     * <p>
     * Query derivata con BETWEEN:
     * "SELECT * FROM users WHERE eta BETWEEN ? AND ?"
     *
     * @param etaMin età minima (inclusa)
     * @param etaMax età massima (inclusa)
     * @return List<User> - lista degli utenti nella fascia di età specificata
     */
    public List<User> findByEtaBetween(Integer etaMin, Integer etaMax) {
        return null;
    }

    /**
     * Trova utenti il cui nome contiene una stringa (case-insensitive)
     * <p>
     * Query derivata con LIKE e LOWER:
     * "SELECT * FROM users WHERE LOWER(nome) LIKE LOWER(?)"
     * <p>
     * "ContainingIgnoreCase" genera una query che:
     * - Usa LIKE con %valore% (ricerca substring)
     * - Ignora maiuscole/minuscole
     *
     * @param nome parte del nome da cercare
     * @return List<User> - lista degli utenti il cui nome contiene la stringa
     */
    List<User> findByNomeContainingIgnoreCase(String nome) {
        return null;
    }

    /**
     * Verifica se esiste un utente con l'email specificata
     * <p>
     * Query derivata per esistenza:
     * "SELECT COUNT(*) > 0 FROM users WHERE email = ?"
     * <p>
     * "ExistsBy" genera una query che restituisce boolean invece di entità
     * Più efficiente di findByEmail quando serve solo sapere se esiste
     *
     * @param email l'email da verificare
     * @return boolean - true se esiste un utente con quell'email, false altrimenti
     */
    public boolean existsByEmail(String email) {
        return false;
    }

    /**
     * Conta il numero di utenti con età maggiore di un valore
     * <p>
     * Query derivata per conteggio:
     * "SELECT COUNT(*) FROM users WHERE eta > ?"
     * <p>
     * "CountBy" genera una query che conta le righe invece di restituire entità
     *
     * @param eta l'età minima (esclusa)
     * @return long - numero di utenti con età maggiore del valore
     */
    public long countByEtaGreaterThan(Integer eta) {
        return 0;
    }

    // ==========================================
    // QUERY PERSONALIZZATE CON @Query
    // ==========================================
    // Per query più complesse, possiamo scrivere JPQL (Java Persistence Query Language)
    // o SQL nativo usando l'annotazione @Query

    /**
     * Trova utenti per nome completo (nome + cognome) con ricerca parziale
     * <p>
     * Query JPQL personalizzata che cerca in nome O cognome.
     * JPQL è simile a SQL ma lavora con entità Java invece che tabelle.
     * <p>
     * :nome è un parametro nominato che verrà sostituito con il valore del parametro
     * LOWER() converte in minuscolo per ricerca case-insensitive
     * CONCAT('%', :nome, '%') crea il pattern %valore% per LIKE
     *
     * @param nome la stringa da cercare in nome o cognome
     * @return List<User> - utenti che hanno il nome o cognome che contiene la stringa
     */
    @Query("SELECT u FROM User u WHERE " +
            "LOWER(u.nome) LIKE LOWER(CONCAT('%', :nome, '%')) OR " +
            "LOWER(u.cognome) LIKE LOWER(CONCAT('%', :nome, '%'))")
    public List<User> findByNomeOrCognomeContaining(@Param("nome") String nome) {
        return null;
    }

    /**
     * Trova gli utenti più giovani (ordinati per età crescente)
     * <p>
     * Query JPQL con ORDER BY per ordinamento.
     * ORDER BY u.eta ASC ordina per età crescente (i più giovani prima)
     *
     * @return List<User> - lista degli utenti più giovani
     */
    @Query("SELECT u FROM User u WHERE u.eta IS NOT NULL ORDER BY u.eta ASC")
    public List<User> findUtentiPiuGiovani() {
        return null;
    }

    /**
     * Trova utenti creati negli ultimi N giorni
     * <p>
     * Query JPQL con funzioni di data.
     * CURRENT_TIMESTAMP restituisce il timestamp corrente
     * DATE_SUB sottrae giorni dalla data corrente
     *
     * @param giorni numero di giorni da considerare
     * @return List<User> - utenti creati negli ultimi N giorni
     */
    @Query("SELECT u FROM User u WHERE u.dataCreazione >= " +
            "DATE_SUB(CURRENT_TIMESTAMP, :giorni, DAY)")
    List<User> findUtentiCreatiNegliUltimiGiorni(@Param("giorni") int giorni) {
        return null;
    }

    /**
     * Query SQL nativa per statistiche utenti per fascia di età
     * <p>
     * Quando JPQL non è sufficiente, possiamo usare SQL nativo.
     * nativeQuery = true indica che questa è una query SQL pura
     * CASE WHEN crea condizioni per raggruppare le età in fasce
     *
     * @return List<Object [ ]> - array di oggetti dove ogni elemento contiene [fascia_età, conteggio]
     */
    @Query(value = "SELECT " +
            "CASE " +
            "  WHEN eta BETWEEN 18 AND 25 THEN '18-25' " +
            "  WHEN eta BETWEEN 26 AND 35 THEN '26-35' " +
            "  WHEN eta BETWEEN 36 AND 50 THEN '36-50' " +
            "  WHEN eta > 50 THEN '50+' " +
            "  ELSE 'Non specificato' " +
            "END as fascia_eta, " +
            "COUNT(*) as conteggio " +
            "FROM users " +
            "GROUP BY " +
            "CASE " +
            "  WHEN eta BETWEEN 18 AND 25 THEN '18-25' " +
            "  WHEN eta BETWEEN 26 AND 35 THEN '26-35' " +
            "  WHEN eta BETWEEN 36 AND 50 THEN '36-50' " +
            "  WHEN eta > 50 THEN '50+' " +
            "  ELSE 'Non specificato' " +
            "END " +
            "ORDER BY conteggio DESC",
            nativeQuery = true)
    List<Object[]> getStatisticheFasceEta() {
        return null;
    }

    /**
     * Query per aggiornamento con @Modifying
     * <p>
     * Per query di UPDATE/DELETE è necessaria l'annotazione @Modifying.
     * Questa query aggiorna l'ultimo aggiornamento di tutti gli utenti.
     *
     * @return int - numero di righe modificate
     */
    @Query("UPDATE User u SET u.ultimoAggiornamento = CURRENT_TIMESTAMP")
    @Modifying
    public
    // Necessaria per query che modificano dati
    int aggiornaTimestampTuttiUtenti() {
        return 0;
    }

    /**
     * Query per eliminare utenti senza età specificata
     * <p>
     * Query di DELETE con @Modifying.
     * Elimina tutti gli utenti che hanno età = NULL.
     *
     * @return int - numero di utenti eliminati
     */
    @Query("DELETE FROM User u WHERE u.eta IS NULL")
    @Modifying
    public int eliminaUtentiSenzaEta() {
        return 0;
    }

    // ==========================================
    // METODI DI QUERY DERIVATI AVANZATI
    // ==========================================

    /**
     * Trova i primi N utenti ordinati per data di creazione (più recenti)
     * <p>
     * Query derivata con ordinamento e limite.
     * "First" indica che vogliamo solo i primi risultati
     * "OrderBy" specifica l'ordinamento
     * "Desc" indica ordinamento discendente (dal più recente)
     */
    List<User> findFirst10ByOrderByDataCreazioneDesc() {
        return null;
    }

    /**
     * Trova utenti con email che termina con un dominio specifico
     * <p>
     * Query derivata con EndingWith:
     * "SELECT * FROM users WHERE email LIKE '%' + ? "
     */
    public List<User> findByEmailEndingWith(String dominio) {
        return null;
    }

    /**
     * Trova utenti il cui nome inizia con una lettera specifica
     * <p>
     * Query derivata con StartingWith:
     * "SELECT * FROM users WHERE nome LIKE ? + '%'"
     */
    List<User> findByNomeStartingWithIgnoreCase(String lettera) {
        return null;
    }

    /**
     * Elimina utenti per email
     * <p>
     * Query derivata per eliminazione.
     * Spring Data genera automaticamente la query DELETE.
     *
     * @param email l'email dell'utente da eliminare
     * @return long - numero di utenti eliminati
     */
    long deleteByEmail(String email) {
        return 0;
    }

    /**
     * Elimina utenti con età inferiore a un valore
     * <p>
     * Query derivata per eliminazione con condizione.
     *
     * @param eta l'età massima (esclusa) per l'eliminazione
     * @return long - numero di utenti eliminati
     */
    long deleteByEtaLessThan(Integer eta) {
        return 0;
    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends User> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<User> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public User getOne(Long aLong) {
        return null;
    }

    @Override
    public User getById(Long aLong) {
        return null;
    }

    @Override
    public User getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends User> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends User> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends User> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends User> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends User> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends User> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends User, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public <S extends User> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends User> S save(S entity) {
        return null;
    }

    @Override
    public <S extends User> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public Optional<User> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Long aLong) {
        return false;
    }

    @Override
    public List<User> findAll() {
        return List.of();
    }

    @Override
    public List<User> findAllById(Iterable<Long> longs) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public void delete(User entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends User> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<User> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<User> findAll(Pageable pageable) {
        return null;
    }
}
