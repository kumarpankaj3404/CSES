import java.util.*;
public class Weird{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long num = sc.nextInt();
        while(num != 1){
            System.out.printf("%d ", num);
            if(num%2 == 0){
                num /= 2;
            }else{
                num = (num * 3) + 1;
            }
        }
        System.out.printf("%d", num);
    }
}