# MüllPlaner

Webanwendung zur Organisation der Müllentsorgung in einem Mehrfamilienhaus. Ziel ist es, die Zuständigkeiten für das Herausstellen der Mülltonnen fair und nachvollziehbar zu verteilen.

## Team
- Emmanuella Pougom Tima
- Hossein Shokraei Joshaghan

## Funktionsumfang
- **Wöchentliche Rotation:** Jede Kalenderwoche übernimmt ein Bewohner alle anstehenden Abholtermine der Woche (`Wochendienst`).
- **Abwesenheit & Tausch:** Bewohner können Urlaub/Krankheit eintragen oder Wochen untereinander tauschen. Wer für andere einspringt, bekommt dies in der Rotation ausgeglichen.
- **Erinnerung & Eskalation:** Automatische E-Mail-Erinnerung vor dem Abholtermin. Wird eine Aufgabe nicht erledigt, wird sie als überfällig markiert und der Admin informiert.
- **Konfliktschutz & Historie:** Gleichzeitige Änderungen werden per Optimistic Locking (`@Version`) abgefangen; wichtige Änderungen werden mit Hibernate Envers protokolliert.
- **Rollenmodell:** Getrennte Ansichten und Rechte für Bewohner und Administrator.

## Architektur & Technologien
Die Anwendung entsteht als modularer Monolith mit **Java** und **Spring Boot**:

- **Module (Spring Modulith):** `bewohner`, `abholtermine`, `aufgabenplanung`
- **Backend & Persistenz:** Spring Boot, Spring Data JPA, PostgreSQL (Tests mit H2), Liquibase, Hibernate Envers
- **Oberfläche & API:** Thymeleaf, REST-API mit OpenAPI / Swagger UI
- **Sicherheit & Jobs:** Spring Security, Spring Mail, Spring Scheduler

## Entwicklung & Commit-Konvention
Nach dem Klonen des Repositories bitte einmalig den Git-Hook aktivieren, damit unsere Commit-Nachrichten einheitlich bleiben:

```bash
chmod +x .githooks/commit-msg
git config core.hooksPath .githooks
```
