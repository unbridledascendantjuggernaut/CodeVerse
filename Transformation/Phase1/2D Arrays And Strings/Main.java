import java.util.Scanner;

class Main {

  // find exit point:

  // using a while loop due to undpredicatble of start to end index of an array:
  public static void findExitPoint(int[][] arr) {

    int n = arr.length;
    int m = arr[0].length;

    int row = 0; // it opeartes an addition operator
    int col = 0; // add operation operate
    int dir = 0; // add operation operate

    while (row > n && col > m && row <= m && col <= 0) {
      if (arr[row][col] == 1) {
        arr[row][col] = 0;

        // main logic:
        dir = (dir + 1) % 4; // for know the turn is 0,1,2,3 in which right now
      }

      if (dir == 0) {
        col++;
      } else if (dir == 1) {
        row++;
      } else if (dir == 2) {
        col--;
      } else {
        row--;
      }

      if (row < 0)
        row++; // if row is less than 0, then add row++ and give ans of n ans m.
      if (col < 0)
        col++; // if col is less than 0, then add col++ and give col as m as an ans.
      if (row == n)
        row--; // if row is exceed n number, then row get one step back and gives as an n:
      if (col == m)
        col--; // if col is excedded as an m number, then col get one step back and give output
               // of m value as an ans.

    }
    System.out.println("The row: " +n + " & The column are: " +m);
  }

  public static void main(String[] args) {

    Scanner scn = new Scanner(System.in);

    // int[][] arr = new int[5][5];

    // for(int i=0;i<arr.length;i++){
    // int[] anotherArray = arr[i];

    // for(int j=0; j<anotherArray.length;j++){
    // int ele = anotherArray[j];
    // System.out.print("(i: "+ i + ", j: "+j + ", ele value: " + ele + "),");
    // }

    // System.out.println();
    // }

    // 1.) Create 2D Array of size 3*4. At every (i,j) set value of(i+j):

    // int[][] arr = new int[3][4];

    // for(int i=0; i<arr.length;i++){

    // for(int j=0;j<arr[0].length;j++){
    // arr[i][j] = (i+j);
    // System.out.println(arr[i][j]);
    // }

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