import java.util.Scanner; // taking input's package

class Questions{


  // Compress String by omitting duplicate characters:

  public static String compressString(String str){
    String res = ""; // leave empty for saving an ans later in this:

    res += str.charAt(0);
    // Imp Point : in integer mein (arr.length); chalega but in string mein -> (str.length()); hi chalega note and remember this point in future:

    for(int i=1;i<str.length();i++){
      if(str.charAt(i) != str.charAt(i-1)){
        res += str.charAt(i);
      }
    }

    return res;
  }

  Scanner scn = new Scanner(System.in); // get value and char by using package by this new keyword.


  public static void main(String[] args){ // main function

    // Compress String by omitting duplicate characters:

    String s1 = "abbcccdeeffghhhhhiiaaabb";

      String ans1 = compressString(s1);


      System.out.println(ans1);

  }
}