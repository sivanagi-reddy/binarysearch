//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

  int[] arr={-18,-12,-4,0,2,3,4,15,16,18,22,45,89 };
  int target=22 ;
  int ans=binarySearch(arr,target);
    System.out.println(ans);
}
//return the index
//return -1 if it does not exist
static int binarySearch(int []arr, int target){
   int start=0;
   int end =arr.length-1;

   while(start <=end)
   {   //find the middle element

       // int mid =(start +end)/2;//might be possible that (start +end ) exceeds int value
       int mid = start +(end -start)/2;

       if(target<arr[mid]){
           end =mid -1;

       }else if (target >arr[mid])
       {
           start =mid+1;
       }else{
           return mid;
       }
   }return -1;
}