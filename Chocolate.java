public class Main {
    public static void main(String[] args) {

        int money = 15;
        int price = 1;
        int wrap = 3;

        int totalChocolates = maxChocolates(money, price, wrap);
        System.out.println("Максимум шоколадок: " + totalChocolates);
    }

    public static int maxChocolates(int money, int price, int wrap) {
        int chocolates = money / price;
        int wrappers = chocolates;

        while (wrappers >= wrap) {
            int newChocolates = wrappers / wrap;
            chocolates += newChocolates;
            wrappers = wrappers % wrap + newChocolates;
        }

        return chocolates;
    }
}