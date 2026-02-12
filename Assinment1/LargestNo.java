import java.util.Scanner;

public class LargestNo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Three Number :");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        b = a > b ? a : b;
        b = c > b ? c : b;

        System.out.println("Laragest Number is : " + b);

    }

}
