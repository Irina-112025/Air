import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        int price = 20_878;
        int rate = 20;

        int bonus = price / rate;

        System.out.printf("Бесплатные мили за перелёты: " + "%,d%n", bonus);
    }

}
