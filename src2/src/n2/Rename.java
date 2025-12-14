package n2;

public class Rename {
    public static void main(String[] args) {
        Balance balance1 = new Balance();
        Balance balance2 = new Balance();
        Balance balance3 = new Balance();

        balance1.addLeft(671);
        balance1.addRight(666);
        balance1.showScales();
        balance1.result();

        balance2.addLeft(89);
        balance2.addRight(564);
        balance2.showScales();
        balance2.result();

        balance3.addLeft(54);
        balance3.addRight(54);
        balance3.showScales();
        balance3.result();
    }
}