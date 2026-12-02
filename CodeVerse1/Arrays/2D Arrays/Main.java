class Main {

  
  public ArrayList<ArrayList<Integer>> multiply(int[][] mat1, int[][] mat2) {
    // code here
    ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

    for (int i = 0; i < mat1.length; i++) {
      ArrayList<Integer> row = new ArrayList<>();

      for (int j = 0; j < mat2[0].length; j++) {
        int sum = 0;

        for (int k = 0; k < mat1[0].length; k++) {
          sum += mat1[i][k] * mat2[k][j];
        }

        row.add(sum);
      }

      ans.add(row);
    }

    return ans;
  }

  public static void main(String[] args) {

  }
}