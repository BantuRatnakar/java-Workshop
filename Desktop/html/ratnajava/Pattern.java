import java.util.*;
public class Pattern {
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.print("enter the row:");
        int r=sc.nextInt();
        for(int i=1;i<=r;i++){
            for(int k=r-i-1;k>=0;k--){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
