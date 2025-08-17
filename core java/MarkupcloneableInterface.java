class A implements Cloneable {
    int i = 10;
    String s = "chandra";
    double d = 1000.0;
    public Object clone() throws CloneNotSupportedException {
        Object o=super.clone();
        return o;
    }
}

public class MarkupcloneableInterface {
    public static void main(String[] args) throws CloneNotSupportedException {
        A a = new A();
        A b = (A) a.clone();
        System.out.println(b.i);
        System.out.println(b.s);
        System.out.println(b.d);
    }
}
