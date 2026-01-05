import java.util.Scanner;
public class FloatToFraction {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
System.out.print("Enter a floating-point number: ");
double num = scanner.nextDouble();
FractionConverter converter = new FractionConverter();
System.out.println("The equivalent fraction is: " + converter.floatToFraction(num));
}
}
class FractionConverter {
public String floatToFraction(double num) {
int denominator = 1;
while (num != (int) num) {
num *= 10;
denominator *= 10;
}
int numerator = (int) num;
int gcd = gcd(numerator, denominator);
return (numerator / gcd) + "/" + (denominator / gcd);
}
private int gcd(int a, int b) {
if (b == 0) {
return a;
}
return gcd(b, a % b);
}
}
