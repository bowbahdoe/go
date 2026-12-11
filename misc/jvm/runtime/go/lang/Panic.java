package go.lang;


public final class Panic extends java.lang.Error {
    public Panic(String message) {
        super(message);
    }

    public static Panic runtimeError(String message) {
        return new Panic("runtime error: " + message);
    }
}
