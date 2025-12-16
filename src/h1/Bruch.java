package h1;

public class Bruch {

    int zaehler;
    int nenner;

    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    private int ggT(int x, int y) {
        x = Math.abs(x);
        y = Math.abs(y);

        if (x == 0) {
            return y;
        }
        if (y == 0) {
            return x;
        }
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    public void shorten() {
        int ggT = ggT(zaehler, nenner);

        if (ggT > 1) {
            zaehler = zaehler / ggT;
            nenner = nenner / ggT;
        }
    }

    public boolean hasSameValueAs(Bruch b) {
        return this.zaehler * this.nenner == b.zaehler * this.nenner;


    }
}
