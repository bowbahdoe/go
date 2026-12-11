package go.lang;

/// "any" value in Go.
public sealed interface any
        permits bool, int8, int16, int32, int64, uint8, uint16, uint32, uint64 {

    /// Returns a deep copy of this value.
    default any copy() {
        return this;
    }
}
