import java.util.*;
public class MergeArray {
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the size 1:");
        int size1=sc.nextInt();
        System.out.println("Enter the first array Elements:");
        int arr1[]=new int[size1];
        for(int i=0;i<size1;i++){
            arr1[i]=sc.nextInt();
        }
        System.out.println("Array 1:");
        for(int i=0;i<size1;i++){
            System.out.print(arr1[i]+" ");
        }
        System.out.print("\nEnter the size 2:");
        int size2=sc.nextInt();
        int arr2[] =new int[size2];

        System.out.println("Enter the Second array Elements:");
        for(int j=0;j<size2;j++){
            arr2[j]=sc.nextInt();
        }
        System.out.println("Array 2:"); 
        for(int j=0;j<size2;j++){
            System.out.print(arr2[j]+" ");
        }
        System.out.println("\nEnter the size3:");
        int size3=sc.nextInt();

        System.out.print("Enter elements in array:");
        int arr3[]=new int[size3];
        for(int k=0;k<size3;k++){
            arr3[k]=sc.nextInt();
        }
        System.out.println("Array 3:"); 
        for(int k=0;k<size3;k++){
            System.out.print(arr3[k]+" ");
        }
        int arr4[]=new int[size1+size2+size3];


        for(int l=0;l<size1;l++){
            arr4[l]=arr1[l];
        }  
        int m=0;
        for(int l=size1;l<size1+size2;l++){
            arr4[l]=arr2[m];
            m++;
        }  
        int n=0;
        for(int l=size1+size2;l<size1+size2+size3;l++){
            arr4[l]=arr3[n];
            n++;
        }
        System.out.println("\nMerge Array");
        for(int r=0;r<size1+size2+size3;r++){
            System.out.println(arr4[r]+" ");
        }
    }
}
