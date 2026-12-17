import java.util.Scanner;

class Main {

  // Faith: printAll(arr, idx) idx se end tak saare elements print kar dega
  public static void printAll(int[] arr, int idx) {
    if (idx == arr.length)
      return; // base case

    System.out.println(arr[idx]); // apna kaam
    printAll(arr, idx + 1); // baaki recursion karega
  }

  // find max element value in an array
  public static int findMax(int[] arr, int idx){
    
  }

  public static void main(String[] args) {
    Scanner scn = new Scanner(System.in);

    System.out.println("Enter the size of an Array");
    int size = scn.nextInt();
    int[] arr = new int[size];

    System.out.println("Enter the elements of the array:");
    for (int i = 0; i < arr.length; i++) {
      arr[i] = scn.nextInt();
    }

    // printAll(arr, 0);
    int ans = findMax(arr, 0); // calling a function
    scn.close();
  }
}