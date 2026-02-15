package dsa;

import java.util.Scanner;

public class moveZero {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();

        int arr[]=new int[size];
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        } 
        moveZero(arr);
        System.out.println("2nd method to move zeros to end");
        moveZero1(arr);
        for (int i : arr) {
            System.out.println(i);
        }
    }
    public static void moveZero1(int arr[]){
int index=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]!=0){
                arr[index]=arr[i];
                index++;
            }
        }
        for(int j=index; j<arr.length; j++){
            arr[j]=0;
        }
    }

    private static void moveZero(int[] arr) {
       int size=arr.length;
       int temp[]=new int[size];
       int k=0;
     for(int i=0; i<arr.length; i++){
        if(arr[i]!=0){
            temp[k++]=arr[i];
        }
     }
     for (int i : temp) {
        System.out.println(i);
     }
    }

}
