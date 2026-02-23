public class Orderagnostic_binarysearch {
    static void main() {
       // int[] arr={-18,-12,-4,0,2,3,4,15,16,18,22,45,89 };
        int [] arr ={99, 80,75,22,11,10,5,2,-3};
        int target=22 ;
        int ans = orderAgnosticBS(arr,target);
        System.out.println(ans);


    }
    static int orderAgnosticBS(int[]arr, int target){
        int start =0;
        int end =arr.length-1;

        //find whether the array  is sorted in ascending or descending
        boolean isAsc ;
        if(arr[start]>arr[end]){
            isAsc = true;
        }else {
            isAsc = false;
        }//boolean isAsc = arr[start]< arr[end];


        while(start <=end)
        {   //find the middle element

            // int mid =(start +end)/2;//might be possible that (start +end ) exceeds int value
            int mid = start +(end -start)/2;


           if(isAsc){
               if(target<arr[mid]){
                end =mid -1;

            }else if (target >arr[mid])
            {
                start =mid+1;
            }
           }
           else{
               if (target>arr[mid]){
                   end =mid -1;

               } else if (target <arr[mid]) {
                   start =mid +1;
               }
               return mid;
            }
        }
        return -1;

    }
}
