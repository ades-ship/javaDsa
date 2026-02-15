package dsa;

import java.util.Scanner;

public class demo {

    static boolean LinearSearch(int element) {
        int arr[] = { 1, 2, 3, 4, 5 };
        boolean isFound = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == element) {
                isFound = true;
                return isFound;
            }
        }
        return isFound;
    }
    
    public static void reverseArray(int arr[]){ 
        int i=0, j=arr.length-1;
        for(; i<j ; i++,j--){ // o(n/2)
          int temp=arr[i];
          arr[i]=arr[j];
          arr[j]=temp;
        }
        System.out.println("reverse array is : ");
    }

    public static int secondLargest(int arr[]){
        int fl=arr[0];
        int sl=arr[0];
        for (int element : arr) {
            if(fl<element){
                sl=fl;
                fl=element;
            } else if(element>sl){
                sl=element;

            }else{
                
            }
        }
        return sl;
    }

    public static void main(String[] args) {
        // System.out.println("hello java");
        // int findElement=6;
        // boolean result=LinearSearch(findElement);
        // System.out.println("is element found:"+ result);
        // System.out.println("for each loop");
        // int arr[]={1,2,3,4};

        // for(int i : arr) {
        // System.out.println(i);
        // }

        // System.out.println("learning oops programing");
        // StudentDetail s1 = new StudentDetail("adesh", "1234567890", "adeh@gmail.com",
        // "S001");
        // System.out.println(s1.toString());

        // System.out.println("show only student name and phone no");
        // s1.showAll();
        // int size = 5;
        // int arr[] = new int[size];
        // arr[0]=1000;
        // for (int element : arr) {
        //     System.out.println("ele"+element);
        // }

        // int arr1[]={1,2,3,4,5};


        // int largest=arr1[0];
        // for (int i : arr1) {
        //     if(largest<i){
        //         largest=i;
        //     }
        // }
        // System.out.println("largest is {} "+largest);
  
        Scanner sc=new Scanner(System.in);
        int size1=sc.nextInt();
        int arr2[]=new int[size1];  
        int input;
       for(int i=0; i<size1; i++){
          
        arr2[i]=sc.nextInt();
       }
    //    reverseArray(arr2);
    //    for (int i : arr2) {
    //     System.out.println(i);
    //    }

       System.out.println("sedond largest element"+ secondLargest(arr2));
    }
}
