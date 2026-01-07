import java.util.*;
public class Fact {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num =sc.nextInt();
        Boolean isprime=false;
        if (num<=1){
            System.out.println("It is not a prime");
        }
        else{
            for(int i=2;i<=num/2;i++){
                if(num%i==0){
                    isprime=true;
                }
            }
        }
        if(!isprime){
            System.out.println(num+"it is a prime");
        }
        else{
            System.out.println(num+"it is not a prime");
        }    
        
       
        }
}
