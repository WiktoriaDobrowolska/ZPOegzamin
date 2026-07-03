# Magazyn

Modele: Produkt, RuchMagazynowy. Relacja @ManyToOne.

Algorytmy: kontrola stanu, przyjęcia i wydania magazynowe, sortowanie produktów, raport grupowany przez Stream API, pomijanie anulowanych operacji.

REST: GET /api/produkty, GET/POST /api/operacje, GET /api/operacje/moje, PUT /api/operacje/{id}/anuluj, DELETE /api/operacje/{id}, GET /api/raport.

Loginy: klient/klient123, obsluga/obsluga123, admin/admin123.

Uruchom MagazynApplication. Adresy: /, /login, /swagger-ui.html, /h2-console.
