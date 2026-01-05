import java.util.Scanner;

public class HexagonAreaCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the side length of the hexagon: ");
        double sideLength = scanner.nextDouble();

        double area = (3 * Math.sqrt(3) / 2) * sideLength * sideLength;

        System.out.println("Area of the hexagon: " + area);
    }
}
