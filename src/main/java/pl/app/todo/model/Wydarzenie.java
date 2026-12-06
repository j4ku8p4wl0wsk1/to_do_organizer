package pl.app.todo.model;

public class Wydarzenie extends ElementHarmonogramu {
    private int czasTrwaniaMinuty;
    private String lokalizacja;

    public Wydarzenie(String tytul, String lokalizacja, int czasTrwaniaMinuty) {
        super(tytul);
        this.lokalizacja = lokalizacja;
        this.czasTrwaniaMinuty = czasTrwaniaMinuty;
    }

    @Override
    public void wyswietlSzczegoly() {
        System.out.println("WYDARZENIE [ID: " + id + "] " + tytul + " w " + lokalizacja + " (trwa " + czasTrwaniaMinuty + " min)");
    }
}