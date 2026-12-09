import java.util.Scanner;

class Main{



  // find exit point:

  // using a while loop due to undpredicatble of start to end index of an array:
  public static void findExitPoint(int[][] array){
    int dir = 0;
    int row = 0;
    int col = 0;

    while(row < m && col < n && row >= 0 && col >= 0){
      
    }
  }







  public static void main(String[] args){

    Scanner scn = new Scanner(System.in);

    // int[][] arr = new int[5][5];

    // for(int i=0;i<arr.length;i++){
    //   int[] anotherArray = arr[i];

    //   for(int j=0; j<anotherArray.length;j++){
    //     int ele = anotherArray[j];
    //     System.out.print("(i: "+ i + ", j: "+j + ", ele value: " + ele + "),");
    //   }

    //   System.out.println();
    // }

    // 1.) Create 2D Array of size 3*4. At every (i,j) set value of(i+j):

    // int[][] arr = new int[3][4];

    // for(int i=0; i<arr.length;i++){
      
    //   for(int j=0;j<arr[0].length;j++){
    //     arr[i][j] = (i+j);
    //     System.out.println(arr[i][j]);
    //   }

    // }

    // 2.) Print Exit Point:

    System.out.println("Enter the value of m");
    int m = scn.nextInt();

    System.out.println("Enter the value of n");
    int n = scn.nextInt();


    int[][] arr = new int[m][n];

    System.out.println("Fill all value's for 2D Array: ");

    for (int i = 0; i < m; i++) {

      for (int j = 0; j < n; j++) {
        arr[i][j] = scn.nextInt();

      }
    }

    findExitPoint(arr);

    scn.close();
  }
}