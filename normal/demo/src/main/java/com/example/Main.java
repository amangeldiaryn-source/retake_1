package com.example;

import java.util.Scanner;
//Слишком часто Рик, члишком часто. Это очень много, признаю работал с ии, но без него никак. Во первых Idea почему то не работает с базой данных, а потом нужно было настрайвать Студио код. Потом оказываеться у меня в джава почему то(??? Как и почему?) 8 версия, хотя у меня есть 21 версия джавы. А еще настройки, обновление, создание таблиц и так далее. Потом Пришлось взять макет по DBconnection7, и соноваясь на нем создовать свой код
public class Main {
    private static Library library;
    private static Scanner scanner;

    public static void main(String[] args) {
        library = new Library("Нарынская библиотека");
        scanner = new Scanner(System.in);
        initializeDemoData();
        displayMenu();

        boolean running = true;
        while (running) {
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
        System.out.println("0. Выход");
        System.out.println("========================================");
    }

    private static void initializeDemoData() {
        library.addBook(new Book("Война и мир", "Лев Толстой", "йоу-наруто", true, 1860));
        library.addBook(new Book("Преступление и наказание", "Федор Достоевский", "Узмаки", true, 1752));
        library.addBook(new Book("Абай жолы", "Мұһтар Әуезов", "рэпчик мой не тот", false, 1967));
        library.addBook(new Book("Біржан сал мен Сара", "Народный, шежіре", "но мне всеж", true, -1));

        Reader r1 = new Reader("Арын Амангелді", 1001, "+7-999-123-4567");
        Reader r2 = new Reader("Уалихан Ибадула", 1002, "+7-999-234-5678");
        Staff s1 = new Staff("Ерлан Алтаев", 2001, "+7-999-345-6789", "Библиотекарь");
        Staff s2 = new Staff("Бағлан Амангелді", 2002, "+7-999-456-7890", "Администратор");

        library.addMember(r1);
        library.addMember(r2);
        library.addMember(s1);
        library.addMember(s2);

        System.out.println("Демонстрационные данные загружены.\n");
    }

    private static void addBook() {
        System.out.println("\n--- Добавление книги ---");
        scanner.nextLine();

        System.out.print("Введите название: ");
        String title = scanner.nextLine();

        System.out.print("Введите автора: ");
        String author = scanner.nextLine();

        System.out.print("Введите ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Введите год издания: ");
        int year = getIntInput("");

        System.out.print("Книга доступна? (true/false): ");
        boolean available = scanner.nextBoolean();

        library.addBook(title, author, isbn, available, year);
    }

    private static void addMember() {
        System.out.println("\n--- Регистрация пользователя ---");
        scanner.nextLine();

        System.out.print("Введите имя: ");
        String name = scanner.nextLine();

        System.out.print("Введите ID: ");
        int id = getIntInput("");

        System.out.print("Введите телефон: ");
        String phone = scanner.nextLine();

        System.out.print("Введите роль (Читатель/Библиотекарь/Администратор): ");
        String role = scanner.nextLine();

        Member member;
        if (role.equalsIgnoreCase("Читатель")) {
            member = new Reader(name, id, phone);
        } else {
            member = new Staff(name, id, phone, role);
        }

        library.addMember(member);
        library.addMembertoDB(member);
    }

    private static void findBookByTitle() {
        System.out.println("\n--- Поиск книги ---");
        scanner.nextLine();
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
        scanner.nextLine();

        System.out.print("Введите ID читателя: ");
        int readerId = getIntInput("");

        Reader reader = null;
        for (Member member : library.getMembers()) {
            if (member.getId() == readerId && member instanceof Reader) {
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
        System.out.print("Введите ID читателя: ");
        int readerId = getIntInput("");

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
        System.out.print("Введите ID сотрудника: ");
        int staffId = getIntInput("");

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
        scanner.nextLine();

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
            if (book.toString().contains(isbn)) {
                return book;
            }
        }
        return null;
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Пожалуйста, введите целое число.");
                scanner.nextLine();
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextDouble();
            } catch (Exception e) {
                System.out.println("Пожалуйста, введите число.");
                scanner.nextLine();
            }
        }
    }
}