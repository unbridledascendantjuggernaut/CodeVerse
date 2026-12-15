// ArrayList is a part of Dynamic Array.

// import java.util.Scanner; // package for taking input by user
import java.util.ArrayList; // package for taking an arraylist in java or a part of dsa




class Introduction{
  public static void main(String[] args){
    ArrayList <Integer> al = new ArrayList<>(); // syntax of an ArrayList

    // for add:

    al.add(2);
    al.add(5);
    al.add(21);


    // for set at any particular index of any value;

    al.set(1,26);

    // for getting the value:

    // al.get(1);

    // for checking the get value by using output

    System.out.println(al.get(1)); // syntax of get:

    // for finding the size:

    // al.size(); // the syntax of finding the size.

    System.out.println(al.size()); // for printing the size output -> for checking

    // if remove any value from any index:

    // al.remove(idx);

    al.remove(0);

    
  }
}