package pl.app.todo.logic;

import pl.app.todo.model.ElementHarmonogramu;
import pl.app.todo.exceptions.BrakZadaniaException;
import java.util.ArrayList;
import java.util.List;

public class MenedzerZadan {
    private List<ElementHarmonogramu> lista = new ArrayList<>();

    public void dodajElement(ElementHarmonogramu element) {
        lista.add(element);
    }

    public List<ElementHarmonogramu> pobierzWszystkie() {
        return new ArrayList<>(lista);
    }

    public void usunElement(int id) {
        ElementHarmonogramu doUsuniecia = null;
        for (ElementHarmonogramu e : lista) {
            if (e.getId() == id) {
                doUsuniecia = e;
                break;
            }
        }
        
        if (doUsuniecia == null) {
            throw new BrakZadaniaException("Nie znaleziono elementu o ID: " + id);
        }
        lista.remove(doUsuniecia);
    }

    public List<ElementHarmonogramu> wyszukajTekst(String fraza) {
        List<ElementHarmonogramu> wynik = new ArrayList<>();
        for (ElementHarmonogramu e : lista) {
            if (e.pasujeDo(fraza)) {
                wynik.add(e);
            }
        }
        return wynik;
    }
}