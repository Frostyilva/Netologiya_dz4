import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        int earnings = 0;
        int spendings = 0;

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Выберите операцию и введите её номер: ");
            System.out.println("1. Добавить новый доход");
            System.out.println("2. Добавить новый расход");
            System.out.println("3. Выбрать систему налогообложения");
            System.out.println("Для выхода из программы введите end ");


            String input = scanner.nextLine();

            if (input.equals("end")) {
                System.out.println("Программа завершена! ");
                break;
            }

            int number = Integer.parseInt(input);
            switch (number) {

                case 1: {
                    System.out.print("Введите сумму дохода: ");
                    String incomeStr = scanner.nextLine();
                    int income = Integer.parseInt(incomeStr);

                    earnings += income;
                    break;
                }
                case 2: {
                    System.out.print("Введите сумму расхода: ");
                    String expensesStr = scanner.nextLine();
                    int expenses = Integer.parseInt(expensesStr);

                    spendings += expenses;
                    break;
                }
                case 3: {
                    long tax1;
                    tax1 = firstTax(earnings);
                    long tax2;
                    tax2 = secondTax(earnings, spendings);

                    if (tax1 < tax2) {
                        System.out.println("Мы советуем вам УСН доходы");
                        System.out.println("Ваш налог составит: " + tax1);
                        System.out.println("Налог на другой системе: " + tax2);
                        System.out.println("Экономия: " + (tax2 - tax1) + " р.");
                    }
                    if (tax1 > tax2) {
                        System.out.println("Мы советуем вам УСН доходы минус расходы");
                        System.out.println("Ваш налог составит: " + tax2);
                        System.out.println("Налог на другой системе: " + tax1);
                        System.out.println("Экономия: " + (tax1 - tax2) + " р.");
                    }
                    if (tax1 == tax2) {
                        System.out.println("Можете выбрать любую систему налогообложения");
                        System.out.println("Ваш налог составит: " + tax1);
                    }
                    break;
                }
                default: {
                    System.out.println("Такой операции нет");
                }
            }

        }

    }

    public static long firstTax(int earnings) {
        long percent1 = 6L;
        long result1 = earnings * percent1 / 100;
        if (result1 >= 0) {
            return result1;
        } else {
            return 0;
        }
    }

    public static long secondTax(int earnings, int spendings) {
        long percent2 = 15L;
        long result2 = (earnings - spendings) * percent2 / 100;
        if (result2 >= 0) {
            return result2;
        } else {
            return 0;
        }
    }
}