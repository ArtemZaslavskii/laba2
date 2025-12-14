package n;

public class Klik {
    public static void main(String[] args) {
        n.Button button1 = new n.Button("Button");
        n.Button button2= new n.Button("Button");

        button1.click();
        button2.click();
        button1.click();
        button2.click();
    }
}