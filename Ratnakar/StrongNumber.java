import java.util.*;
public class StrongNumber {
    public static void main(String []args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the number:");
        int num=sc.nextInt();
        int a=num;
        int rem=0;
        int sum=0;
        while(num>0){
            rem=num%10;
            int fact=1;
            for(int i=1;i<=rem;i++){
            fact=fact*i;
            }
            sum+=fact;
            num=num/10;
        
        }
       if(a==sum){
            System.out.println("the given num is a strong num:");
        }
        else{
            System.out.print("the given num is a not a strong num");
        }
        
    
    
        
    }
}


