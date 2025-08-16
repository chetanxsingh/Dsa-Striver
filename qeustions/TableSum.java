
import java.util.Scanner;

public class TableSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int table = 0;
        int sum = 0;

        System.out.print("enter number:");

        n = sc.nextInt();

        for (int i = 1; i <= 10; i++){
            table =  n*i;
            System.out.print(table + " ");
            sum = sum + table;

          
        }
        System.out.println("\nsum is : " + sum);

    }
}
