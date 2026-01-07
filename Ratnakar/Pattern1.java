import java.util.*;
public class Pattern1 {
    public static void main (String args[]){
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter no of rows:");
        int n=sc.nextInt();;
        for(int i=n;i>0;i--){
            for(int j=n;j>=i;j--){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }  
}
