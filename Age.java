import java.util.*;
public class Age{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int Age= sc.nextInt();
        if(Age>=0 && Age<=12){
            System.out.println("child");
        }
        else if(Age>=13 && Age<=19){
            System.out.println("Teenager");
        }
        else if(Age>=20 && Age<=59){
            System.out.println("Adult");
        }
        else if(Age>60){
            System.out.println("Senior");
        }
        else{
            System.out.println("invalid age");
        }

    }
}