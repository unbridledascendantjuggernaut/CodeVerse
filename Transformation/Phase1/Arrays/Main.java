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

  public static int findSpan(int[] arr){
    
    int max = Integer.MIN_VALUE; // it creates a max (- ->infinity)
    int min = Integer.MAX_VALUE; // it creates min (+ -> infinity)

    for(int i=0;i<arr.length;i++){
      if(arr[i] > max)
    }
  }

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

    System.out.println("Enter the number of array elements you really want's!
    yaar");

    int n = scn.nextInt(); // ask user for total array number they required

    int[] arr = new int[n];

    for(int i=0;i<n;i++){
    arr[i] = scn.nextInt(); // for take input
    }
    int ans = findSpan(arr);

    System.out.println("The span of this array will be : " + ans);
    scn.close();
  }
}