public class ShapeDemo {
    public static void printAreas(Shape[] shapes) {
        for (Shape shape : shapes) {
            System.out.println(shape + " area = " + shape.getArea());
        }
    }

    public static Shape largest(Shape[] shapes) {
        Shape largestShape = shapes[0];
        for (Shape shape : shapes) {
            if (shape.getArea() > largestShape.getArea()) {
                largestShape = shape;
            }
        }
        return largestShape;
    }

    public static void main(String[] args) {
        try {
            Shape[] shapes = new Shape[3];
            shapes[0] = new Circle("red", true, 5.0);
            shapes[1] = new Rectangle(4.0, 6.0);
            shapes[2] = new Triangle(3.0, 4.0, 5.0);

            printAreas(shapes);
            System.out.println("Largest shape: " + largest(shapes));

            Shape invalid = new Triangle(1.0, 2.0, 10.0);
        } catch (InvalidShapeException e) {
            System.out.println("Invalid shape error: " + e.getMessage());
        }
    }
}
