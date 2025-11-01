class Employee {
    String name;
    double salary;

    public void work() {
    System.out.println(name + " работает");
    }
}

// Менеджер
class Manager extends Employee {
    public void work() {
    System.out.println(name + " управляет командой разработки");
    }
}

// Разработчик
class Developer extends Employee {
    public void work() {
    System.out.println(name + " пишет код ПО");
    }
}


abstract class Shape {
    public abstract void draw();
}

// Круг
class Circle extends Shape {
    public void draw() {
    System.out.println("Рисую круг");
    }
}

// Прямоугольник
class Rectangle extends Shape {
    public void draw() {
    System.out.println("Рисую прямоугольник");
    }
}