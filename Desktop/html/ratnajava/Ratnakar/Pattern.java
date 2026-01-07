import java.util.*;
public class Pattern {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the row:");
        int r=sc.nextInt();
        int a=r;
        for(int i=1;i<=r;i++){
            for(int j=r;j>=i;j--){
                System.out.print(a);
            }
            a--;
            System.out.println();
            
        }
    }
}
