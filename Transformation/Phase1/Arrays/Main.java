// package Transformation.Phase1.Arrays;

import java.util.Scanner; // package for taking input;

class Main {

  // first function:
  public static void swap(int a, int b) { // create a function without return
    int temp = a; // temp = a = 10;

    a = b; // b = 20
    b = temp; // b = 10;

    System.out.println(a + ", " + b);
  }

  // second function part:2
  public static int findFact(int numb) {
    int ans = 1;

    while (numb > 1) {
      ans = ans * numb;
      numb--;
    }

    return ans;
  }

  // second function part:1
  public static int nCr(int n, int r) {

    int nFact = findFact(n);
    int rFact = findFact(r);
    int nMrFact = findFact(n - r);

    int ncrResult = nFact / (rFact * nMrFact);

    return ncrResult;

  }

  // third function
  public static int binaryIntoDecimal(int binaryNumber) {

    int res = 0; // due to (+) operator
    int pow2 = 1; // as because 2pow0 is 1 so we take this as 1

    while (binaryNumber > 0) { // jab tak

      int lastDigit = binaryNumber % 10; // geting last digit by modulus
      int binary = lastDigit * pow2; // for getting full ans as working like smaller ans in this

      res += binary; // for update ans in this

      // updation part:

      binaryNumber /= 10; // it removes last digit wntil binary number complete solves
      pow2 = pow2 * 2; // multiply 2 as it creates a 2 power 1, 2 power 2, 2 power 3 etc
    }

    return res;

  }

  // 4th function:
  public static int allElementsGreaterThanX(int[] arr, int x) {

    int count = 0;

    for (int i = 0; i < arr.length; i++) {
      int ele = x;

      if (arr[i] > ele) {
        count++;
      }

    }

    return count;
  }

  // 5.) 5th function:
  public static int findSpan(int[] arr) {

    int max = Integer.MIN_VALUE; // it creates a max (- ->infinity)
    int min = Integer.MAX_VALUE; // it creates min (+ -> infinity)

    int span = 0; // that means operator are holding (-) value.

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] > max) {
        max = Math.max(max, arr[i]);
      } else {
        min = Math.min(min, arr[i]);
      }
    }

    span = max - min;

    return span;
  }

  // find index of element target
  public static int findTarget(int[] arr, int tar) {

    int ans = 0;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == tar) {
        ans = i;
      }
    }

    return ans;
  }

  // Way-1 : Long Method for reverse an Array will be:

  // function for swap array value, it will be:
  public static void swapArray(int[] arr, int left, int right) {

    int temp = arr[left];
    arr[left] = arr[right];
    arr[right] = temp;

  }

  // reverse an array of all elements:
  public static void reverseArray(int[] arr) {

    int left = 0;
    int right = arr.length - 1;

    while (left < right) {
      swapArray(arr, left, right); // it uses for swap a val bcoz it effective for time and space complexity.

      left++;
      right--;
    }

    for (int i = 0; i < arr.length; i++) {
      // for printing the value of each and every index of an array will be:
      System.out.println(arr[i]);
    }
  }

  // Way-2 : the short method for reverse an Array will be:

  // function for reverse an array:
  public static void reverseArrayOptimize(int[] arr) {
    int n = arr.length;

    for (int i = 0; i < n / 2; i++) {

      int temp = arr[i];
      arr[i] = arr[n - i - 1];
      arr[n - i - 1] = temp;

    }

    // for printing the value of that array's output will be:

    for (int i = 0; i < n; i++) {
      System.out.print(arr[i] + ", "); // for printing output
    }

  }

  // function for reverse an a and b in a different way here:

  public static void reverse(int[] arr, int left, int right) {

    int temp = left;
    left = right;
    right = temp;

    left++;
    right--;

  }

  // function used for rotate an array:
  public static void rotate(int[] arr, int k) {

    int n = arr.length;
    // if k is greater than number of size of an array:

    k = k % n;

    if (k < 0) {
      k = k + n;
    }

    // for reverse let's a logic behind:
    // -> (AB)' = (B'A')
    // -> (B'A') = (BA)

    reverse(arr, 0, n - 1); // firstly reverse full array already have
    reverse(arr, 0, k - 1); // then get reverse all ele till kth ele.
    reverse(arr, k, n - 1); // reverse now all left ele. after this.

    // check is it ??:
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + ", ");
    }
  }

  // function for find maximum sum of sub array:
  public static int maxSubArray(int[] arr) {
    int n = arr.length;

    int max = Integer.MIN_VALUE;

    for (int si = 0; si < n; si++) {
      int cSum = 0;

      for (int ei = 0; ei < n; ei++) {
        cSum += arr[ei];
      }

      max = Math.max(max, cSum);
    }

    return max;
  }

  // function for using Kadane's Algorithm

  public static int maxSumArrayKadane(int[] array) {

    int meh = 0; // max ending here -> max sum ending at current idx

    int maxSum = Integer.MIN_VALUE; // for getting output

    for (int i = 0; i < array.length; i++) {
      meh += array[i];

      maxSum = Math.max(maxSum, meh);

      if (meh < 0) {
        meh = 0; // new SubArray from next idx
      }
    }

    return maxSum;
  }

  // <~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~Binary
  // Search~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~>

  public static int findTargetElement(int[] arr, int target) {
    int n = arr.length;
    int left = 0;
    int right = n-1;

    while(left<=right){
      int mid = (left+right)/2;

      if(arr[mid] == target){
        return mid;
      } else if(arr[mid] < target){
        left = mid+1;
      } else{
        right = mid-1;
      }
    }

    return -1;
  }

  // function for find floor and ceil through binary search:
  public static void findFloorCeil(int[] arr,int target){
    
    int floor = Integer.MIN_VALUE;
    int ceil = Integer.MAX_VALUE;

    int left = 0;
    int right = arr.length-1;

    while(left<=right){
      int mid = (left+right)/2;

      if(arr[mid] == target){
        floor = arr[mid];
        ceil = arr[mid];
        break; // bug-1: Infinite loop when the target is found
      } else if(arr[mid] < target){
        floor = arr[mid];
        left = mid+1;
      } else{
        ceil = arr[mid];
        right = mid-1;
      }
  }

  System.out.println("Floor of target is :" +floor);
  System.out.println("Ceil of target is :" +ceil);
  }

  // find occurence for an array:


  public static void main(String[] args) {

    Scanner scn = new Scanner(System.in); // taking inp. by the help of package
    // // 1.)

    // int a = 10;
    // int b = 20;
    // // swapping a value by using a function:

    // // before swapping a value:
    // System.out.println(a + ", " + b);

    // // swap function:

    // swap(a,b); // void function calling

    // // after swapping a value:
    // System.out.println(a +", " +b);

    // 2.) find factorial:

    // System.out.println(Enter value of n);
    // System.out.println(Enter value of r);
    // int n = scn.nextInt(); // take input integer of n;
    // int r = scn.nextInt(); // take input integer of r;

    // int ans1 = nCr(n, r); // calling a integer return function

    // System.out.println("The nCr of" + n + "C" + r + "will be: " + ans1);

    // 3.) Convert binary into decimal number:

    // System.out.println("Enter binary Number: ");
    // int binaryNumber = scn.nextInt(); // for taking binary number;

    // int ans2 = binaryIntoDecimal(binaryNumber); // call a return fun. for convert
    // binary num into decimal number.

    // System.out.println("The conversion of "+binaryNumber + " after conversion
    // decimal number will be: " +ans2); // for getting output

    // 4.) for intro of array, how to take and input and output of an array

    // int[] arr;
    // arr = new int [5];

    // arr[0] = 8;
    // arr[1] = 21;
    // arr[2] = 19;
    // arr[3] = 5;

    // System.out.println(arr[0]);
    // System.out.println(arr[1]);
    // System.out.println(arr[2]);
    // System.out.println(arr[3]);
    // System.out.println(arr[4]);

    //

    // 5.) Create an array of 5 size take input from user and print an array:

    // int[] arr = new int[5]; // syntax of initialize an array

    // System.out.println("Input your all elements of an array value here!!!!!");
    // for(int i=0;i<arr.length;i++){ // for taking all array input from an user
    // arr[i] = scn.nextInt();
    // }

    // System.out.println("The all outputs are print under: ");

    // for(int i=0;i<arr.length;i++){
    // System.out.println(arr[i]);
    // }

    // 6.) Find all elements greter than x:

    // for taking a value in integer form it will:

    // System.out.println("Enter the number of array elements you really want's!
    // yaar");

    // int n = scn.nextInt(); // ask user for total array number they required

    // int[] arr = new int[n];

    // for(int i=0;i<n;i++){
    // arr[i] = scn.nextInt(); // for take input
    // }

    // System.out.println("Enter the value of an element of target number for
    // finding number exist in an array greter than this value");

    // int x = scn.nextInt(); // for taking an target element for find greater than
    // this one

    // int ans = allElementsGreaterThanX(arr, x);

    // System.out.println("The total numbeer which is greater than this really are:
    // " +ans);

    // 7.) Find span of an array:

    // Span = (max-min) value of an array:

    // int n = scn.nextInt(); // ask user for total array number they required

    // int[] arr = new int[n];

    // for(int i=0;i<n;i++){
    // arr[i] = scn.nextInt(); // for take input
    // }
    // int ans = findSpan(arr);

    // System.out.println("The span of this array will be : " + ans);

    // 8.) Find index element of an target as an answer:

    // System.out.println("Enter the number of array as an element you want's: ");

    // int n = scn.nextInt(); // ask user for total array number they required

    // int[] arr = new int[n];

    // for (int i = 0; i < n; i++) {
    // arr[i] = scn.nextInt(); // for take input
    // }

    // int ans = findTarget(arr,21);

    // System.out.println("The index for the target will be: " + ans);

    // // 9. Reverse an Array:

    // System.out.println("Enter the number of array as an element you want's: ");

    // int n = scn.nextInt(); // ask user for total array number they required

    // int[] arr = new int[n];

    // for (int i = 0; i < n; i++) {
    // arr[i] = scn.nextInt(); // for take input
    // }

    // reverseArray(arr); // create a function for without written value

    // // 9. Reverse an Array:

    // System.out.println("Enter the number of array as an element you want's: ");

    // int n = scn.nextInt(); // ask user for total array number they required

    // int[] arr = new int[n];

    // for (int i = 0; i < n; i++) {
    // arr[i] = scn.nextInt(); // for take input
    // }

    // reverseArrayOptimize(arr); // create a function for without written value

    // 10.) Rotate an Array:

    // System.out.println("Enter the number of array as an element you want's: ");

    // int n = scn.nextInt(); // ask user for total array number they required

    // int[] arr = new int[n];

    // for (int i = 0; i < n; i++) {
    // arr[i] = scn.nextInt(); // for take input
    // }

    // rotate(arr,3); // create a function for without written value

    // System.out.println("Enter the number of array as an element you want's: ");

    // int n = scn.nextInt(); // ask user for total array number they required

    // int[] arr = new int[n];

    // for (int i = 0; i < n; i++) {
    // arr[i] = scn.nextInt(); // for take input
    // }

    // int ans = maxSubArray(arr); // create a function for without written value
    // System.out.println("The Maximum Sum of SubArray will be: " +ans);

    // 11.) Using Kadane's Algorithm:
    // System.out.println("Enter the number of array as an element you want's: ");

    // int n = scn.nextInt(); // ask user for total array number they required

    // int[] arr = new int[n];

    // for (int i = 0; i < n; i++) {
    // arr[i] = scn.nextInt(); // for take input
    // }

    // int ans = maxSumArrayKadane(arr); // create a function for without written
    // value
    // System.out.println("The Maximum Sum of SubArray will be: " + ans);

    // <~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~Binary
    // Search~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~>

    // System.out.println("Enter the number of array as an element you want's: ");

    // int n = scn.nextInt(); // ask user for total array number they required

    // int[] arr = new int[n];

    // for (int i = 0; i < n; i++) {
    //   arr[i] = scn.nextInt(); // for take input
    // }

    // int ans = findTargetElement(arr, 4); // create a function for without written value
    // System.out.println("The index of Target Element: " + ans);


    // For finding the floor and ceil in an array:
    // System.out.println("Enter the number of array as an element you want's: ");

    // int n = scn.nextInt(); // ask user for total array number they required

    // int[] arr = new int[n];

    // for (int i = 0; i < n; i++) {
    //   arr[i] = scn.nextInt(); // for take input
    // }

    // findFloorCeil(arr, 10); // create a function for without written value


    // The first and last occurence will be by function:
    
    System.out.println("Enter the number of array as an element you want's: ");

    int n = scn.nextInt(); // ask user for total array number they required

    int[] arr = new int[n];

    for (int i = 0; i < n; i++) {
      arr[i] = scn.nextInt(); // for take input
    }

    // findFloorCeil(arr, 10); // create a function for without written value

    scn.close();
  }
}