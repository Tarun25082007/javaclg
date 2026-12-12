
 abstract class Shape {
    public abstract double calculateArea();
    public void displayArea() {
        System.out.printf("The area of the shape is: %.2f\n", calculateArea());
    }
}
 class Circle extends Shape {
    double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}
 class Rectangle extends Shape {
    double length;
    double width;
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}public class absarea {
    public static void main(String[] args) {
        Shape myCircle = new Circle(5.0);
        System.out.print("Circle -> ");
        myCircle.displayArea();
        Shape myRectangle = new Rectangle(4.0, 6.0);
        System.out.print("Rectangle -> ");
        myRectangle.displayArea();
    }
}
