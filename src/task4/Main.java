package task4;

public class Main {
    public static void main(String[] args) {
        Weather hava = new Weather(27);
        System.out.println(hava.isHot() ? "isti"  :  "soyuq");
    }
}
