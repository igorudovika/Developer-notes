package PrimitiveVariables.src;

public class TypeChange {
    // Java does not allow variables type changes, but it is possible to assign variable value to another one with
    // different type.
    // If length of variable type is longer than length of value type, or they are equal then value will
    // be converted to variable type. This operation is called type conversion and no need any special
    // handling in code. Value type will be converted automatically (implicit change).
    // If length of variable type is shotter than length of value type then Java will raise incompatible
    // type error. It is possible data loses because bigger value can't potentially be stored in shotter
    // variable. If it is needed to do such change even with risk of data loose then explicit type change
     // is required that it is called type casting. In such case it is needed add new type name before value
    // in brackets.

    // In Java, direct conversion/casting between a boolean data types is not possible.

    // other types conversion/casting
    public static void main(String[] args) {
        // byte value conversion to char will not work because bytes values from -128 to -1 will be lost
        byte byteValue = 97;
        // char symbol = byteValue;
        // it will raise error java: incompatible types: possible lossy conversion from byte to char
        // but type casting will work
        char symbol = (char) byteValue;
        System.out.println(symbol);
        // even in case out of scope of char value. in this case higher bits will be truncated initial value will be
        // changed but error will not be raised
        byteValue = -45;
        symbol = (char) byteValue;
        System.out.println(symbol);

        // type conversion from char value to byte one will fail because it is shotter than char
        // byteValue = symbol; it will raise error java: incompatible types: possible lossy conversion from char to byte
        // type casting will work
        byteValue = (byte) symbol;
        System.out.println(byteValue);

        //char value conversion to byte can partially work in case of constant expressions
        byteValue = 'a';
        System.out.println(byteValue);
        // It works because the expression on the right-hand side is a constant expression
        // a value known at compile time, and its value is within the range of the target variable type
        // byteValue = 'Ї'; it fails because constant code is out byte possible values

        // this works even for int to char conversion. Decimals constants without floating point is integer type in Java
        symbol = 98;
        System.out.println(symbol);

        // byte value conversion to short will work fine
        byteValue = 97;
        short shortValue = byteValue;
        System.out.println(shortValue);

        // short value conversion to byte will fail but type casting will work
        byteValue = (byte) shortValue;
        System.out.println(byteValue);

        // short value conversion to char will not work, although both types are 2 byte values range from -32 768 to -1 is our
        // of scope char values.
        // symbol = shortValue; will raise java: incompatible types: possible lossy conversion from short to char
        // type casting will work
        symbol = (char) shortValue;

        // char value conversion to short will not work but type casting will be ok
        shortValue = (short) symbol;
        System.out.println(shortValue);

        //same true for short to char conversion
        symbol = (char) shortValue;
        System.out.println(symbol);

        // byte, char, short values conversion to integer value will work fine
        int integerValue = symbol;
        System.out.println(integerValue);

        integerValue = byteValue;
        System.out.println(integerValue);

        integerValue = shortValue;
        System.out.println(integerValue);

        // in reverse direction type casting will work only
        byteValue = (byte) integerValue;
        System.out.println(byteValue);

        symbol = (char) integerValue;
        System.out.println(symbol);

        shortValue = (short) integerValue;
        System.out.println(shortValue);

        // byte, char, short, integer values conversion to long value will work fine
        long longValue = shortValue;
        System.out.println(longValue);

        longValue = symbol;
        System.out.println(longValue);

        longValue = shortValue;
        System.out.println(longValue);

        longValue = integerValue;
        System.out.println(longValue);

        // in reverse direction type casting will work only
        byteValue = (byte) longValue;
        System.out.println(byteValue);

        symbol = (char) longValue;
        System.out.println(symbol);

        shortValue = (short) longValue;
        System.out.println(shortValue);

        integerValue = (int) longValue;
        System.out.println(integerValue);

        // byte, char, short, int values conversion to float value will work fine
        float floatValue = symbol;
        System.out.println(floatValue);

        floatValue = byteValue;
        System.out.println(floatValue);

        floatValue = shortValue;
        System.out.println(floatValue);

        floatValue = integerValue;
        System.out.println(floatValue);

        // in reverse direction type casting will work only
        byteValue = (byte) floatValue;
        System.out.println(byteValue);

        symbol = (char) floatValue;
        System.out.println(symbol);

        shortValue = (short) floatValue;
        System.out.println(shortValue);

        // although int and float are same 4 bytes during type conversion it is possible pointing value missing
        integerValue = (int) floatValue;
        System.out.println(integerValue);

        // even conversion from float value to long will not work only type casting is possible
        longValue = (long) floatValue;
        System.out.println(longValue);

        // but long to float conversion works fine
        floatValue = longValue;
        System.out.println(floatValue);
        // long is a 64-bit integer type with a maximum value of approximately (9.22 * 10^18)
        // float is a 32-bit floating-point type with a maximum value of approximately (3.4 * 10^38)

        // byte, char, short, int, long, float values conversion to double value will work fine
        double doubleValue = byteValue;
        System.out.println(doubleValue);

        doubleValue = symbol;
        System.out.println(doubleValue);

        doubleValue = shortValue;
        System.out.println(doubleValue);

        doubleValue = integerValue;
        System.out.println(doubleValue);

        doubleValue = longValue;
        System.out.println(doubleValue);

        doubleValue = floatValue;
        System.out.println(doubleValue);

        // in reverse direction type casting will work only
        byteValue = (byte) doubleValue;
        System.out.println(byteValue);

        symbol = (char) doubleValue;
        System.out.println(symbol);

        shortValue = (short) doubleValue;
        System.out.println(shortValue);

        integerValue = (int) doubleValue;
        System.out.println(integerValue);

        longValue = (long) doubleValue;
        System.out.println(longValue);

        floatValue = (float) doubleValue;
        System.out.println(floatValue);


    }
}