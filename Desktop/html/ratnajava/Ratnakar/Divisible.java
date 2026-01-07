import java.util.*;
public class Divisible {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int count=0;
        for(int i=100;i<=200;i++){
            if(i%9==0){
            count=count+1;
            }

        }
        System.out.println(count);
    
    }
    
}
