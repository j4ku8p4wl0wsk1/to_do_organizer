package pl.app.todo;

import pl.app.todo.logic.MenedzerZadan;
import pl.app.todo.model.*;
import java.util.Scanner;

public class MainConsole {
    public static void main(String[] args) {
        MenedzerZadan menedzer = new MenedzerZadan();
        // Scanner pozwala na czytanie danych wpisywanych w konsoli
        Scanner skaner = new Scanner(System.in); 
        boolean programDziala = true;

        System.out.println("=== INTERAKTYWNY MENEDŻER ZADAŃ ===");

        // Pętla menu głównego
        while (programDziala) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Pokaż wszystkie elementy");
            System.out.println("2. Dodaj nowe zadanie");
            System.out.println("3. Wyjdź z programu");
            System.out.print("Wybierz opcję (1-3): ");
            
            String wybor = skaner.nextLine();

            switch (wybor) {
                case "1":
                    System.out.println("\n--- TWOJA LISTA ---");
                    if (menedzer.pobierzWszystkie().isEmpty()) {
                        System.out.println("Brak elementów. Lista jest pusta.");
                    } else {
                        for (ElementHarmonogramu e : menedzer.pobierzWszystkie()) {
                            e.wyswietlSzczegoly();
                        }
                    }
                    break;

                case "2":
                    System.out.println("\n--- DODAWANIE NOWEGO ZADANIA ---");
                    
                    System.out.print("Podaj tytuł zadania: ");
                    String tytul = skaner.nextLine();
                    
                    System.out.print("Podaj kategorię (np. Dom, Uczelnia): ");
                    String nazwaKat = skaner.nextLine();
                    Kategoria nowaKategoria = new Kategoria(nazwaKat);
                    
                    // Tworzymy zadanie (dla uproszczenia przypisujemy priorytet ŚREDNI)
                    Zadanie noweZadanie = new Zadanie(tytul, nowaKategoria, Priorytet.SREDNI);
                    
                    System.out.print("Podaj opcjonalny opis (lub wciśnij Enter, aby pominąć): ");
                    String opis = skaner.nextLine();
                    if (!opis.isEmpty()) {
                        noweZadanie.setOpis(opis);
                    }

                    menedzer.dodajElement(noweZadanie);
                    System.out.println("Sukces! Zadanie zostało dodane.");
                    break;

                case "3":
                    System.out.println("Zamykanie programu. Do widzenia!");
                    programDziala = false;
                    break;

                default:
                    System.out.println("Błąd: Niepoprawny wybór. Wpisz 1, 2 lub 3.");
            }
        }
        
        // Zawsze należy zamknąć skaner na koniec programu
        skaner.close();
    }
}