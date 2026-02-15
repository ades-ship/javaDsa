package dsa;

import java.util.Scanner;

public class secondLargest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();

        int arr[]=new int[size];
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        findSecondLargest(arr);
    }

    private static void findSecondLargest(int[] arr) {
       int fl=arr[0];
       int sl=arr[1];
       for (int ele : arr) {
            if(ele>fl){
                sl=fl;
                 fl=ele;
            } else if(ele>sl && ele!=fl){
                sl=ele;
            } 
       }
        System.out.println("second largest"+sl);
    }
}
