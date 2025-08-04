# DJ Tips App

Android aplikacija napisana u Jetpack Compose koja prikazuje listu saveta za DJ-eve.  
Svaki savet sadrži naslov, opis, dan i sliku.

---

## Tehnologije i biblioteke

- Kotlin
- Jetpack Compose
- Material3 komponete

---

## Funkcionalnosti

- Lista saveta prikazana u `LazyColumn`
- Svaki savet prikazuje dan, naslov, sliku i opis koji se može prikazati pomoću dugmeta
- Prilagođena tema aplikacije preko `AppTheme`
- Prikaz naslovne trake sa logotipom i nazivom aplikacije

---

## Struktura projekta

- `MainActivity` - ulazna tačka aplikacije, postavlja sadržaj i UI
- `Tip` - data klasa koja predstavlja jedan savet
- `TipsData` - objekat koji sadrži listu saveta (`tipList`)
- `Tips` - Compose funkcija koja prikazuje pojedinačni savet
- `DjTopAppBar` - vrh aplikacije sa logotipom i nazivom
- `MoreButton` - dugme za proširenje/skupljanje opisa

---

## Plan za dalji razvoj

- Implementacija navigation bar-a za jednostavniju navigaciju između različitih sekcija aplikacije
- Dodavanje nove sekcije „Music Production“ sa relevantnim sadržajem i savetima
