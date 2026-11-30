// import java.util.LinkedList;

class Node{ // creating class
  int data;
  Node next;

  public Node(int data){ // default constructor
    this.data = data;
  }


}
class LinkedList{ // class
  Node head;
  Node tail;
  int size;

  public LinkedList(){ // default constructor
    this.head = null;
    this.tail = null;
    this.size = 0;
  }

  // add a node at the end of the linkedlist:
  public void addLast(int val){ // created a function
    Node newNode = new Node(val);

    if(head == null){
      this.head = newNode;
      this.tail = newNode;
    } else{
      tail.next = newNode;
      tail = newNode;
    }

    this.size++;
  }

  // add a node at the start of the linkedlist:
  public void addFirst(int val){

    Node newNode = new Node(val);

    if(head == null){
      this.head = newNode;
      this.tail = newNode;
    } else{
      newNode.next = head;
      head = newNode;
    }
    this.size++;
  }

  // remove a node from last
  public void removeLast(int val){
    if(head == null){ // l1
      System.out.println("No! Node will be exist here!");
      return;
    } else if(head == tail){ // l2
      head = null;
      tail = null;
    } else{
      Node temp = head; // l3
      while(temp!= tail){
        Node tempKaNext = temp.next; // l4
        temp = tempKaNext; // l4
      }

      temp.next = null; // removing last node
      tail = temp; // shifting tail

    }
    this.size--;
  }

  // remove a node from last
  public void removeFirst(int val){
   if(head == null){
    System.out.println("No Node available here !!!");
    return;
   } else if(head == tail){
    this.head = null;
    this.tail = null;
   } else{
    Node temp = head;
    Node tempKaNext = temp.next;
    temp = tempKaNext;
    head = temp;
   }
   this.size--;
  }

  // get node at:
  public Node getNodeAt(int idx){

    if(idx>=size || idx<0){ // base condition
      System.out.println("System out of bounds!!!");
      return null; // remembering point

    }
    Node temp = head; // l1

    for(int i=0;i<idx;i++){ // logic creating
     Node tempKaNext = temp.next;
     temp = tempKaNext;  
    }

    return temp;
  }

  // add node at:
  public Node addNodeAt(int idx){

  }

  // remove node at:
  public Node removeNodeAt(int idx){

  }

  // reverse Linked List data iteratively:
  public void reverseLinkedListDataIteratively(){

  }

  // reverse Linked List:
  public void reverseLinkedList(){

  }


  public void displayList(){
    Node temp = head;

    while(temp != null){

      // print
      System.out.print(temp.data + ", ");

      // find next
      Node tempKaNext = temp.next;

      // move to next
      temp = tempKaNext;
    }

    System.out.println(" ");
  }



}




class Main { // class
  public static void main(String[] args) {
    LinkedList ll = new LinkedList(); // call a object;


    // ll.addFirst(5);
    // ll.addFirst(10);
    // ll.addFirst(15);
    // ll.addFirst(20);

    

    System.out.println(ll.getNodeAt(2));

    ll.displayList();
  }
}