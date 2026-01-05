import java.util.Scanner;
public class BreakStatementDemo {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println("Breaking at " + i);
                break; 
            }
            System.out.println("i = " + i);
        }
    }
}
