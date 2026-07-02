# Projekty egzaminacyjne Spring Boot + Vaadin

Repozytorium zawiera sześć niezależnych projektów Maven:

1. `catering-spring-vaadin`
2. `sklep-spring-vaadin`
3. `restauracja-spring-vaadin`
4. `przychodnia-spring-vaadin`
5. `lotnisko-spring-vaadin`
6. `silownia-spring-vaadin`

Każdy folder można osobno otworzyć w IntelliJ IDEA jako projekt Maven.
Algorytmy znajdują się w warstwie `service` i wykorzystują Stream API.
Repozytoria odpowiadają tylko za dostęp do danych, kontrolery REST wywołują
serwisy, a proste widoki Vaadin nie zawierają algorytmów biznesowych.
