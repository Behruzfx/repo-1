import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //BOR ADI WHILE
            System.out.println("Hi,men javada yozilgan botman!Qanday yordam bera oraman?"
                    + "\n 1. Maslahat berish"
                    + "\n 2. Uy ishini qilish"
                    + "\n 3. Kod yozib ber");
            int i = scanner.nextInt();
            switch (i) {
                case 1:
                    maslahatberish();
                    break;
                case 2:
                    Uyishyoz();
                    break;
                case 3:
                    Kodyoz();
                    break;
                default:
                    System.out.println("Men botman,jarvis emas");
            }
        //WHILE BOR EDI
    }
    public static void maslahatberish () {
        System.out.println("\n 1. Bir soat hayotga shikoyat qilishdan,bir soat uni õzgartirishga harakat qilish lozim" +
                "\n 2. Õz yurting qadri boshqa yurtda bilinar."
                + "\n 3. Nima qilsang ham yaxshilik qil!");
    }
    public static void Uyishyoz () {
        System.out.println("Bu uchun ChatGPT bor.");
    }
    public static void Kodyoz () {
        System.out.println("Inson bo'lsang,miyyang bor");
    }
    //birinchi norm kodim
}