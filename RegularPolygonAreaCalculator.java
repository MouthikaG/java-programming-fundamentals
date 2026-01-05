import java.util.Scanner;

public class Main13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of sides of the polygon: ");
        int numSides = scanner.nextInt();
        System.out.println("Enter the side length of the polygon: ");
        double sideLength = scanner.nextDouble();

        double area = (numSides * sideLength * sideLength) / (4 * Math.tan(Math.PI / numSides));

        System.out.println("Area of the polygon: " + area);
    }
}
