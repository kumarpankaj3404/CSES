import java.util.Scanner;
public class Repetitoions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int l = 0;
        int ans = 0;
        for(int r = 1; r < str.length() ; r++){
            if(str.charAt(l) != str.charAt(r)){
                ans = Math.max(ans, (r - l));
                while(str.charAt(l) != str.charAt(r)){
                    l++;
                }
            }
        }
        ans = Math.max(ans, (str.length() - l));
        System.out.println(ans);
    }
}
