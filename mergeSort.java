package dsa;

public class mergeSort {
    public static void mergeSort(int arr[]){
        int size=arr.length;
        for(int i=0; i<size-1; i++){
            
            for(int j=0; j<size-i-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
                }
                
            }
        }
    }
    
    public static void main(String[] args) {
        int arr[]={3,51,1,0,3,-9};
        mergeSort(arr);
        for (int i : arr) {
            System.out.println(i);
        }
    }
}
