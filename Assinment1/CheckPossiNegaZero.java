import java.util.Scanner;

public class CheckPossiNegaZero {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number :");
        int no = sc.nextInt();

        if (no >= 0) {
            System.out.println(no > 0 ? "Positive" : "Zero");
        } else
            System.out.println("Negative");
    }
}
