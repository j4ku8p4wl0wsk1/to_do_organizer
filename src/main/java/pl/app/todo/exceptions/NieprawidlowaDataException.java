package pl.app.todo.exceptions;

public class NieprawidlowaDataException extends Exception {
    public NieprawidlowaDataException(String wiadomosc) {
        super(wiadomosc);
    }
}