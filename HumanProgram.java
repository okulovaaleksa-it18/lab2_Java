import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HumanProgram {

    // Класс Имя (из задачи 1.3)
    public static class Name {
        private String lastName;
        private String firstName;
        private String middleName;

        static check check = new check();

        public Name(String lastName, String firstName, String middleName) {
            this.lastName = lastName;
            this.firstName = firstName;
            this.middleName = middleName;
        }

        public Name() {
        }

        // Геттеры
        public String getLastName() {
            return lastName;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getMiddleName() {
            return middleName;
        }

        // Сеттеры
        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public void setMiddleName(String middleName) {
            this.middleName = middleName;
        }

        @Override
        public String toString() {
            StringBuilder result = new StringBuilder();

            if (check.isSet(lastName)) {
                result.append(lastName);
            }

            if (check.isSet(firstName)) {
                if (result.length() > 0) {
                    result.append(" ");
                }
                result.append(firstName);
            }

            if (check.isSet(middleName)) {
                if (result.length() > 0) {
                    result.append(" ");
                }
                result.append(middleName);
            }

            return result.toString();
        }

        //создание имени с клавиатуры
        public static Name fromKeyboard(Scanner scanner) {
            Name name = new Name();

            System.out.println("===============ВВОД ИМЕНИ==================");

            // Ввод фамилии
            while(true) {
                System.out.print("Введите фамилию (Enter - пропустить): ");
                String lastName = scanner.nextLine().trim();
                if (lastName.isEmpty()) {
                    break;
                }
                if (check.checkField(lastName)){
                    name.lastName = lastName;
                    break;
                }
            }

            // Ввод имени
            while(true) {
                System.out.print("Введите имя (Enter - пропустить): ");
                String firstName = scanner.nextLine().trim();
                if (!firstName.isEmpty()) {
                    name.setFirstName(firstName);
                }
                if (check.checkField(firstName)){
                    name.firstName = firstName;
                    break;
                }
            }

            // Ввод отчества
            while(true) {
                System.out.print("Введите отчество (Enter - пропустить): ");
                String middleName = scanner.nextLine().trim();
                if (!middleName.isEmpty()) {
                    name.setMiddleName(middleName);
                }
                if (check.checkField(middleName)){
                    name.middleName = middleName;
                    break;
                }
            }

            // Проверка, что введено хотя бы одно поле
            if (!name.check.isSet(name.lastName) && !name.check.isSet(name.firstName) && !name.check.isSet(name.middleName)) {
                System.out.println("Ошибка: не введено ни одного поля");
                return null;
            }

            System.out.println("Создано имя: " + name);
            return name;
        }
    }

    // Класс Человек
    public static class Human {
        private Name name;
        private int height;

        // Конструкторы
        public Human() {}

        public Human(Name name, int height) {
            this.name = name;
            this.height = height;
        }

        // Геттеры
        public Name getName() {
            return name;
        }

        public int getHeight() {
            return height;
        }

        // Сеттеры
        public void setName(Name name) {
            this.name = name;
        }

        public void setHeight(int height) {
            this.height = height;
        }

        @Override
        public String toString() {
            return name + ", рост: " + height;
        }

        // созданиe человека с клавиатуры
        public static Human fromKeyboard(Scanner scanner) {
            System.out.println("=================ВВОД ДАННЫХ ЧЕЛОВЕКА=================");

            // Создаем имя
            Name name = Name.fromKeyboard(scanner);
            if (name == null) {
                return null;
            }

            // Ввод роста
            int height = check.inputNum("Введите рост (целое число): ");

            // Проверка, что рост положительный
            while (height <= 0) {
                System.out.println("Рост должен быть положительным числом");
                height = check.inputNum("Введите рост (целое число): ");
            }

            Human human = new Human(name, height);
            System.out.println("Создан человек: " + human);
            return human;
        }
    }

    // Класс для управления людьми
    public static class HumanManager {
        private List<Human> humans;
        private Scanner scanner;

        public HumanManager() {
            this.humans = new ArrayList<>();
            this.scanner = new Scanner(System.in);
            initializeSampleData();
        }

        // Начальные данные
        private void initializeSampleData() {
            Name name1 = new Name(null, "Клеопатра", null);
            Name name2 = new Name("Пушкин", "Александр", "Сергеевич");
            Name name3 = new Name("Маяковский", "Владимир", null);

            humans.add(new Human(name1, 152));
            humans.add(new Human(name2, 167));
            humans.add(new Human(name3, 189));
        }

        //меню
        public void showMenu() {
            System.out.println("====================МЕНЮ УПРАВЛЕНИЯ===================");
            System.out.println("1. Добавить нового человека");
            System.out.println("2. Вывести всех людей");
            System.out.println("3. Выход");
            System.out.print("Выберите действие (1-3): ");
        }

        // Добавить нового человека
        public void addNewHuman() {
            Human newHuman = Human.fromKeyboard(scanner);
            if (newHuman != null) {
                humans.add(newHuman);
                System.out.println("Человек добавлен в список");
            }
        }

        // Показать всех людей
        public void displayAllHumans() {
            System.out.println("\n==================СПИСОК ВСЕХ ЛЮДЕЙ====================");

            if (humans.isEmpty()) {
                System.out.println("Список людей пуст");
                return;
            }

            for (int i = 0; i < humans.size(); i++) {
                System.out.println((i + 1) + ". " + humans.get(i));
            }

            System.out.println("Всего людей: " + humans.size());
        }

        public void run() {
            System.out.println("=============ПРОГРАММА ДЛЯ РАБОТЫ С ЛЮДЬМИ==============");

            boolean running = true;

            while (running) {
                showMenu();
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        addNewHuman();
                        break;
                    case "2":
                        displayAllHumans();
                        break;
                    case "3":
                        running = false;
                        System.out.println("Выход из программы");
                        break;
                    default:
                        System.out.println("Неверный выбор. Введите 1, 2 или 3");
                }
            }

            scanner.close();
        }
    }
}
