import java.util.*;
public class Arrayum {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the size:");
        int size=sc.nextInt();
        System.out.print("Enter the array elements:");
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Array:");
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nDuplicate Elements are:");
        for(int i=0;i<size;i++){
            int f=0;   
            for(int j=i;j<size;j++){
                if(arr[i]==arr[j]){
                    f++;
                }
            }
            if(f==1){
                System.out.println(arr[i]+" ");
            }
        }
    }    

    
}
