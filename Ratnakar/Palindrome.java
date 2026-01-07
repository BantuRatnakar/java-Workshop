import java.util.*;
public class Palindrome {
    public static void main(String args []){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the string :");
        String str=sc.next();
        int len=str.length();
        String rev="";
        for(int i=len-1;i>=0;i--){
            rev=rev+str.charAt(i);
        }
        if(str.equals(rev)){
            System.out.print("the given word is palindrome");
        }
        else{
            System.out.print("the give word is not palindrome");
        }
    }
    
}
