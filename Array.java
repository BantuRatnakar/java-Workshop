import java.util.*;
public class Array{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the array size:");
        int arrsize=sc.nextInt();
        System.out.println("Enter the elements:");
        int arr[]=new int [arrsize];
        for(int i=0;i<arrsize;i++){
             arr[i]=sc.nextInt();
        }
        System.out.println("duplicates:");
        for(int i=0;i<arrsize;i++){ 
            int f=0;
            for(int j=i+1;j<arrsize;j++){
                if(arr[i]==arr[j]){
                    f=f+1;
                    
                }
            }
            if(f==1){
                System.out.println(arr[i]);
            }
        }
    }
}