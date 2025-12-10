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

        while (y != 0) {
            int rest = x % y;
            x = y;
            y = rest;
        }
        return x;
    }

    public void shorten() {
        int g = ggT(zaehler, nenner);
        if (g != 0) {
            zaehler /= g;
            nenner /= g;
        }
    }

    public boolean hasSameValueAs(Bruch b) {
     
        Bruch b1 = new Bruch(this.zaehler, this.nenner);
        Bruch b2 = new Bruch(b.zaehler, b.nenner);

        b1.shorten();
        b2.shorten();

        return b1.zaehler == b2.zaehler && b1.nenner == b2.nenner;
    }
}
