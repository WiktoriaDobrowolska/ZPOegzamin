# Sklep internetowy

Modele: Produkt, Zamowienie. Relacja @ManyToOne.

Algorytmy: kontrola stanu, rabaty ilościowe 5% i 10%, sortowanie produktów, raport grupowany przez Stream API, pomijanie anulowanych operacji.

REST: GET /api/produkty, GET/POST /api/operacje, GET /api/operacje/moje, PUT /api/operacje/{id}/anuluj, DELETE /api/operacje/{id}, GET /api/raport.

Loginy: klient/klient123, obsluga/obsluga123, admin/admin123.

Uruchom SklepOnlineApplication. Adresy: /, /login, /swagger-ui.html, /h2-console.
