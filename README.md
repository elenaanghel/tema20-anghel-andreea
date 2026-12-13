[![CI/CD](https://github.com/elenaanghel/tema20-anghel-andreea/actions/workflows/maven-test.yml/badge.svg)](https://github.com/elenaanghel/tema20-anghel-andreea/actions/workflows/maven-test.yml)
HapifyMe Automation Testing - Anghel Andreea Elena

Descrierea proiectului

Proiect de automatizare a testării aplicației HapifyMe, folosind Java, Maven, Selenide și Cucumber. Testele verifică funcționalitățile aplicației și sunt executate automat prin GitHub Actions.

Tehnologii utilizate:

Java 17
Maven
Selenide
Selenium WebDriver
Cucumber
JUnit
GitHub Actions

Rulare locală

Cerințe preliminare

Java 17 instalat
Maven instalat
Google Chrome instalat

Configurarea variabilelor de mediu

Înainte de rularea testelor, configurează credentialele pentru contul HapifyMe.

Windows PowerShell:

$env:HAPIFY_USER="your-email@example.com"
$env:HAPIFY_PASSWORD="your-password"

Executarea testelor

Din rădăcina proiectului, rulează:

mvn clean test

GitHub Actions – Continuous Integration

Proiectul folosește GitHub Actions pentru executarea automată a testelor la fiecare push sau pull request către branch-ul main.

Credentialele sunt configurate în GitHub Secrets:

HAPIFY_USER
HAPIFY_PASSWORD

Rapoartele testelor sunt încărcate ca Artifacts după fiecare execuție a workflow-ului.

Test implementat: Successful Login

A fost implementat un scenariu Cucumber care verifică autentificarea cu date de acces valide.

Scenariul verifică:

Accesarea paginii de login HapifyMe.
Introducerea credentialelor valide.
Trimiterea formularului de autentificare.
Accesul cu succes în feed-ul aplicației.

Acest test verifică unul dintre cele mai importante fluxuri funcționale ale aplicației: autentificarea utilizatorului.
