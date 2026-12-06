package pl.app.todo.exceptions;

public class BrakZadaniaException extends RuntimeException {
    public BrakZadaniaException(String wiadomosc) {
        super(wiadomosc);
    }
}