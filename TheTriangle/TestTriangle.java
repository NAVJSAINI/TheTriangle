import java.util.Scanner;


public class TestTriangle {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side1: ");
        double side1 = input.nextDouble();

        System.out.print("Enter side2: ");
        double side2 = input.nextDouble();

        System.out.print("Enter side3: ");
        double side3 = input.nextDouble();

        System.out.print("Enter color: ");
        String color =  input.next();

        System.out.print("is the triangle filled? (true/false): ");
        boolean filled = input.nextBoolean();

        Triangle triangle = new Triangle(side1, side2, side3);
        triangle.setColor(color);
        triangle.setFilled(filled);

        System.out.println(triangle.toString());
        System.out.println("Area: " + triangle.getArea());
        System.out.println("Perimeter: " +triangle.getPerimeter());
        System.out.println("color: "+ triangle.getColor());
        System.out.println("Filled: " + triangle.isFilled());

    }
}
