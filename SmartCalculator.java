import java.io.Console;
import java.nio.charset.Charset;
import java.util.Scanner;

/**
 * Консольное приложение «Умный калькулятор».
 * Темы: арифметические, логические операторы, операторы сравнения,
 * присваивания, унарные операторы, тернарный оператор, приоритет операций.
 *
 * Запуск (JDK 21):
 *   javac SmartCalculator.java
 *   java SmartCalculator
 */
public class SmartCalculator {

    // Кодировка ввода берётся у самой консоли, чтобы русский текст не ломался
    static Scanner sc = new Scanner(System.in, inputCharset());

    static Charset inputCharset() {
        Console console = System.console();
        return console != null ? console.charset() : Charset.defaultCharset();
    }

    // ===================== Вспомогательные методы ввода =====================

    static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("  Ошибка: введите число!");
            }
        }
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("  Ошибка: введите целое число!");
            }
        }
    }

    // ============================== Главное меню ==============================

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Выберите пункт: ");
            System.out.println();
            switch (choice) {
                case 1 -> task1();
                case 2 -> task2();
                case 3 -> task3();
                case 4 -> task4();
                case 5 -> task5();
                case 6 -> task6();
                case 7 -> task7();
                case 8 -> task8();
                case 9 -> task9();
                case 10 -> task10();
                case 11 -> task11();
                case 12 -> task12();
                case 13 -> task13();
                case 14 -> task14();
                case 15 -> task15();
                case 16 -> task16();
                case 17 -> task17();
                case 18 -> task18();
                case 19 -> task19();
                case 20 -> task20();
                case 21 -> advancedTask();
                case 0 -> running = false;
                default -> System.out.println("Нет такого пункта меню!");
            }
            if (running) {
                System.out.println("\n-----------------------------------------");
            }
        }
        System.out.println("Программа завершена. До свидания!");
    }

    static void printMenu() {
        System.out.println("""

                ========== УМНЫЙ КАЛЬКУЛЯТОР ==========
                 1. Калькулятор (4 операции)
                 2. Прямоугольник: площадь и периметр
                 3. Окружность: площадь и длина
                 4. Среднее арифметическое трёх чисел
                 5. Цельсий -> Фаренгейт
                 6. Стоимость покупки
                 7. Скидка на товар (%)
                 8. Остаток денег после покупки (%)
                 9. Чётное / нечётное
                10. Положительное / отрицательное / ноль
                11. Наибольшее из трёх чисел
                12. Возрастная категория 16-25 лет
                13. Итоговая оценка по трём предметам
                14. Сдал ли студент экзамен
                15. Заработная плата с премией
                16. Право на скидку
                17. Стоимость поездки
                18. Проверка логина и пароля
                19. Високосный год
                20. Итоговый балл (тернарный оператор)
                21. ДОП. ЗАДАНИЕ: отчёт по студенту
                 0. Выход
                =======================================""");
    }

    // =============================== Задания ===============================

    // 1. Калькулятор четырёх арифметических операций
    static void task1() {
        System.out.println("--- 1. Калькулятор ---");
        double a = readDouble("Введите первое число: ");
        double b = readDouble("Введите второе число: ");
        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(a + " - " + b + " = " + (a - b));
        System.out.println(a + " * " + b + " = " + (a * b));
        if (b != 0) {
            System.out.println(a + " / " + b + " = " + (a / b));
        } else {
            System.out.println("Деление на ноль невозможно!");
        }
    }

    // 2. Площадь и периметр прямоугольника
    static void task2() {
        System.out.println("--- 2. Прямоугольник ---");
        double a = readDouble("Длина: ");
        double b = readDouble("Ширина: ");
        double area = a * b;
        double perimeter = 2 * (a + b);
        System.out.println("Площадь = " + area);
        System.out.println("Периметр = " + perimeter);
    }

    // 3. Площадь и длина окружности
    static void task3() {
        System.out.println("--- 3. Окружность ---");
        double r = readDouble("Радиус: ");
        double area = Math.PI * r * r;
        double length = 2 * Math.PI * r;
        System.out.printf("Площадь = %.2f%n", area);
        System.out.printf("Длина окружности = %.2f%n", length);
    }

    // 4. Среднее арифметическое трёх чисел
    static void task4() {
        System.out.println("--- 4. Среднее арифметическое ---");
        double a = readDouble("Число 1: ");
        double b = readDouble("Число 2: ");
        double c = readDouble("Число 3: ");
        double avg = (a + b + c) / 3;
        System.out.printf("Среднее арифметическое = %.2f%n", avg);
    }

    // 5. Цельсий -> Фаренгейт
    static void task5() {
        System.out.println("--- 5. Температура ---");
        double c = readDouble("Температура в °C: ");
        double f = c * 9 / 5 + 32;
        System.out.printf("%.1f °C = %.1f °F%n", c, f);
    }

    // 6. Стоимость покупки нескольких товаров
    static void task6() {
        System.out.println("--- 6. Стоимость покупки ---");
        int n = readInt("Сколько разных товаров? ");
        double total = 0;
        for (int i = 1; i <= n; i++) {          // унарный ++
            double price = readDouble("Цена товара " + i + ": ");
            int qty = readInt("Количество товара " + i + ": ");
            total += price * qty;                 // оператор +=
        }
        System.out.printf("Общая стоимость покупки: %.2f%n", total);
    }

    // 7. Скидка на товар в процентах
    static void task7() {
        System.out.println("--- 7. Скидка ---");
        double price = readDouble("Цена товара: ");
        double percent = readDouble("Скидка (%): ");
        double discount = price * percent / 100;
        double finalPrice = price - discount;
        System.out.printf("Размер скидки: %.2f%n", discount);
        System.out.printf("Цена со скидкой: %.2f%n", finalPrice);
    }

    // 8. Остаток денег после покупки (%)
    static void task8() {
        System.out.println("--- 8. Остаток денег ---");
        double money = readDouble("Сумма денег: ");
        double cost = readDouble("Стоимость покупки: ");
        double rest = money - cost;
        if (rest < 0) {
            System.out.printf("Денег не хватает! Не хватает: %.2f%n", -rest);
        } else {
            double percent = money != 0 ? rest / money * 100 : 0;
            System.out.printf("Остаток: %.2f (%.1f%% от исходной суммы)%n", rest, percent);
        }
    }

    // 9. Чётное / нечётное
    static void task9() {
        System.out.println("--- 9. Чётность ---");
        int n = readInt("Введите целое число: ");
        String result = (n % 2 == 0) ? "чётное" : "нечётное";
        System.out.println("Число " + n + " " + result);
    }

    // 10. Положительное / отрицательное / ноль
    static void task10() {
        System.out.println("--- 10. Знак числа ---");
        double n = readDouble("Введите число: ");
        String result = n > 0 ? "положительное" : (n < 0 ? "отрицательное" : "ноль");
        System.out.println("Число " + n + " — " + result);
    }

    // 11. Наибольшее из трёх чисел
    static void task11() {
        System.out.println("--- 11. Максимум из трёх ---");
        double a = readDouble("Число 1: ");
        double b = readDouble("Число 2: ");
        double c = readDouble("Число 3: ");
        double max;
        if (a >= b && a >= c) {
            max = a;
        } else if (b >= a && b >= c) {
            max = b;
        } else {
            max = c;
        }
        System.out.println("Наибольшее число: " + max);
    }

    // 12. Возрастная категория 16-25
    static void task12() {
        System.out.println("--- 12. Возрастная категория ---");
        int age = readInt("Возраст студента: ");
        boolean inRange = age >= 16 && age <= 25;
        System.out.println(inRange
                ? "Студент входит в категорию 16-25 лет."
                : "Студент НЕ входит в категорию 16-25 лет.");
    }

    // 13. Итоговая оценка по трём предметам
    static void task13() {
        System.out.println("--- 13. Итоговая оценка ---");
        double s1 = readDouble("Оценка по предмету 1: ");
        double s2 = readDouble("Оценка по предмету 2: ");
        double s3 = readDouble("Оценка по предмету 3: ");
        double sum = s1 + s2 + s3;
        double avg = sum / 3;
        System.out.printf("Сумма: %.1f%n", sum);
        System.out.printf("Итоговая оценка (среднее): %.2f%n", avg);
    }

    // 14. Сдал ли студент экзамен (оценка не ниже 50)
    static void task14() {
        System.out.println("--- 14. Экзамен ---");
        double score = readDouble("Оценка студента (0-100): ");
        boolean passed = score >= 50;
        System.out.println(passed ? "Экзамен сдан." : "Экзамен НЕ сдан.");
    }

    // 15. Зарплата с премией
    static void task15() {
        System.out.println("--- 15. Заработная плата ---");
        double salary = readDouble("Оклад: ");
        double bonusPercent = readDouble("Премия (%): ");
        double bonus = salary * bonusPercent / 100;
        double total = salary;
        total += bonus;                          // оператор +=
        System.out.printf("Премия: %.2f%n", bonus);
        System.out.printf("Итого к выплате: %.2f%n", total);
    }

    // 16. Право на скидку
    static void task16() {
        System.out.println("--- 16. Право на скидку ---");
        System.out.println("Скидка положена: пенсионерам (от 60 лет), студентам,");
        System.out.println("а также владельцам карты при покупке от 5000.");
        int age = readInt("Возраст: ");
        boolean student = readInt("Студент? (1 - да, 0 - нет): ") == 1;
        boolean card = readInt("Есть карта клиента? (1 - да, 0 - нет): ") == 1;
        double sum = readDouble("Сумма покупки: ");

        boolean eligible = age >= 60 || student || (card && sum >= 5000);
        System.out.println(eligible
                ? "Пользователь ИМЕЕТ право на скидку."
                : "Пользователь НЕ имеет права на скидку.");
    }

    // 17. Стоимость поездки
    static void task17() {
        System.out.println("--- 17. Стоимость поездки ---");
        double distance = readDouble("Расстояние (км): ");
        double tariff = readDouble("Тариф (за 1 км): ");
        final double BASE_FARE = 500;            // стоимость подачи
        double cost = BASE_FARE + distance * tariff;
        cost = cost < 1000 ? 1000 : cost;        // минимальная стоимость поездки
        System.out.printf("Стоимость поездки: %.2f (подача %.0f, минимум 1000)%n", cost, BASE_FARE);
    }

    // 18. Логин и пароль
    static void task18() {
        System.out.println("--- 18. Проверка логина и пароля ---");
        final String LOGIN = "admin";
        final String PASSWORD = "12345";
        System.out.println("(Подсказка: логин admin, пароль 12345)");
        String login = readString("Логин: ");
        String password = readString("Пароль: ");

        boolean loginOk = login.equals(LOGIN);
        boolean passOk = password.equals(PASSWORD);

        if (loginOk && passOk) {
            System.out.println("Доступ разрешён. Добро пожаловать!");
        } else if (!loginOk && !passOk) {
            System.out.println("Неверный логин и пароль.");
        } else if (!loginOk) {
            System.out.println("Неверный логин.");
        } else {
            System.out.println("Неверный пароль.");
        }
    }

    // 19. Високосный год
    static void task19() {
        System.out.println("--- 19. Високосный год ---");
        int year = readInt("Введите год: ");
        boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
        System.out.println(year + (leap ? " — високосный год." : " — не високосный год."));
    }

    // 20. Мини-система итогового балла (тернарный оператор)
    static void task20() {
        System.out.println("--- 20. Итоговый балл студента ---");
        double hw = readDouble("Баллы за домашние задания (0-100): ");
        double mid = readDouble("Баллы за рубежный контроль (0-100): ");
        double exam = readDouble("Баллы за экзамен (0-100): ");

        // Веса: ДЗ 20%, рубежка 30%, экзамен 50%
        double total = hw * 0.2 + mid * 0.3 + exam * 0.5;

        String grade = total >= 90 ? "Отлично"
                : total >= 75 ? "Хорошо"
                : total >= 50 ? "Удовлетворительно"
                : "Не сдал";
        String exempt = exam >= 50 ? "экзамен сдан" : "экзамен НЕ сдан";

        System.out.printf("Итоговый балл: %.2f%n", total);
        System.out.println("Оценка: " + grade);
        System.out.println("Статус: " + exempt);
    }

    // ===================== Дополнительное задание =====================

    static void advancedTask() {
        System.out.println("--- ДОП. ЗАДАНИЕ: отчёт по успеваемости студента ---");
        final int SUBJECTS = 5;
        final double PASS = 50;

        String fio = readString("ФИО студента: ");
        double[] grades = new double[SUBJECTS];

        double sum = 0;
        double min = Double.MAX_VALUE;
        double max = -Double.MAX_VALUE;
        int passedCount = 0;
        boolean hasFail = false;

        for (int i = 0; i < SUBJECTS; i++) {
            double g;
            do {
                g = readDouble("Оценка по предмету " + (i + 1) + " (0-100): ");
                if (g < 0 || g > 100) {
                    System.out.println("  Оценка должна быть от 0 до 100!");
                }
            } while (g < 0 || g > 100);

            grades[i] = g;
            sum += g;
            min = g < min ? g : min;
            max = g > max ? g : max;
            if (g >= PASS) {
                passedCount++;
            } else {
                hasFail = true;
            }
        }

        double avg = sum / SUBJECTS;
        double successRate = (double) passedCount / SUBJECTS * 100;

        String status;
        if (hasFail) {
            status = "Не сдал";
        } else if (avg >= 90) {
            status = "Отлично";
        } else if (avg >= 75) {
            status = "Хорошо";
        } else {
            status = "Удовлетворительно";
        }

        // Стипендия: только если нет неудовлетворительных оценок
        double scholarship = 0;
        if (!hasFail && avg >= 90) {
            scholarship = 50000;
        } else if (!hasFail && avg >= 75) {
            scholarship = 35000;
        }

        System.out.println("\n============ ИТОГОВЫЙ ОТЧЁТ ============");
        System.out.println("Студент: " + fio);
        System.out.print("Оценки: ");
        for (double g : grades) {
            System.out.print(g + "  ");
        }
        System.out.println();
        System.out.printf("Сумма оценок: %.1f%n", sum);
        System.out.printf("Средний балл: %.2f%n", avg);
        System.out.printf("Минимальная оценка: %.1f%n", min);
        System.out.printf("Максимальная оценка: %.1f%n", max);
        System.out.printf("Процент успеваемости: %.0f%% (%d из %d предметов сдано)%n",
                successRate, passedCount, SUBJECTS);
        System.out.println("Неудовлетворительные оценки: " + (hasFail ? "есть" : "нет"));
        System.out.println("Статус: " + status);
        System.out.printf("Стипендия: %.0f тг%n", scholarship);
        System.out.println("========================================");
    }
}
