import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static String[] tasks = new String[100];
    private static boolean[] completed = new boolean[100];
    private static int taskCount = 0;

    public static void main(String[] args) {


        while (true) {
            showMenu();

            if (!scanner.hasNextInt()) {
                System.out.println("Пожалуйста, введите число (0, 1, 2, 3 или 4).");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) {
                System.out.println("До свидания!");
                break;
            } else if (choice == 1) {
                addTask();
            } else if (choice == 2) {
                showTasks();
            } else if (choice == 3) {
                deleteTask();
            } else if (choice == 4) {
                markTaskCompleted();
            } else {
                System.out.println("Неверный выбор, попробуйте снова.");
            }
        }
        scanner.close();
    }

    public static void showMenu() {
        System.out.println("\n--- МЕНЮ ---");
        System.out.println("1. Добавить задачу");
        System.out.println("2. Показать задачи");
        System.out.println("3. Удалить задачу");
        System.out.println("4. Отметить задачу как выполненную");
        System.out.println("0. Выход");
        System.out.print("Выбери действие: ");

    }

    public static void showTasks() {

        if (taskCount == 0) { //если
            System.out.println("Список задач пуст");

        } else { //иначе
            System.out.println("Ваши задачи");

            for (int i = 0; i < taskCount; i++) {
                if (completed[i]) {
                    System.out.println((i + 1) + ". " + "[X] " + tasks[i]);
                } else {
                    System.out.println((i + 1) + ". " + "[ ] " + tasks[i]);
                }
            }
        }
    }

    public static void deleteTask() {
        System.out.println("Введите номер задачи для удаления:");

        if (!scanner.hasNextInt()) {
            System.out.println("Пожалуйста, введите число.");
            scanner.next();
            return;
        }

        int taskNumber = scanner.nextInt();
        scanner.nextLine();

        if (taskNumber < 1 || taskNumber > taskCount) {
            System.out.println("Такой задачи не существует.");
            return;
        }

        int index = taskNumber - 1;
        String deletedTask = tasks[index];
        for (int i = index; i < taskCount - 1; i++) {
            tasks[i] = tasks[i + 1];
            completed[i] = completed[i + 1];
        }
        taskCount--;
        tasks[taskCount] = null;
        completed[taskCount] = false;
        System.out.println("Задача \"" + deletedTask + "\" успешно удалена!");
    }

    public static void addTask() {

        if (taskCount == 100) {
            System.out.println("Список задач полный. Добавить задачу нельзя.");
            return;
        }
        System.out.println("Введите описание задачи:");
        String newTask = scanner.nextLine();
        tasks[taskCount] = newTask;
        completed[taskCount] = false;
        taskCount++;
        System.out.println("Задача добавлена!");
    }

    public static void markTaskCompleted() {
        System.out.println("Введите номер задачи, которую нужно отметить как выполненную:");
        if (!scanner.hasNextInt()) {
            System.out.println("Пожалуйста, введите число.");
            scanner.next();
            return;
        }

        int taskNumber = scanner.nextInt();
        scanner.nextLine();

        if (taskNumber < 1 || taskNumber > taskCount) {
            System.out.println("Такой задачи не существует.");
            return;
        }

        int index = taskNumber - 1;
        if (completed[index]) {
            System.out.println("Задача уже отмечена как выполненная!");
            return;
        }
        String completedTask = tasks[index];
        completed[index] = true;
        System.out.println("Задача \"" + completedTask + "\" отмечена как выполненная!");
        }
    }

