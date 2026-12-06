/**
 * Klient centrali Fabryki Cudów używany podczas próby stanowisk wystawowych
 * przed dniem otwartym. Centrala przesyła zadania obliczeniowe tekstowym
 * protokołem TCP, a klient odsyła wyniki.
 * <br>
 * System testujący tworzy instancję publicznej klasy {@code TcpClient}
 * za pomocą publicznego konstruktora bez argumentów.
 */
public interface TcpClientInterface {
    /**
     * Otwiera połączenie TCP, wykonuje całą sesję i zamyka połączenie po jej
     * zakończeniu, także w razie błędu.
     * <br>
     * Klient najpierw czeka na wiersz od centrali. Wiersze są kodowane
     * w UTF-8. W każdej rundzie otrzymuje wyrażenie w notacji postfiksowej,
     * np. {@code 10, 3, ADD, 10, 3, ADD, MULTIPLY}, którego wynikiem
     * jest {@code 169}. Pola są rozdzielone przecinkami. Klient pomija spacje
     * wokół pól i przetwarza je od lewej do prawej.
     * <br>
     * Każdą liczbę typu {@code int} odkłada na stos. Operacja
     * ({@code ADD}, {@code SUBTRACT}, {@code MULTIPLY} lub {@code DIVIDE})
     * zdejmuje ze stosu najpierw prawy argument, potem lewy, i odkłada wynik
     * działania na stos. Obliczenia mają semantykę typu {@code int} w Javie.
     * Wyrażenie jest błędne, jeśli brakuje argumentów albo po przetworzeniu
     * całego wiersza na stosie nie ma dokładnie jednej wartości.
     * <br>
     * Po każdej rundzie klient odsyła wyłącznie dziesiętny wynik
     * zakończony znakiem nowej linii, opróżnia bufor zapisu i czeka na
     * kolejny wiersz. Wiersz {@code END} kończy sesję bez odsyłania odpowiedzi.
     *
     * @param host nazwa hosta lub adres IP serwera
     * @param port port TCP serwera
     * @return {@code true} po odebraniu {@code END} i poprawnym zakończeniu
     *     sesji albo {@code false} przy niepowodzeniu, w tym przy błędzie
     *     połączenia, rozłączeniu przed {@code END}, błędzie danych lub
     *     przekroczeniu limitu czterech sekund oczekiwania na odczyt
     */
    boolean connect(String host, int port);
}
