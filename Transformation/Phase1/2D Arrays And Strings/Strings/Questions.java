import java.util.Scanner; // taking input's package

class Questions{


  // Compress String by omitting duplicate characters:

  public static String compressString(String str){
    String res = ""; // leave empty for saving an ans later in this:

    res += str.charAt(0);
    // Imp Point : in integer mein (arr.length); chalega but in string mein -> (str.length()); hi chalega note and remember this point in future:

    for(int i=1;i<str.length();i++){
      if(str.charAt(i) != str.charAt(i-1)){ // if current idx is not equal to it's previous idx
        res += str.charAt(i);  // then add into curr idx into res
      }
    }

    return res; // return the result
  }



  // compress string by ommiting duplicate characteristics
  public static String compressString2(String str){
    String res = "";
    int count = 1; // ham count ko 1 lenge pta hain kyun kyuki ham String ke first idx ko add res mein already karne wale hain isliye;

    res += str.charAt(0);

    for(int i=1; i<str.length();i++){


      if(str.charAt(i) == str.charAt(i-1)){ // for whether if an old charcter is match
        count ++;


      } else{ // if new character is found, then

        if(count>1){ // if count is more than 1
          res += count; // then add count value in these
        }


        res += str.charAt(i); // if not equals to prev char in string then print current, first yaar please
        count = 1; // and again take a new char of a string as count->1
      }
    }

    if(count>1){ // for adding the last char as count in string which is missing in these
      res += count;
    }

    return res;
  }

  Scanner scn = new Scanner(System.in); // get value and char by using package by this new keyword.


  public static void main(String[] args){ // main function

    // Compress String by omitting duplicate characters:

    String s1 = "abbcccdeeffghhhhhiiaaabb";

      // String ans = compressString(s1);

      String ans = compressString2(s1);


      System.out.println(ans);

  }
}
