
public class Main {
    public static void main(String[] args) {

        //задача 1
        int firstFriday = 2;
        for (int i = 1; i <= 31; i++) {
            if (i == firstFriday)
                System.out.println("Сегодня пятница, " + i + " чсило. Необходимо подготовить отчет.");
            if (i == firstFriday)
                firstFriday += 7;
        }

        //задача 2 ПО do while

        int distance = 0;
        do {
            int outDistance = 42195 - distance;
            System.out.println("Держитесь! Осталось " + outDistance + " метров.");
            distance += 500;
        }
        while (distance <= 42195);

        //задача 2 ПО for

        int distance2 = 0;
        for (int i = 1; i <= 42195; i += 500) {
            int outDistance2 = 42195 - distance2;
            System.out.println("Держитесь! Осталось " + outDistance2 + " метров.");
            distance2 += 500;
        }
        //задача 3 ПО  while
        int day = 1;
        double money = 2200.00;
        while (money > 0) {
            day += 1;
            if (day % 5 == 0) {
                continue;
            }
            money -= 100;
        }
        System.out.println("Денег хватит на " + day + " дней.");

        //задача 3 ПО  for

        int day1 = 1;
        double money1 = 2100.00;
        for (int i = 1; i > 0; i++) {
            day1 += 1;
            if (i % 5 == 0) {
                continue;
            }
            money1 -= 100;
            if (money1 <= 0) {
                break;
            }
        }
        System.out.println("Денег хватит на " + day1 + " дней.");

        //задача 4
        int month = 0;
        double total = 0.00;
        while (true) {
            total += 15000;
            month += 1;
            if (month % 6 == 0) {
                total += total / 100 * 7;
            }
            if (total >= 12000000) {
                break;
            }
            System.out.printf("Месяц " + month + " сумма накоплений равна %.2f рублей. \n", total);
        }

        //задача 5
        double charge = 0.2;
        int minute = 0;
        int overheats = 0;
        while (charge < 1 && overheats <= 3) {
            minute += 1;
            if (minute % 10 == 0) {
                overheats += 1;
                System.out.println("Телефон перегрелся");
                minute += 2;
                continue;
            }
            charge += 0.02;
            if (overheats >= 3) {
                break;
            }
        }
        System.out.println("Время зарядки составило " + minute + " минут.");
        //конец
    }
}