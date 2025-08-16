
import java.util.Scanner;

public class sumallprime {
   public static int sumallprime(int n){
    int sum = 0;
    for (int i = 2; i < n; i++) {
     boolean isPrime = true;

     if(i <= 1){
        isPrime = false;
     }else{
        for(int j = 2; j <= Math.sqrt(i); j++){
            if(i % j == 0){
                isPrime = false;
                break;
            }
        }
     }
     if(isPrime){
        sum += i;
     }
        
    }
    return sum;
   }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N: ");
        int n = sc.nextInt();

        System.out.println("output: "+ sumallprime(n));
    }
}
