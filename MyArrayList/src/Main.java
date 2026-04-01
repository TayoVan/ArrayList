import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MyArrayList list = new MyArrayList();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println(" Лабораторна робота №7: Власна колекція (Варіант 20)");
        System.out.println("Тип структури: Linked ArrayList (Ланцюжок масивів)");
        System.out.println("Розмір одного блоку: 5 елементів");

        while (running) {
            System.out.println("\nОберіть дію:");
            System.out.println("1. Додати елемент в кінець");
            System.out.println("2. Додати елемент за індексом");
            System.out.println("3. Отримати елемент за індексом");
            System.out.println("4. Видалити елемент за індексом");
            System.out.println("5. Показати метрики (Size & Capacity)");
            System.out.println("6. Вивести весь список");
            System.out.println("7. Очистити список");
            System.out.println("0. Вихід");
            System.out.print("Ваш вибір: ");

            int choice = -1;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Помилка: Введіть число від 0 до 7.");
                scanner.nextLine();
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Введіть значення елемента: ");
                        String valEnd = scanner.nextLine();
                        list.add(valEnd);
                        System.out.println("Додано успішно.");
                        break;

                    case 2:
                        System.out.print("Введіть індекс: ");
                        int idxAdd = Integer.parseInt(scanner.nextLine());
                        System.out.print("Введіть значення: ");
                        String valIdx = scanner.nextLine();
                        list.addAt(idxAdd, valIdx);
                        System.out.println("Додано успішно.");
                        break;

                    case 3:
                        System.out.print("Введіть індекс: ");
                        int idxGet = Integer.parseInt(scanner.nextLine());
                        Object result = list.get(idxGet);
                        System.out.println("Значення за індексом " + idxGet + ": " + result);
                        break;

                    case 4:
                        System.out.print("Введіть індекс для видалення: ");
                        int idxRem = Integer.parseInt(scanner.nextLine());
                        list.remove(idxRem);
                        System.out.println("Видалено успішно.");
                        break;

                    case 5:
                        System.out.println("Метрики структури:");
                        System.out.println("- Поточний розмір (Size): " + list.size());
                        System.out.println("- Загальна місткість (Capacity): " + list.capacity());
                        break;

                    case 6:
                        list.print();
                        break;

                    case 7:
                        list.clear();
                        System.out.println("Список очищено.");
                        break;

                    case 0:
                        running = false;
                        System.out.println("Програма завершена.");
                        break;

                    default:
                        System.out.println("Невірний пункт меню.");
                }
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Помилка: Індекс виходить за межі списку!");
            } catch (NumberFormatException e) {
                System.out.println("Помилка: Введіть коректне число для індексу.");
            }
        }
        scanner.close();
    }
}