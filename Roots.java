import java.util.*;
import java.lang.Math;
public class Roots{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the value of a:");
        int a=sc.nextInt();
        System.out.print("Enter the value of b:");
        int b=sc.nextInt();
        System.out.print("Enter the value of c:");
        int c=sc.nextInt();
        double d,r1,r2;
        d=b*b-4*a*c;
        if(d>0){
            System.out.println("the roots are real and dinstict");
            r1= (((-b)+(Math.sqrt(d))))/(2*a);
            r2= (((-b)+(Math.sqrt(d))))/(2*a);
            System.out.println("first  root is"+ r1);
            System.out.println("Second  root is"+ r2);
            
        }
        else if(d==0){
            System.out.println("the roots are real");
            r1= (((-b)+(Math.sqrt(d))))/(2*a);
            r2= (((-b)+(Math.sqrt(d))))/(2*a);
            System.out.println("first  root is"+ r1);
            System.out.println("Second  root is"+ r2);
        }
        else{
            System.out.println("the roots are imaginary");
            double real = (double)-b/2*a;
            d = -d;
            System.out.println("Root1 : "+real+"+√"+d+"i/"+2*a);
            System.out.println("Root2 : "+real+"-√"+d+"i/"+2*a);
        }
    }
}