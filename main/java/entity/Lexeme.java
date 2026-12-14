package entity;

public abstract class Lexeme {

    protected String value;

    public Lexeme(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}