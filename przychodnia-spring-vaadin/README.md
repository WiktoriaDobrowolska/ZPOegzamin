# Przychodnia — kolejka pacjentów

Modele: `Pacjent` i `ZgloszeniePacjenta`, połączone relacją `@ManyToOne`.
Serwis sortuje kolejkę według pilności, wieku i czasu zgłoszenia oraz
pomija zgłoszenia anulowane.

REST zawiera operacje GET, POST, PUT, DELETE i raport.

Loginy: `klient/klient123`, `obsluga/obsluga123`, `admin/admin123`.
Uruchom `PrzychodniaApplication`. Adresy: `/`, `/login`,
`/swagger-ui.html`, `/h2-console`.
