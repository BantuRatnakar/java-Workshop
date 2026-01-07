import java.util.*;
public class Prime {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the last no:");
        int m=sc.nextInt();
        int i,j;
        for(i=1;i<=m;i++){
            int count=0;
            for(j=2;j<=i;j++){
                if(i%j==0){
                    count=count+1;
                }
            }
            if(count==1){
                System.out.println(i);
            }
        }
    }
}
