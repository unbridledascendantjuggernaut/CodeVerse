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
    System.out.println("The row: " + n + " & The column are: " + m); // output always ek last bracket ke uper.
  }

  // wave traversal:
  public static void waveTraversal(int[][] arr) {

    int n = arr.length; // for row ki length
    int m = arr[0].length; // for col ki length

    for (int col = 0; col < m; col++) {
      if (col % 2 == 0) { // for even columns

        for (int row = 0; row < n; row++) {
          System.out.println(arr[row][col]);
        }

      } else { // for left columns ke liye
        for (int row = n - 1; row > 0; row--) {
          System.out.println(arr[row][col]);
        }
      }

    }
  }

  // print spiral

  // it will works in only direction, whether it is:
  // 1.) clockwise direction
  // OR:
  // 2.) anti-clockwise direction
  public static void printSpiral(int[][] arr) {
    // initializing:

    // take example of n = 6
    // take example of m = 6

    int sr = 0; // starting row -> 0
    int sc = 0; // starting col -> 0
    int er = arr.length - 1; // ending row -> till 5th idx
    int ec = arr[0].length - 1; // ending column -> till 5th idx

    while ((sr <= er) && (sc <= ec)) {
      // using as per condition main logic as first, then

      // left wall :

      for (int col = sc, row = sr; row <= er; row++) { // towards anti-clockwise direction
        System.out.println(arr[row][col]);
      }
      sc++; // removing first column from start

      // down wall :

      for (int row = er, col = sc; col <= ec; col++) { // towards anti-clockwise direction
        System.out.println(arr[row][col]);
      }
      er--; // removing last row

      // right wall :
      for (int row = er, col = ec; row >= sr; row--) { // towards anti-clockwise direction
        System.out.println(arr[row][col]);
      }
      ec--; // removing last column from end

      // top wall :
      for (int col = ec, row = sr; col >= sc; col--) { // towards anti-clockwise direction
        System.out.println(arr[row][col]);
      }
      sr++; // removing first row from start
    }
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

    // System.out.println("Enter the value of m");
    // int m = scn.nextInt();

    // System.out.println("Enter the value of n");
    // int n = scn.nextInt();

    // int[][] arr = new int[m][n];

    // System.out.println("Fill all value's for 2D Array: ");

    // for (int i = 0; i < m; i++) {

    // for (int j = 0; j < n; j++) {
    // arr[i][j] = scn.nextInt();

    // }
    // }

    // findExitPoint(arr);

    // 3.) Wave Traversal:

    // System.out.println("Enter size of row you want's: ");
    // int n = scn.nextInt();

    // System.out.println("Enter size of col you want's: ");
    // int m = scn.nextInt();

    // int[][] arr = new int[n][m];

    // System.out.println("Enter value's of 2-D Array's: ");

    // for (int i = 0; i < arr.length; i++) {
    // for (int j = 0; j < arr[0].length; j++) {

    // arr[i][j] = scn.nextInt();
    // }
    // }

    // waveTraversal(arr); // create a function of wave traversal

    // 4.) Print spiral
    System.out.println("Enter size of row's: ");

    int n = scn.nextInt(); // taking size of row's

    System.out.println("Enter size of columns's: ");

    int m = scn.nextInt(); // taking size of column's

    // initializing of an 2D Arrays:
    int[][] arr = new int[n][m];

    System.out.println("Enter all value's of 2D Arrays: ");

    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr[i].length; j++) {
        arr[i][j] = scn.nextInt();
      }
    }

    printSpiral(arr); // calling a function for print spiral
    scn.close();
  
  }
  }