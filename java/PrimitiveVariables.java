public class PrimitiveVariables {
    public static void main(String[] args) {
        // boolean - logical value: true or false. Length depend on JVM implementation and can from 1 bit to 4 bytes (typically is 1 byte).
        boolean logicalValue = true;
        // char - one symbol character. Supports Unicode so requires 2 bytes (65 535 values).
        char symbol  = 'a';
        // Integer Types:
        // byte - 1-byte signed integer value: -128 to 127 (256 values).
        byte byteValue = 1;
        // short - 2-bytes signed integer value: -32 768 to 32 767 (65 535 values).
        short shortValue = 130;
        // int - 4-bytes signed integer value: -2 147 483 648 to 2 147 483 647 (4 294 967 296 values).
        int integerValue = 527;
        // long - 8-bytes signed integer value: -9 223 372 036 854 775 808 to 9 223 372 036 854 775 807 (18 446 744 073 709 551 616 values).
        long longValue = 7854l;   // l (or L) in end specifies long type (by default it is int in Java).
        // floating (decimal) point types:
        // float - 4-bytes single-precision floating-point number. Allows from 6 to 7 decimal digits.
        float floatValue = 24.7f;    // f (or F) - in end specifies float type (by default it is double in Java).
        // double - 8-bytes double-precision floating-point number. Allows for 15 to 16 decimal digits.
        double doubleValue = 538.457;

    }
}