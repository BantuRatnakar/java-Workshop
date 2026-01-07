import java.util.*;
public class Array5{
public static void main(String args[]){
    Scanner sc =new Scanner(System.in);
    System.out.println("enter the array size:");
    int size=sc.nextInt();
    int arr1[]=new int[size];
    System.out.println("Enter the elements:");
    int i;
    for(i=0;i<=size;i++){
        arr1[i]=sc.nextInt();
    }
    int k;
    int arreven1[]=new int[size];
    for(i=0;i<=size;i++){
        if(arr1[i]%2==0){
        aarreven1[i]=arr;
        }
    }   
     System.out.println("Array1 even elements are"+arreven1[i]);
    System.out.print("ener the  array Size2:");
    int size2=sc.nextInt();
    System.out.print("Enter the elements:");
    int arr2[]=new int[size2];
    int j;
    for(j=0;j<=size2;j++){
        arr2[j]=sc.nextInt();
    }
    int arreven2[]=new int[size2];
    for(j=0;j<=size2;j++){
        if(arr2[j]%2==0){
            arr2[j]=arreven2[j];
        }
    }
    System.out.print("The array2 even elements are:"+arreven2);
}
}