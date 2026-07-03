# Restauracja — rezerwacja stolików

Modele: `Stolik` i `RezerwacjaStolika`, połączone relacją `@ManyToOne`.
Serwis wykrywa kolizje terminów, wybiera najmniejszy pasujący stolik i
grupuje obłożenie przez Stream API.

REST: GET `/api/stoliki`, GET/POST `/api/rezerwacje`,
GET `/api/rezerwacje/moje`, PUT anuluj, DELETE i raport obłożenia.

Loginy: `klient/klient123`, `obsluga/obsluga123`, `admin/admin123`.
Uruchom `RestauracjaApplication`. Adresy: `/`, `/login`,
`/swagger-ui.html`, `/h2-console`.
