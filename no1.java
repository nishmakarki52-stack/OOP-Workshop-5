public class no1 {

    public static void main(String[] args) {
        Quadrilateral q = new Quadrilateral();
        q.calculateArea();
        q.calculatePerimeter();
    }
}

abstract class Shape {
    abstract void calculateArea();
    abstract void calculatePerimeter();
}

class Quadrilateral extends Shape {
    int length = 5;
    int breadth = 4;

    void calculateArea() {
        System.out.println("Area = " + (length * breadth));
    }

    void calculatePerimeter() {
        System.out.println("Perimeter = " + (2 * (length + breadth)));
    }
}