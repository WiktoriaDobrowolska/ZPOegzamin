# Projekty egzaminacyjne Spring Boot + Vaadin

Repozytorium zawiera 26 niezależnych projektów Maven. Każdy folder można
osobno otworzyć w IntelliJ IDEA.

## Projekty istniejące i poprawione

1. `catering-spring-vaadin` — dieta, pozostawiona bez zmian
2. `sklep-spring-vaadin` — uproszczony do 3 modeli
3. `restauracja-spring-vaadin` — uproszczona do 2 modeli
4. `przychodnia-spring-vaadin` — uproszczona do 2 modeli
5. `lotnisko-spring-vaadin` — uproszczone do 3 modeli
6. `silownia-spring-vaadin` — przebudowana do 3 modeli

## 20 nowych projektów

1. `biblioteka-spring-vaadin`
2. `magazyn-spring-vaadin`
3. `szkola-spring-vaadin`
4. `parking-spring-vaadin`
5. `sprzet-sportowy-spring-vaadin`
6. `eventy-spring-vaadin`
7. `bank-spring-vaadin`
8. `wizyty-lekarskie-spring-vaadin`
9. `warsztat-samochodowy-spring-vaadin`
10. `salon-fryzjerski-spring-vaadin`
11. `sklep-internetowy-spring-vaadin`
12. `serwis-rowerowy-spring-vaadin`
13. `biuro-podrozy-spring-vaadin`
14. `muzeum-spring-vaadin`
15. `kursy-jezykowe-spring-vaadin`
16. `pralnia-spring-vaadin`
17. `akademik-spring-vaadin`
18. `schronisko-spring-vaadin`
19. `transport-autobusowy-spring-vaadin`
20. `wypozyczalnia-narzedzi-spring-vaadin`

Każdy nowy projekt ma 2–3 modele, warstwy model → repository → service →
REST controller + Vaadin view, DataLoader, Security, Swagger, H2 i testy.
Algorytmy znajdują się w serwisach i wykorzystują Stream API.

Wspólne loginy:

- `klient / klient123`
- `obsluga / obsluga123`
- `admin / admin123`

Wspólne adresy:

- http://localhost:8080/
- http://localhost:8080/login
- http://localhost:8080/swagger-ui.html
- http://localhost:8080/h2-console
