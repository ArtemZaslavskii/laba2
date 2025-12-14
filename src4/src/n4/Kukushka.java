package n4;

public class Kukushka {
    public static void main(String[] args) {
        n4.OddEvenSeparator separator = new n4.OddEvenSeparator();

        separator.addNumber(1);
        separator.addNumber(2);
        separator.addNumber(3);
        separator.addNumber(4);
        separator.addNumber(5);

        System.out.print("Even: ");
        separator.even();

        System.out.print("Odd: ");
        separator.odd();
    }
}