package go.lang;

/// Go's bool.
///
/// Kotlin code can write !a and a == b on it (not, equals). Kotlin cannot
/// overload && and ||, which short-circuit; and, or and xor evaluate both
/// sides, like Kotlin's own Boolean.and.
public value class bool implements any {
    private final boolean value;

    bool(boolean value) {
        this.value = value;
    }

    public static bool valueOf(boolean value) {
        return new bool(value);
    }

    public boolean value() {
        return value;
    }

    public bool not() {
        return valueOf(!value);
    }

    public bool and(bool b) {
        return valueOf(value & b.value);
    }

    public bool or(bool b) {
        return valueOf(value | b.value);
    }

    public bool xor(bool b) {
        return valueOf(value ^ b.value);
    }

    @Override
    public java.lang.String toString() {
        return value ? "true" : "false";
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof bool other && other.value == value;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(value);
    }

    @Override
    public bool copy() {
        return this;
    }
}
