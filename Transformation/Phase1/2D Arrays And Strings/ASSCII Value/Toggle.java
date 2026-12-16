import java.util.Scanner; // package

class Toggle { // class

  // toggle case:
  public static String toggleCase(String str) {
    StringBuilder sb = new StringBuilder();

    for (int i = 0; i < str.length(); i++) { // note for length:

      char ch = str.charAt(i);

      if ('a' <= ch && ch <= 'z') {
        char upperCase = (char) ('A' + (ch - 'a'));

        // char add at end
        sb.append(upperCase);

      } else if ('A' <= ch && ch <= 'Z') {
        char lowerCase = (char) ('a' + (ch - 'A'));

        // char end at end
        sb.append(lowerCase);

      } else {
        sb.append(ch);
      }

    }

    return sb.toString();
  }

  public static void main(String[] args) {
    Scanner scn = new Scanner(System.in); // system mein kuch bhi input lane ka tarika
    System.out.println("Enter toggle case - String for conversion");

    String str = scn.next(); // takening a str input

    String ans = toggleCase(str);

    System.out.println(ans);

    scn.close();

  }
}