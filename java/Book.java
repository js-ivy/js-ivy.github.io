/**
 * Wpis w katalogu książek przygotowanym na dzień otwarty Fabryki Cudów.
 *
 * @param id identyfikator wpisu nadany przez bazę danych
 * @param title tytuł książki
 * @param author autor książki
 * @param copies liczba egzemplarzy przypisanych do wpisu
 */
public record Book(long id, String title, String author, int copies) {}
