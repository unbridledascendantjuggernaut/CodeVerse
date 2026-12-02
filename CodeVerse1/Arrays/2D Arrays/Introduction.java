class Introduction{

  // for initializing of 2D array:

  public static void intro(int[][] a, int[][] b){
  for(int i = 0;i<a.length;i++)
  {
    int[] anotherArray =a[i];

    for (int j = 0; j < b.length; j++) {
      int ele = anotherArray[j];
      System.out.print("(i: " + i + ", j:" + j + "ele value:" + ele + "),");
    }
    System.out.println();
  }
}


  public static void main(String[] args){
    int a[][] = {{1,2,3,4,5},{1,2,3,4,5,6}, { 1, 2, 3, 4, 5, 6 }, { 1, 2, 3, 4, 5, 6 },
        { 1, 2, 3, 4, 5, 6 }};
    int b[][] = {{1,2,3,4,5},{1,2,3,4,5,6}, { 1, 2, 3, 4, 5, 6 }, { 1, 2, 3, 4, 5, 6 },
        { 1, 2, 3, 4, 5, 6 }};


    intro(a,b);
  }
}