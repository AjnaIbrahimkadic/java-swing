# ZOO Managment System

Jednostavna aplikacija za upravljanje zoološkim vrtom, omogućavajući praćenje životinja, kaveza i zaposlenika.

## Funkcionalnosti

- Dodavanje, uređivanje i brisanje životinja
- Dodavanje, uređivanje i brisanje kaveza
- Dodavanje, uređivanje i brisanje zaposlenika
- Pregled raspored za zaposlenike

## Tehnologije

- Java, minimum verzija 21
- Java Swing za GUI
- MySQL baza podataka

## Struktura projekta

- `mysql` - Docker setup za MySQL bazu podataka, ukljucujuci i init.sql kao skriptu za inicijalizaciju baze podataka.
- `driver` - MySQL JDBC drajver potreban za povezivanje Java aplikacije sa MySQL bazom podataka.
- `src/main/` - Izvorni kod aplikacije

### Struktura direktorijuma u `src/main/`

- `data/` - Sadrži klase koje predstavljaju potrebnu logiku za rad sa bazom podataka. Ovo ukljucuje:
    - modele podataka kao što su `Zivotinja`, `Radnik`, i `Kavez`
    - klase za upravljanje konekcijom ka bazi podataka (package db)
    - service klase za CRUD operacije nad entitetima

- `ui/` - Korisnički interfejs implementiran koristeći Java Swing.
- `Main.java` - Glavna klasa za pokretanje aplikacije.

## Pokretanje aplikacije

1. Instalirajte Javu 21 ili noviju verziju.
2. Pokrenite MySQL bazu podataka koristeci komandu:
   Za Windows:
   ```bash
   cd mysql
   ./restart.cmd
   ```

   Za Linux/Mac:
   ```bash
    cd mysql
    ./restart.sh
   ```

3. Buildati Java aplikaciju koristeci komandu:
   ```bash
   cd src/main
   javac -d ../out $(find . -name "*.java")
   ```
4. Pokrenuti aplikaciju koristeci komandu:
   ```bash
   cd ../out
   java main.Main
   ```