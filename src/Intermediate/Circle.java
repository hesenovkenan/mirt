package Intermediate;

public class Circle {
double radius;

    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                '}';
    }

    public Circle(double radius) {
        this.radius = radius;


    }
    double calculateArea(){
        return Math.PI * radius * radius;
    }
}

