import java.util.Scanner;
public class MissingNumber{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long num = sc.nextInt();
        long expected = (num*(num+1)) / 2;
        while(num-- >  1){
            int n = sc.nextInt();
             expected -= n;
        }
        System.out.println(expected);

    }
}