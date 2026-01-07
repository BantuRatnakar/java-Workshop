import java.util.*;
public class Adduser {
    public static int add(int a,int b){
        return a+b;
    }
    public static int mul(int a,int b){
        return a*b;
    }
     public static double div(double a,double b){
        return a/b;
    }
     public static int sub(int a,int b){
        return a-b;
    }
    public static void main(String args[]){
        Scanner sc =new Scanner (System.in);
        int x =sc.nextInt();
        int y=sc.nextInt();
        double add=add(x,y);
        double mul=mul(x,y);
        double sub=sub(x,y);
        double div=div(x,y);
        System.out.println(add);
        System.out.println(mul);
        System.out.println(sub);
        System.out.println(div);
    }
}
