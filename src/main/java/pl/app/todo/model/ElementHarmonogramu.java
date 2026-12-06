package pl.app.todo.model;

import pl.app.todo.exceptions.NieprawidlowaDataException;
import java.time.LocalDateTime;

public abstract class ElementHarmonogramu implements Wyszukiwalny {
    protected static int licznikElementow = 0; 
    
    protected int id;
    protected String tytul;
    protected LocalDateTime termin;
    protected String opis;

    public ElementHarmonogramu(String tytul) {
        this.tytul = tytul;
        this.opis = "";
        this.id = ++licznikElementow; 
    }

    public static int pobierzLiczbeUtworzonych() {
        return licznikElementow;
    }

    public abstract void wyswietlSzczegoly();

    public void ustawTermin(LocalDateTime nowyTermin) throws NieprawidlowaDataException {
        if (nowyTermin != null && nowyTermin.isBefore(LocalDateTime.now())) {
            throw new NieprawidlowaDataException("Termin nie może być z przeszłości!");
        }
        this.termin = nowyTermin;
    }

    @Override
    public boolean pasujeDo(String fraza) {
        if (fraza == null || fraza.isEmpty()) return false;
        String szukana = fraza.toLowerCase();
        return this.tytul.toLowerCase().contains(szukana) || this.opis.toLowerCase().contains(szukana);
    }
    
    public int getId() { return id; }
    public String getTytul() { return tytul; }
    public LocalDateTime getTermin() { return termin; }
    public void setOpis(String opis) { this.opis = opis; }
}