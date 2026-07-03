# Warsztat samochodowy

Prosty projekt egzaminacyjny Spring Boot + Vaadin.

## Modele
- StanowiskoSerwisowe
- ZlecenieNaprawy
- relacja @ManyToOne z ZlecenieNaprawy do StanowiskoSerwisowe

## Algorytmy
- wykrywanie kolizji terminów,
- sumowanie zajętej ilości przez Stream API,
- filtrowanie i sortowanie dostępnych zasobów,
- obliczanie kosztu i rabatów 10%/20%,
- raport tylko aktywnych rekordów.

## REST
GET /api/zasoby, GET /api/rekordy, GET /api/rekordy/moje, POST /api/rekordy, PUT /api/rekordy/{id}/anuluj, DELETE /api/rekordy/{id}, GET /api/raport.

## Loginy
klient/klient123, obsluga/obsluga123, admin/admin123.

Uruchom klasę WarsztatApplication. Adresy: http://localhost:8080/, /login, /swagger-ui.html, /h2-console.
