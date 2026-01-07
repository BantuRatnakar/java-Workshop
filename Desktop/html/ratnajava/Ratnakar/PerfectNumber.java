import java.util.*;
public class PerfectNumber {
    public static void main(String args []){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the number:");
        int num=sc.nextInt();
        int a=num;
        int sum=0;
        for(int i=1;i<num;i++){
            if(num%i==0){
                sum=sum+i;
            }
        }
        if(a==sum){
            System.out.print("the given num is perfect number:");
        }
        else{
            System.out.print("the given num is not a perfect number");
        }


    }
    
}
