import java.util.*;
public class Sort {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int arr[] = new int[size];
        
        // Input array elements
        for(int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        
        // Sorting logic (Bubble/Selection sort)
        for(int i = 0; i < arr.length; i++) {
            for(int j = i + 1; j < arr.length; j++) {  // j++ increment
                if(arr[i] > arr[j]) {
                    int temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
        }
        
        // Print sorted array
        for(int i = 1; i < arr.length; i++) {
            System.out.print(arr[1] + " ");
            break;
        }
    }
}

