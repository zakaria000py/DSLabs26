package SinglyLinkedList;

import java.util.Arrays;

public class Main {
   public static void main(String[] args) {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<Integer>();


       list.addFirst(10);
       list.addFirst(20);
       list.addLast(30);
       list.addPosition(40,2);
       list.Display();
       list.removFirst();
       list.Display();






       System.out.println();

    }
}
