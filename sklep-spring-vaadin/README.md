# Sklep internetowy

Projekt obsługuje produkty, koszyk, zamówienia, pozycje i kupony.
Relacje: `Koszyk @OneToMany PozycjaKoszyka`, pozycja `@ManyToOne Produkt`,
`Zamowienie @OneToMany PozycjaZamowienia` oraz opcjonalny `@ManyToOne KuponRabatowy`.

## Algorytmy w SklepService

Stream API liczy sumę koszyka, sprawdza wszystkie stany przez `allMatch`,
wybiera próg rabatowy, mapuje pozycje zamówienia, zmniejsza stany przez
`forEach` oraz sumuje raport sprzedaży. Rabat: ponad 200 zł — 5%, ponad
500 zł — 10%. Dostawa ponad 300 zł jest darmowa, inaczej kosztuje 15 zł.

## REST

`GET /api/produkty`, `GET /api/zamowienia`, `GET /api/zamowienia/moje`,
`POST /api/zamowienia`, `PUT /api/zamowienia/{id}/anuluj`,
`DELETE /api/zamowienia/{id}`, `GET /api/raport/sprzedaz`.

## Loginy i uruchomienie

`klient/klient123`, `obsluga/obsluga123`, `admin/admin123`.
W IntelliJ: **File → Open** → wybierz ten folder → Maven reload →
uruchom `SklepApplication`. Adresy: `http://localhost:8080/`,
`/login`, `/swagger-ui.html`, `/h2-console`.
H2: `jdbc:h2:mem:egzamin`, użytkownik `sa`, puste hasło.
