//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача 1
        for (int i = 0; i <= 10; i = i + 1) {
            System.out.println(i);
        }

        //Задача 2
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        //Задача 3
        for (int i = 0; i <= 17; i = i + 2){
            System.out.println(i);
        }

        //Задача 4
        for (int i = 10; i >= -10; i = i - 1){
            System.out.println(i);
        }

        //Задача 5
        for (int year = 1904; year <= 2096; year += 4) {
            System.out.println(year + " год является високосным");
        }

        //Задача 6
        int start = 7;
        int count = 14;
        for (int i = 0; i < count; i++) {
            System.out.println(start + (i * 7) + " ");
        }

        //Задача 7
        int number = 1;
        for (int i = 0; i < 10; i++) {
            System.out.println(number + " ");
            number *= 2;
        }

        //Задача 8
        int monthlyDeposit = 29000;
        int totalSavings = 0;
        for (int month = 1; month <= 12; month++) {
            totalSavings += monthlyDeposit;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + totalSavings + " рублей");
        }

        //Задача 9
        int monthlyDeposit2 = 29000;
        double totalSavings2 = 0.0;
        double monthlyInterestRate2 = 0.01;
        for (int month = 1; month <= 12; month++) {
            totalSavings2 += monthlyDeposit2;
            totalSavings2 += totalSavings2 * monthlyInterestRate2;
            System.out.printf("Месяц %d, сумма накоплений равна %.2f рублей%n", month, totalSavings2);
        }

        //Задача 10
        int multiplier = 2;
        for (int i = 1; i <= 10; i++) {
            int result = multiplier * i;
            System.out.printf("%d * %d = %d%n", multiplier, i, result);
        }
    }
}