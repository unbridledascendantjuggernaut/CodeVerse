class Main{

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


  public static void main(String[] args){




  }
}