package pl.app.todo.model;

public class Kategoria {
    private String nazwa;
    
    public Kategoria(String nazwa) { 
        this.nazwa = nazwa; 
    }
    
    public String getNazwa() { 
        return nazwa; 
    }
    
    @Override 
    public String toString() { 
        return nazwa; 
    }
}