
public class defaultval {
    byte b;
    short s;
    int i;
    long l;
    float f;
    double d;
    char c;
    boolean bool;
    String str; // reference type

    public static void main(String[] args) {
        DefaultValues dv = new DefaultValues();
        System.out.println("byte: " + dv.b);
        System.out.println("short: " + dv.s);
        System.out.println("int: " + dv.i);
        System.out.println("long: " + dv.l);
        System.out.println("float: " + dv.f);
        System.out.println("double: " + dv.d);
        System.out.println("char (as int): " + (int) dv.c);
        System.out.println("boolean: " + dv.bool);
        System.out.println("String: " + dv.str);
    }
}

