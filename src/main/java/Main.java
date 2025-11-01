public class Main {
    public static void main(String[] args) {
        System.out.println("Сотрудники:");

        Manager manager = new Manager();
        manager.name = "Мария";
        manager.salary = 150000;
        manager.work();
        System.out.println("Зарплата: " + manager.salary + " руб.");

        Developer developer = new Developer();
        developer.name = "Иван";
        developer.salary = 130000;
        developer.work();
        System.out.println("Зарплата: " + developer.salary + " руб.");

        System.out.println("\nФигуры:");

        Shape circle = new Circle();
        circle.draw();

        Shape rectangle = new Rectangle();
        rectangle.draw();
    }
}
