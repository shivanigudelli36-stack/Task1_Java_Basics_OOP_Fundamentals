import java.util.Scanner;

public class LoopConditionEx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter marks of Student " + i + ": ");
            int marks = sc.nextInt();
            if (marks >= 35) {
                System.out.println("Pass");
            } else {
                System.out.println("Fail");
            }
        }
        sc.close();
    }
}
