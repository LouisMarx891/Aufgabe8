package h1;

public class H1_main {
    public static void main(String[] args) {

        Bruch b1 = new Bruch(25, 5);
        b1.shorten();
        System.out.println("25/5 gekürzt: " + b1.zaehler + "/" + b1.nenner);

        Bruch b2 = new Bruch(8, 12);
        b2.shorten();
        System.out.println("8/12 gekürzt: " + b2.zaehler + "/" + b2.nenner);

        Bruch b3 = new Bruch(5, 3);
        Bruch b4 = new Bruch(15, 9);
        System.out.println("5/3 und 15/9 gleicher Wert? " + b3.hasSameValueAs(b4));
    }
}

