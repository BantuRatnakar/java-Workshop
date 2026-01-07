import java.util.*;
public class UpperCase{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String ch = sc.next();
        int len = ch.length();
        for( int i=0;i<len;i++){
            if(ch.charAt(i) >= 'A' && ch.charAt(i) <= 'Z'){
                System.out.print((char)(ch.charAt(i)+32));
            } 
            else if(ch.charAt(i)>='a'&& ch.charAt(i)<='z'){
                System.out.print((char)((int)ch.charAt(i) -32));
            }
            else{
                System.out.print(ch.charAt(i));
            }
        }
    }
}    

        
    
