package pl.app.todo;

import org.junit.jupiter.api.Test;
import pl.app.todo.logic.MenedzerZadan;
import pl.app.todo.model.*;
import pl.app.todo.exceptions.NieprawidlowaDataException;
import pl.app.todo.exceptions.BrakZadaniaException;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class MenedzerZadanTest {

    @Test
    void testWyjatkuPrzyNieprawidlowejDacie() {
        Zadanie z = new Zadanie("Test", new Kategoria("Dom"), Priorytet.NISKI);
        
        // AssertThrows sprawdza, czy metoda rzeczywiście rzuciła podanym wyjątkiem
        assertThrows(NieprawidlowaDataException.class, () -> {
            z.ustawTermin(LocalDateTime.now().minusDays(5));
        });
    }

    @Test
    void testWyjatkuPrzyUsuwaniuNieistniejacegoZadania() {
        MenedzerZadan menedzer = new MenedzerZadan();
        
        assertThrows(BrakZadaniaException.class, () -> {
            menedzer.usunElement(999);
        });
    }
    
    @Test
    void testWyszukiwaniaPrzezInterfejs() {
        MenedzerZadan m = new MenedzerZadan();
        Zadanie z = new Zadanie("Projekt zaliczeniowy", new Kategoria("Studia"), Priorytet.WYSOKI);
        m.dodajElement(z);
        
        assertEquals(1, m.wyszukajTekst("zaliczeniowy").size());
        assertEquals(0, m.wyszukajTekst("pogoda").size());
    }
}