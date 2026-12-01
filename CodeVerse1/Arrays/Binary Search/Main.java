class Main{


public static int binarySearch(int[] arr, int val){
  int start = 0;
  int end = arr.length-1;

  // 2 posibilities:
  // first : (start+end)/2
  // second : start+(end-start)/2;

  while(start <= end){
    int mid = start+(end-start)/2;


    // check if val is present at mid
    if(arr[mid] == val){
      return mid;
    }

    // if value is greater, ignore left array
    if(arr[mid] < val){
      start = mid+1;
    }

    // if value is smaller, ignore right array
    else{
      end = mid-1;
    }
  }

  return -1;
}

// 34. Find First and Last Position of Element in Sorted Array
// Find First and Last Position of Element in Sorted Array - LeetCode

class Solution {
  public int[] searchRange(int[] nums, int target) {
    ret
  }
}






















  public static void main(String args[]) {
  int arr[] = { 2, 3, 4, 10, 40 };
  int val = 10;
  int result = binarySearch(arr, val);
  if (result == -1)
    System.out.println(
        "Element is not present in array");
  else
    System.out.println("Element is present at "
        + "index " + result);
}
}