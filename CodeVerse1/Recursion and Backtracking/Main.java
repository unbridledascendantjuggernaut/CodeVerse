class Main {

  // 101.) Find factorial of a number
  // https://www.geeksforgeeks.org/problems/factorial5739/1

  int factorial(int n) {
    // code here

    if (n == 0) { // base condition
      return 1;
    }

    int ans = n * factorial(n - 1); // smaller ans
    return ans;
  }

  // 102.) Find power of a number
  // https://www.geeksforgeeks.org/problems/power-of-numbers-1587115620/1

  class Solution {
    public int reverseExponentiation(int x, int y) {
      // code here

      if (y == 0) { // base case
        return 1;
      }

      int smallerAns = reverseExponentiation(x, y - 1); // breaking a problem in smaller parts
      int ans = x * smallerAns;

      return ans;
    }
  }

  // 104.) Understand pre, in and post area of recursive calls
  public static void printZigZag(int n) {

    System.out.print(n); // for printing the value of n=3

    printZigZag(n - 1);

    System.out.print(n); // for printing the value of n=2

    printZigZag(n - 1);

    System.out.print(n); // for printing the value of n=1

  }

  // 105.) Tower of hanoi
  // https://www.geeksforgeeks.org/problems/tower-of-hanoi-1587115621/1

  class Solution {
    public int towerOfHanoi(int n, int from, int to, int aux) {

      if (n == 0) {
        return 0;
      }

      int left = towerOfHanoi(n - 1, from, aux, to);

      int currentMove = 1;

      int right = towerOfHanoi(n - 1, aux, to, from);

      return left + currentMove + right;
    }
  }


  // 116.) Return arraylist of all the subsequence of a string
  // https://www.geeksforgeeks.org/dsa/print-all-subsequences-of-a-string-using-arraylist/



  // 131.) Get Max path sum in a maze
  // https://www.geeksforgeeks.org/problems/path-in-matrix3805/1

  // dynamic programming question hain yeh:

  
  public static void main(String[] args) {

  }
}