# Szkoła

Modele: Uczen, Przedmiot, Ocena. Ocena ma relacje @ManyToOne do ucznia i przedmiotu. Algorytmy: średnia ważona, sortowanie ocen, filtrowanie ocen zalogowanego ucznia i raport średnich według przedmiotów przez Stream API.

REST: GET/POST/DELETE /api/oceny, GET /api/oceny/moje, GET /api/raport. Loginy: klient/klient123, obsluga/obsluga123, admin/admin123. Adresy: /, /login, /swagger-ui.html, /h2-console.
