package CircularLinkedList;

import SinglyLinkedList.SinglyLinkedList;

public class Main {
   public static void main(String[] args) {
        CircularLinkedList<Integer> Clist = new CircularLinkedList<Integer>();


       Clist.addFirst(10);
       Clist.addFirst(20);
       Clist.addLast(30);
       Clist.Display();
       Clist.removeFirst();
       Clist.Display();





    }
}
