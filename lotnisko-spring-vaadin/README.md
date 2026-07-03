# Lotnisko — odprawa bagażu

Modele: `Bilet`, `Bagaz` i `Odprawa`. Odprawa ma relację `@OneToOne`
z biletem i `@OneToMany` z bagażami.

Serwis sumuje wagę przez Stream API. Limit wynosi 20/30/40 kg zależnie od
klasy biletu, nadbagaż kosztuje 20 zł/kg, a priorytet 50 zł.

REST: GET/POST/PUT/DELETE `/api/odprawy` i raport opłat.

Loginy: `klient/klient123`, `obsluga/obsluga123`, `admin/admin123`.
Uruchom `LotniskoApplication`. Adresy: `/`, `/login`,
`/swagger-ui.html`, `/h2-console`.
