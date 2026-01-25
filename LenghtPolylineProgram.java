import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class LenghtPolylineProgram {
    static check check = new check();
    static Scanner scanner = new Scanner(System.in);

    public static class Point {
        private int x;
        private int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }
        public int getY() {
            return y;
        }
        public void setX(int x) {
            this.x = x;
        }
        public void setY(int y) {
            this.y = y;
        }

        public void move(int dx, int dy) {
            this.x += dx;
            this.y += dy;
        }

        // Метод для вычисления расстояния между двумя точками
        public double distanceTo(Point other) {
            int dx = this.x - other.x;
            int dy = this.y - other.y;
            return Math.sqrt(dx * dx + dy * dy);
        }

        @Override
        public String toString() {
            return "{" + x + ";" + y + "}";
        }

        public static Point fromKeyboard() {
            System.out.println("====================ВВОД ТОЧКИ==========================");
            int x = check.inputNum("Введите координату X: ");
            int y = check.inputNum("Введите координату Y: ");
            Point point = new Point(x, y);
            System.out.println("Создана точка: " + point);
            return point;
        }
    }

    public static class Polyline {
        private List<Point> points;

        public Polyline() {
            this.points = new ArrayList<>();
        }

        public Polyline(List<Point> points) {
            this.points = new ArrayList<>(points);
        }

        public Polyline(Point... points) {
            this.points = new ArrayList<>(Arrays.asList(points));
        }

        public List<Point> getPoints() {
            return points;
        }
        public Point getPoint(int index) {
            return points.get(index);
        }
        public int getPointCount() {
            return points.size();
        }

        // Методы добавления точек
        public void addPoint(Point point) {
            points.add(point);
        }

        public void addPoint(int x, int y) {
            points.add(new Point(x, y));
        }

        // Новый метод: добавление массива точек
        public void addPoints(Point... newPoints) {
            points.addAll(Arrays.asList(newPoints));
        }

        // Новый метод: добавление списка точек
        public void addPoints(List<Point> newPoints) {
            points.addAll(newPoints);
        }

        public void move(int dx, int dy) {
            for (Point point : points) {
                point.move(dx, dy);
            }
        }

        public Point getFirstPoint() {
            return points.get(0);
        }

        public Point getLastPoint() {
            return points.get(points.size() - 1);
        }

        //вычисление общей длины ломаной
        public double getLength() {
            if (points.size() < 2) {
                return 0.0;
            }

            double totalLength = 0.0;
            for (int i = 0; i < points.size() - 1; i++) {
                Point current = points.get(i);
                Point next = points.get(i + 1);
                totalLength += current.distanceTo(next);
            }
            return totalLength;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder("Линия [");
            for (int i = 0; i < points.size(); i++) {
                sb.append(points.get(i));
                if (i < points.size() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }

        public static Polyline fromKeyboard() {
            System.out.println("===============СОЗДАНИЕ ЛОМАНОЙ ЛИНИИ===================");
            Polyline polyline = new Polyline();

            int pointCount = check.inputNum("Введите количество точек в ломаной: ");
            while (pointCount < 2) {
                System.out.println("Ломаная должна содержать минимум 2 точки!");
                pointCount = check.inputNum("Введите количество точек в ломаной: ");
            }

            for (int i = 0; i < pointCount; i++) {
                System.out.println("Точка " + (i + 1) + " из " + pointCount + ":");
                Point point = Point.fromKeyboard();
                polyline.addPoint(point);
            }

            System.out.println("Создана ломаная: " + polyline);
            return polyline;
        }
    }

    public static class PolylineManager {
        private List<Polyline> polylines;

        public PolylineManager() {
            this.polylines = new ArrayList<>();
        }

        public void showMenu() {
            System.out.println("================МЕНЮ УПРАВЛЕНИЯ ЛОМАНЫМИ================");
            System.out.println("1. Создать новую ломаную");
            System.out.println("2. Показать все ломаные");
            System.out.println("3. Сдвинуть все ломаные");
            System.out.println("4. Добавить точки к ломаной");
            System.out.println("5. Показать длину ломаной");
            System.out.println("6. Выполнить задание");
            System.out.println("7. Выход");
            System.out.print("Выберите действие (1-7): ");
        }

        public void createNewPolyline() {
            Polyline polyline = Polyline.fromKeyboard();
            polylines.add(polyline);
            System.out.println("Ломаная добавлена в список");
        }

        public void displayAllPolylines() {
            System.out.println("=================СПИСОК ВСЕХ ЛОМАНЫХ====================");
            if (polylines.isEmpty()) {
                System.out.println("Список ломаных пуст");
                return;
            }
            for (int i = 0; i < polylines.size(); i++) {
                System.out.println((i + 1) + ". " + polylines.get(i));
            }
        }

        public void moveAllPolylines() {
            if (polylines.isEmpty()) {
                System.out.println("Нет ломаных для сдвига");
                return;
            }
            System.out.println("=================СДВИГ ВСЕХ ЛОМАНЫХ=====================");
            int dx = check.inputNum("Введите сдвиг по X: ");
            int dy = check.inputNum("Введите сдвиг по Y: ");
            for (Polyline polyline : polylines) {
                polyline.move(dx, dy);
            }
            System.out.println("Все ломаные сдвинуты на (" + dx + ", " + dy + ")");
        }

        // Добавление точек к существующей ломаной
        public void addPointsToPolyline() {
            if (polylines.isEmpty()) {
                System.out.println("Нет ломаных для добавления точек");
                return;
            }

            System.out.println("Выберите ломаную:");
            for (int i = 0; i < polylines.size(); i++) {
                System.out.println((i + 1) + ". " + polylines.get(i));
            }

            int polylineIndex = check.inputNum("Номер ломаной: ") - 1;
            if (polylineIndex < 0 || polylineIndex >= polylines.size()) {
                System.out.println("Неверный номер ломаной");
                return;
            }

            Polyline polyline = polylines.get(polylineIndex);
            int pointCount = check.inputNum("Сколько точек добавить: ");

            for (int i = 0; i < pointCount; i++) {
                System.out.println("Точка " + (i + 1) + " из " + pointCount + ":");
                Point point = Point.fromKeyboard();
                polyline.addPoint(point);
            }

            System.out.println("Точки добавлены. Новая ломаная: " + polyline);
        }

        // Показ длины ломаной
        public void showPolylineLength() {
            if (polylines.isEmpty()) {
                System.out.println("Нет ломаных для вычисления длины");
                return;
            }

            System.out.println("Выберите ломаную:");
            for (int i = 0; i < polylines.size(); i++) {
                System.out.println((i + 1) + ". " + polylines.get(i));
            }

            int polylineIndex = check.inputNum("Номер ломаной: ") - 1;
            if (polylineIndex < 0 || polylineIndex >= polylines.size()) {
                System.out.println("Неверный номер ломаной");
                return;
            }

            Polyline polyline = polylines.get(polylineIndex);
            double length = polyline.getLength();
            System.out.println("Длина ломаной: " + String.format("%.2f", length));
        }

        public void executeTask() {
            System.out.println("===================ВЫПОЛНЕНИЕ ЗАДАНИЯ====================");

            // 1. Создать Ломаную, проходящую через точки {1;5}, {2;8}, {5;3}
            System.out.println("1. Создание ломаной через точки {1;5}, {2;8}, {5;3}:");
            Polyline polyline = new Polyline(
                    new Point(1, 5),
                    new Point(2, 8),
                    new Point(5, 3)
            );
            polylines.add(polyline);
            System.out.println("Создана ломаная: " + polyline);

            // 2. Вывести на экран её длину
            System.out.println("\n2. Длина ломаной: " + String.format("%.2f", polyline.getLength()));

            // 3. Добавить точки {5;15}, {8;10}
            System.out.println("\n3. Добавление точек {5;15}, {8;10}:");
            polyline.addPoints(
                    new Point(5, 15),
                    new Point(8, 10)
            );
            System.out.println("Обновленная ломаная: " + polyline);

            // 4. Снова вывести на экран длину Ломаной
            System.out.println("\n4. Новая длина ломаной: " + String.format("%.2f", polyline.getLength()));
        }

        public void run() {
            System.out.println("==========ПРОГРАММА ДЛЯ РАБОТЫ С ЛОМАНЫМИ ЛИНИЯМИ==========");

            boolean running = true;
            while (running) {
                showMenu();
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        createNewPolyline();
                        break;
                    case "2":
                        displayAllPolylines();
                        break;
                    case "3":
                        moveAllPolylines();
                        break;
                    case "4":
                        addPointsToPolyline();
                        break;
                    case "5":
                        showPolylineLength();
                        break;
                    case "6":
                        executeTask();
                        break;
                    case "7":
                        running = false;
                        System.out.println("Выход из программы");
                        break;
                    default:
                        System.out.println("Неверный выбор. Введите число от 1 до 7");
                }
            }
            scanner.close();
        }
    }
}
