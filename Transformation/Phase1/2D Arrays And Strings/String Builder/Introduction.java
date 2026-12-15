class Introduction{

  // This is for string builder Syntax Introduction and how to use it in this for this to understand, logic an basic:

  // 1. syntax
  // 2. add at end
  // 3. convert
  // 4. set
  // 5. size
  // 6. get


  public static void main(String[] args){

    // 1. Intializing an String Builder:

    StringBuilder sb = new StringBuilder(); // Note-1: (Format on every Topic's)


    // 2. add at end:

    sb.append("ab");


    // check:

    System.out.println(sb); // ab

    // 3. convert:

    sb.toString();

    // check:

    System.out.println(sb); // ab

    // 4. set:

    // format:
    // sb.setCharAt(idx, "character koii sa bhi");

    // real:
    sb.setCharAt(2,'a'); 

    // check:

    System.out.println(sb); // aa

    // 5. size:

    // format:
    // sb.length();

    // real:
    // sb.length();

    // check:
    System.out.println(sb.length()); //note-1  // 2
    // 6. get:

    // format:
    // sb.charAt(idx);

    // real.
    // sb.charAt(1);

    // check:
    
    System.out.println(sb.charAt(1)); // a


  }
}