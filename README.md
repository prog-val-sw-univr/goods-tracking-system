# goods-tracking-system
GTS (Goods Tracking System) — Piattaforma cloud basata su IoT per il monitoraggio ambientale e logistico in tempo reale di merci fragili e sensibili.

## Struttura del progetto (Gradle + Spring Boot MVC)
- `src/main/java/it/univr/gts/model/` — Classi del Model (entità di dominio)
- `src/main/java/it/univr/gts/repository/` — Interfacce Repository (DB / JPA)
- `src/main/java/it/univr/gts/controller/` — Controller Spring MVC
- `src/main/resources/templates/` — View HTML (Thymeleaf)
- `src/test/java/it/univr/gts/` — Test automatici (JUnit 5)

## Comandi utili
- **Compilare ed eseguire i test:** `./gradlew build` (Windows: `.\gradlew.bat build`)
- **Eseguire solo i test:** `./gradlew test`
- **Avviare l'applicazione su `localhost:8080`:** `./gradlew bootRun` (Windows: `.\gradlew.bat bootRun`)

- testare il lve_session:  `http://localhost:8080/create-shipment`

## Workflow Git (Gitflow)
- `main`: conserva esclusivamente i rilasci stabili e taggati; sono vietati commit diretti (da fare).
- `develop`: branch principale in cui si uniscono le funzionalità (feat) e le correzioni (fix) prima di rilasciare su main.
- `feat`: branch isolati creati da `develop` per ogni nuova feature del sw, integrati nuovamente in develop al completamento.
- `fix`: dedicato a correzioni rapide in `main` o `develop`.



## Database Locale (H2 + Spring Data JPA)
- **Persistenza locale:** il database H2 salva i dati su disco in `data/gtsdb` (cartella ignorata da Git). All'avvio (per il momento) `GtsApplication` inserisce 3 categorie di prova (`Farmaco`, `Vino`, `Elettronica`) se il DB è vuoto.
- **Test isolati:** durante `./gradlew test` / `build` viene usato un DB temporaneo in memoria (`src/test/resources/application.properties`) per non modificare i dati locali.
- **Consultare il DB (a server avviato con `./gradlew bootRun`):**
  - Apri `http://localhost:8080/h2-console`
  - **JDBC URL:** `jdbc:h2:file:./data/gtsdb` | **User Name:** `sa` | **Password:** `sa`
  - **Scorciatoia:** imposta *Setting Name* = `GTS` e clicca **`Save`** la prima volta, così ai prossimi accessi basta cliccare **`Connect`**.
- **Pagina creazione spedizione (bozza F1):** `http://localhost:8080/create-shipment`