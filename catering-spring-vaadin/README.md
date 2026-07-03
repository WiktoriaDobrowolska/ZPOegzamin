# Catering dietetyczny

Aplikacja dobiera dietę pudełkową do kalorii, preferencji i wykluczonych
alergenów, a następnie przyjmuje zamówienie na zakres dat.

## Funkcjonalności i modele

Modele: `Dieta`, `Alergen`, `KlientProfilZywieniowy`, `ZamowienieDiety`.
`Dieta` ma relację `@ManyToMany` z alergenami, a zamówienie `@ManyToOne`
z dietą. Klient widzi tylko własne zamówienia. Obsługa może anulować lub
usunąć zamówienie i widzi przychód.

## Algorytmy w CateringService

- filtrowanie diet według preferencji i alergenów przez `filter` i `noneMatch`,
- sortowanie według różnicy kalorii przez `sorted`,
- wybór najlepszego wyniku przez `findFirst`,
- cena: liczba dni razy cena dzienna,
- przychód aktywnych zamówień przez `mapToDouble().sum()`,
- raport według diet przez `groupingBy` i `summingDouble`.

## REST

- `GET /api/diety`
- `GET /api/zamowienia`
- `GET /api/zamowienia/moje`
- `POST /api/zamowienia`
- `PUT /api/zamowienia/{id}/anuluj`
- `DELETE /api/zamowienia/{id}`
- `GET /api/raport/przychod`

## Loginy

- `klient / klient123` — USER
- `obsluga / obsluga123` — OBSLUGA i USER
- `admin / admin123` — ADMIN i USER

## Uruchomienie w IntelliJ

1. Otwórz IntelliJ.
2. Wybierz **File → Open** i folder `catering-spring-vaadin`.
3. Poczekaj na Maven reload.
4. Uruchom `CateringApplication`.
5. Otwórz `http://localhost:8080/`.

Pozostałe adresy: `/login`, `/swagger-ui.html`, `/h2-console`.
H2: JDBC URL `jdbc:h2:mem:egzamin`, użytkownik `sa`, puste hasło.
