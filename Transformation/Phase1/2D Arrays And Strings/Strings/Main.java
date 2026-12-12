class Main{
  public static void main(String[] args){
    String s1 = "hello";
    String s2 = "hello";
    String s3 = new String("hello");
    String s4 = "hello";

    if(s1 == s2){
      System.out.println("s1 and s2 are equal");
    }

    if(s1 == s3){
      System.out.println("s1 and s3 are equal");
    }

    if(s1 == s4){
      System.out.println("s1 and s4 are equal");
    }
    if(s1.equals(s3)){ // first address check, for diff. add , it will check character's
      System.out.println("s1 and s3 is equal part 2");
    }
  }
}