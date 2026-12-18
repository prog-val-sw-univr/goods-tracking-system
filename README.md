# goods-tracking-system

GTS (Goods Tracking System) — Piattaforma cloud basata su IoT per il monitoraggio ambientale e logistico in tempo reale di merci fragili e sensibili.

## Struttura del progetto (Gradle + Spring Boot MVC)

- `src/main/java/it/univr/gts/model/` — Classi del Model (entità di dominio)
- `src/main/java/it/univr/gts/repository/` — Interfacce Repository (DB / JPA)
- `src/main/java/it/univr/gts/controller/` — Controller Spring MVC
- `src/main/resources/templates/` — View HTML (Thymeleaf)
- `src/main/resources/database/` — Script SQL per lo schema H2 (`schema.sql`) e per i dati dimostrativi (`demo-data.sql`)
- `src/main/resources/application.properties` — Configurazione Spring Boot e database H2 in memoria
- `src/main/resources/application-demo.properties` — Configurazione del profilo demo con database H2 su file
- `src/test/java/it/univr/gts/` — Test automatici (JUnit 5)
- `data/` — File del database locale generato dal profilo demo (escluso da Git)

## Comandi utili

- **Compilare ed eseguire i test:** `./gradlew build` (Windows: `.\gradlew.bat build`)
- **Ricompilare da zero ed eseguire i test:** `./gradlew clean build`
- **Eseguire solo i test:** `./gradlew test`
- **Avviare l'applicazione su `localhost:8080`:** `./gradlew bootRun` (Windows: `.\gradlew.bat bootRun`)

## Verifica del database H2

- **Verificare l'avvio di Spring e del database:** `./gradlew clean build`. Il test JUnit `contextLoads()` controlla il caricamento del contesto Spring e dello schema.
- **Consultare il report dei test:** `build/reports/tests/test/index.html`. Le classi `ProductCategoryPersistenceTest` e `GtsSchemaTest` sono predisposte per i test di persistenza da aggiungere.
- **Avviare il profilo demo con la console H2:**

  ```bash
  ./gradlew bootRun --args='--spring.profiles.active=demo --spring.h2.console.enabled=true'
  ```

Il profilo demo usa un database su file, così i dati restano disponibili dopo il riavvio. Il profilo ordinario usa invece H2 in memoria (`jdbc:h2:mem:gts`).

### Verifica dal browser

- **Pagina principale:** [http://localhost:8080/](http://localhost:8080/)
- **Creazione spedizione:** [http://localhost:8080/create-shipment](http://localhost:8080/create-shipment) — è possibile visualizzare le categorie caricate dal database.
- **Console H2:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console) — permette di consultare tabelle, colonne e dati del database locale.

### Connessione al database

Dalla console H2, inserire i seguenti valori e premere **Connect**:

| Campo        | Valore                                                                                                                         |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------ |
| Driver Class | `org.h2.Driver`                                                                                                              |
| JDBC URL     | `jdbc:h2:file:./data/gts-demo`                                                                                               |
| User Name    | `sa`                                                                                                                         |
| Password     | Vuota per la configurazione demo predefinita. Se impostata, usare la password del proprio database (`GTS_DEMO_DB_PASSWORD`). |

## Workflow Git (Gitflow)

- `main`: contiene solo le release ufficiali taggate (non fare commit diretti).
- `develop`: branch principale di integrazione.
- `feature/<nome>`: branch temporanei creati da `develop` per ogni nuova funzionalità.
