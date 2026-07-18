package com.example;

import java.net.HttpURLConnection;
import java.util.Scanner;

//import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.context.ConfigurableApplicationContext;
//import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URI;

@SpringBootApplication
public class Main {
    private static Library library;
    private static Scanner scanner;
    private static String[] savedArgs;

    public static void main(String[] args) {
        library = new Library("Нарынская библиотека");
        scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Выберите опцию: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    addMember();
                    break;
                case 3:
                    findBookByTitle();
                    break;
                case 4:
                    library.showAvailableBooks();
                    break;
                case 5:
                    library.showAllBooks();
                    break;
                case 6:
                    library.showAllMembers();
                    break;
                case 7:
                    sortBooksByAuthor();
                    break;
                case 8:
                    takeBook();
                    break;
                case 9:
                    displayBorrowedBooks();
                    break;
                case 10:
                    staffScheduleMenu();
                    break;
                case 11:
                    compareBooks();
                    break;
                case 12:
                    startRestApi();
                    break;
                case 0:
                    System.out.println("До свидания!");
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n========= БИБЛИОТЕЧНАЯ СИСТЕМА =========");
        System.out.println("1. Добавить книгу");
        System.out.println("2. Зарегистрировать пользователя");
        System.out.println("3. Найти книгу по названию");
        System.out.println("4. Показать свободные книги");
        System.out.println("5. Показать все книги");
        System.out.println("6. Показать всех пользователей");
        System.out.println("7. Сортировать книги по автору");
        System.out.println("8. Взять книгу (читатель)");
        System.out.println("9. Показать книги читателя");
        System.out.println("10. Управление расписанием сотрудника");
        System.out.println("11. Сравнить две книги");
        System.out.println("12. ЗАПУСТИТЬ REST API ВЕБ-СЕРВИС (JSON) <-- ");
        System.out.println("0. Выход");
        System.out.println("========================================");
    }

    

    private static void addBook() {
        System.out.println("\n--- Добавление книги ---");

        System.out.print("Введите название: ");
        String title = scanner.nextLine();

        System.out.print("Введите автора: ");
        String author = scanner.nextLine();

        System.out.print("Введите ISBN: ");
        String isbn = scanner.nextLine();

        int year = getIntInput("Введите год издания: ");

        boolean available = getBooleanInput("Книга доступна? (true/false): ");

        library.addBook(title, author, isbn, available, year);
    }

    private static void addMember() {
        System.out.println("\n--- Регистрация пользователя ---");

        System.out.print("Введите имя: ");
        String name = scanner.nextLine();

        int id = getIntInput("Введите ID: ");

        System.out.print("Введите телефон: ");
        String phone = scanner.nextLine();

        System.out.print("Введите роль (Reader/Librarian/Administrator): ");
        String role = scanner.nextLine();

        Member member;
        if (role.equalsIgnoreCase("Reader")) {
            member = new Reader(name, id, phone);
        } else {
            member = new Staff(name, id, phone, role);
        }

        library.addMember(member);
        library.addMembertoDB(member);
    }

    private static void findBookByTitle() {
        System.out.println("\n--- Поиск книги ---");
        System.out.print("Введите название книги: ");
        String title = scanner.nextLine();

        Book book = library.findBookByTitle(title);
        if (book != null) {
            System.out.println("Книга найдена:");
            book.displayInfo();
        } else {
            System.out.println("Книга не найдена.");
        }
    }

    private static void sortBooksByAuthor() {
        library.sortBooksByAuthor();
        library.showAllBooks();
    }

    private static void takeBook() {
        System.out.println("\n--- Взятие книги ---");

        int readerId = getIntInput("Введите ID читателя: ");

        Reader reader = null;
        for (Member member : library.getMembers()) {
            if (member.getId() == readerId && member.getRole().equals("Reader")) {
                reader = (Reader) member;
                break;
            }
        }

        if (reader == null) {
            System.out.println("Читатель с таким ID не найден.");
            return;
        }

        System.out.print("Введите название книги: ");
        String title = scanner.nextLine();

        Book book = library.findBookByTitle(title);
        if (book != null) {
            reader.takeBook(book);
            library.adduniqlist(reader, book);
        } else {
            System.out.println("Книга не найдена.");
        }
    }

    private static void displayBorrowedBooks() {
        System.out.println("\n--- Книги читателя ---");
        int readerId = getIntInput("Введите ID читателя: ");

        Reader reader = null;
        for (Member member : library.getMembers()) {
            if (member.getId() == readerId && member instanceof Reader) {
                reader = (Reader) member;
                break;
            }
        }

        if (reader != null) {
            reader.displayBorrowedBooks();
        } else {
            System.out.println("Читатель с таким ID не найден.");
        }
    }

    private static void staffScheduleMenu() {
        System.out.println("\n--- Управление расписанием сотрудника ---");
        int staffId = getIntInput("Введите ID сотрудника: ");

        Staff staff = null;
        for (Member member : library.getMembers()) {
            if (member.getId() == staffId && member instanceof Staff) {
                staff = (Staff) member;
                break;
            }
        }

        if (staff == null) {
            System.out.println("Сотрудник с таким ID не найден.");
            return;
        }

        boolean scheduleMenu = true;
        while (scheduleMenu) {
            System.out.println("\n--- Расписание сотрудника ---");
            staff.displaySchedule();
            System.out.println("\n1. Установить смену");
            System.out.println("2. Удалить смену");
            System.out.println("3. Вернуться в главное меню");

            int choice = getIntInput("Выберите опцию: ");

            switch (choice) {
                case 1:
                    int day = getIntInput("Введите день (0-6, 0=Понедельник): ");
                    double arrival = getDoubleInput("Введите время прихода (например, 9.0): ");
                    double departure = getDoubleInput("Введите время ухода (например, 18.0): ");
                    staff.setShift(day, arrival, departure);
                    library.adduniqlist(staff, day, arrival, departure);
                    System.out.println("Смена установлена.");
                    break;
                case 2:
                    int dayToRemove = getIntInput("Введите день для удаления (0-6): ");
                    staff.removeShift(dayToRemove);
                    System.out.println("Смена удалена локально.");
                    break;
                case 3:
                    scheduleMenu = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void compareBooks() {
        System.out.println("\n--- Сравнение книг ---");

        System.out.print("Введите ISBN первой книги: ");
        String isbn1 = scanner.nextLine();

        System.out.print("Введите ISBN второй книги: ");
        String isbn2 = scanner.nextLine();

        Book book1 = findBookByIsbn(isbn1);
        Book book2 = findBookByIsbn(isbn2);

        if (book1 != null && book2 != null) {
            if (book1.equals(book2)) {
                System.out.println("Книги одинаковы.");
            } else {
                System.out.println("Книги разные.");
            }
        } else {
            System.out.println("Одна или обе книги не найдены.");
        }
    }

    private static Book findBookByIsbn(String isbn) {
        for (Book book : library.getBooks()) {
            if (book.getIsbn().equalsIgnoreCase(isbn)) {
                return book;
            }
        }
        return null;
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите целое число.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Double.parseDouble(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите число (например, 9.0).");
            }
        }
    }

    private static boolean getBooleanInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("true")) return true;
            if (input.equals("false")) return false;
            System.out.println("Пожалуйста, введите 'true' или 'false'.");
        }
    }


    private static void startRestApi() {
    System.out.println("\n[REST API] Инициализация веб-сервиса...");
    try {
        Thread apiThread = new Thread(() -> {
            String[] argsToPass = (savedArgs != null) ? savedArgs : new String[0];
            SpringApplication.run(Main.class, argsToPass);
        });
        apiThread.setDaemon(true);
        apiThread.start();
        
        // Ждем запуска
        Thread.sleep(5000);
        
        // Проверяем через health-эндпоинт
        try {
            URL url = URI.create("http://localhost:8080/api/health").toURL();
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(2000);
            
            if (conn.getResponseCode() == 200) {
                System.out.println("✅ REST API работает!");
                System.out.println("📚 http://localhost:8080/api/books");
                System.out.println("👤 http://localhost:8080/api/members");
            }
        } catch (Exception e) {
            System.out.println("⏳ Сервер запускается, проверьте через минуту:");
            System.out.println("📚 http://localhost:8080/api/books");
        }
        
    } catch (Exception e) {
        System.err.println("❌ Ошибка: " + e.getMessage());
    }
}
}