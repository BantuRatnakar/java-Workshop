import java.util.*;
public class Calculator {
    public static double add(double a,double b){
        return a+b;
    }
    public static double sub(double a,double b){
        return a-b;
    }
    public static double mul(double a,double b){
        return a*b;
    }
    public static double div(double a,double b){
        if(b==0){
            System.out.println("not defined");
        }
        return a/b;
    }
    public static double sqrt(double a){
        if(a<0){
            System.out.println("for negative numbersquare root inimaginary numbers");
        }
        return Math.sqrt(a);
    }
    public static double sine(double angleDegrees) {
        double angleRadians = Math.toRadians(angleDegrees);
        return Math.sin(angleRadians);
    }
    public static double cosine(double angleDegrees) {
        double angleRadians = Math.toRadians(angleDegrees);
        return Math.cos(angleRadians);
    }
    public static double tangent(double angleDegrees) {
        double angleRadians = Math.toRadians(angleDegrees);
        return Math.tan(angleRadians);
    }
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter an operator:+,-,*,/,S for squareroot,s for sin,c for cos,t for");
        char ch=sc.next().charAt(0);
        double result;
        if(ch=='S'){
            System.out.println("Enter a number:");
            double num3=sc.nextInt();
           result=sqrt(num3);
        }
        else if(ch=='s'){
            System.out.print("Enter an angle:");
            double angle=sc.nextDouble();
            result=sine(angle);
        }
        else if(ch=='t'){
            System.out.print("Enter an angle:");
            double angle=sc.nextDouble();
            result =tangent(angle);
        }
        else if(ch=='c'){
            System.out.print("Enter an anglr:");
            double angle=sc.nextDouble();
            result=cosine(angle);
        }
        else{
            System.out.println("Enter the first value:");
            double num=sc.nextInt();
            System.out.println("Enter the Second value:");
            double num1=sc.nextInt();
            switch (ch) {
                case '+':
                    result=add(num,num1);
                    break;
                case '-':
                    result=sub(num,num1);
                    break;
                case '*':
                    result=mul(num,num1);
                    break;
                case '/':
                    result=sub(num,num1);
                    break;
                default:
                System.out.println("Invalid Operator");
                    return;
            }
      }
      System.out.println("result:" + result);
    }
}
