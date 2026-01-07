import java.util.*;
public class Array3 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the size of array:");
        int size=sc.nextInt();
        System.out.print("enter the elements:");
        int arr[]=new int [size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int cube=1;
        for(int i=0;i<size;i++){
            cube=arr[i]*arr[i]*arr[i];
           System.out.println("the cube value of:"+arr[i]+"is"+cube);
        }  
    } 
}