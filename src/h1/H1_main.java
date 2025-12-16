package h1;

public class H1_main {
    public static void main(String[] args) {
        Bruch b = new Bruch(27, 3);

        System.out.println("Wir teilen: " + b.zaehler + ":" + b.nenner);
        b.shorten();
        System.out.println("Gekürzt: " + b.zaehler + ":" + b.nenner);
        System.out.println(b.hasSameValueAs(b));
    }

}

