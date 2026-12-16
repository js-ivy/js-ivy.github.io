import java.sql.SQLException;
import java.util.List;

/** Operacje na katalogu książek w czytelni Fabryki Cudów. */
public interface BookRepositoryInterface {
    /**
     * Wybiera bazę katalogu pod podanym adresem JDBC i tworzy w niej tabelę
     * o nazwie {@code tableName}, jeśli jeszcze nie istnieje. Zachowuje
     * dotychczasowe wpisy.
     * Po inicjalizacji wszystkie pozostałe metody katalogu korzystają z tej
     * tabeli w wybranej bazie.
     * <br>
     * Nazwy kolumn muszą być dokładnie takie jak nazwy pól rekordu
     * {@link Book}: {@code id}, {@code title}, {@code author} i {@code copies}.
     *
     * @param jdbcUrl adres JDBC bazy katalogu
     * @param tableName nazwa tabeli katalogu
     * @throws SQLException jeśli nie uda się przygotować bazy
     */
    void initialize(String jdbcUrl, String tableName) throws SQLException;

    /**
     * Dodaje wpis do katalogu czytelni.
     *
     * @param title tytuł książki
     * @param author autor książki
     * @param copies liczba egzemplarzy
     * @return identyfikator nadany nowemu wpisowi
     * @throws SQLException jeśli zapis się nie powiedzie
     */
    long add(String title, String author, int copies) throws SQLException;

    /**
     * Odszukuje wpis po identyfikatorze katalogowym.
     *
     * @param id identyfikator wpisu
     * @return wpis lub {@code null}, jeśli go nie ma
     * @throws SQLException jeśli odczyt się nie powiedzie
     */
    Book findById(long id) throws SQLException;

    /**
     * Pobiera katalog czytelni.
     *
     * @return wszystkie wpisy w kolejności rosnących identyfikatorów
     * @throws SQLException jeśli odczyt się nie powiedzie
     */
    List<Book> findAll() throws SQLException;

    /**
     * Odszukuje książki wskazanego autora w katalogu czytelni.
     *
     * @param author autor książek
     * @param limit maksymalna liczba wpisów do zwrócenia
     * @return lista wpisów w kolejności rosnących identyfikatorów
     * @throws SQLException jeśli odczyt się nie powiedzie
     */
    List<Book> findByAuthor(String author, int limit) throws SQLException;

    /**
     * Odszukuje książkę wskazaną przez czytelnika.
     *
     * @param title tytuł książki
     * @return wpis z najmniejszym identyfikatorem wśród pasujących lub
     *         {@code null}, jeśli w katalogu nie ma takiego tytułu
     * @throws SQLException jeśli odczyt się nie powiedzie
     */
    Book findByTitle(String title) throws SQLException;

    /**
     * Aktualizuje stan egzemplarzy w czytelni.
     *
     * @param id identyfikator wpisu
     * @param copies nowa liczba egzemplarzy
     * @return {@code true}, jeśli wpis istnieje, w przeciwnym razie {@code false}
     * @throws SQLException jeśli aktualizacja się nie powiedzie
     */
    boolean updateCopies(long id, int copies) throws SQLException;

    /**
     * Wycofuje wpis z katalogu czytelni.
     *
     * @param id identyfikator wpisu
     * @return {@code true}, jeśli wpis istniał, w przeciwnym razie {@code false}
     * @throws SQLException jeśli usunięcie się nie powiedzie
     */
    boolean delete(long id) throws SQLException;
}
