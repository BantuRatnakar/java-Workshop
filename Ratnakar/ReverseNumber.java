import java.util.*;
public class ReverseNumber {
    public static void main(String args []){
        Scanner sc =new Scanner(System.in);
        System.out.print("enter the number:");
        int num=sc.nextInt();
        int rev=0;
        int rem=0;
        while(0<num){
            rem=num%10;
            rev=rev*10+rem;
            num=num/10;
        } 
        System.out.println(rev);  

    }
    
}
