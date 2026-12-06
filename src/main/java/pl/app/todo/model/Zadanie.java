package pl.app.todo.model;

public class Zadanie extends ElementHarmonogramu {
    private Status status;
    private Priorytet priorytet;
    private Kategoria kategoria;

    public Zadanie(String tytul, Kategoria kategoria, Priorytet priorytet) {
        super(tytul);
        this.kategoria = kategoria;
        this.priorytet = priorytet;
        this.status = Status.OCZEKUJACE;
    }

    public void ustawStatus(Status nowyStatus) { this.status = nowyStatus; }
    public Status getStatus() { return status; }
    public Priorytet getPriorytet() { return priorytet; }

    @Override
    public void wyswietlSzczegoly() {
        System.out.println("ZADANIE [ID: " + id + "] " + tytul + " | Kat: " + kategoria + " | Status: " + status);
    }
}