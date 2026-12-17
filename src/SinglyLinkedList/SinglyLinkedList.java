package SinglyLinkedList;

public class SinglyLinkedList<E> {


    private Node<E> head;
    private Node<E> tail;
    private int size=0;

    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size()==0;
    }

    public void addFirst(E data){
        Node<E> newNode= new Node<E>(data,head);
        head=newNode;
        if (isEmpty())
            tail=head;
        size++;
    }
    public E gitFirst(){
        if (isEmpty()) return null;
        return head.getData();
    }
    public E removFirst(){
        E delet=head.getData();
        head=head.getNext();
        if (isEmpty())
            tail=head;
        return delet;
    }

    public void addLast(E data){
        Node<E> newNode= new Node<E>(data,null);
        if (isEmpty())
            head=newNode;
        else
         tail.setNext(newNode);
        tail=newNode;
        size++;
    }

    public E getLast(){
        if (isEmpty()) return null;
        return tail.getData();
    }
    public E removLast(){
        if (isEmpty()) return null;
        E delete= tail.data;
        if (head==tail){
            head=tail=null;
        }
        else {
            Node<E> temp = head;
            while (temp.getNext()!=tail){
                temp=temp.getNext();
            }
            tail=temp;
            tail.setNext(null);
        }
        size--;
        return delete;
    }
    public void addPosition(E data,int position) {
        if (position<=0 || position>size+1)
            throw new IllegalArgumentException("invalid position");
        Node<E> newNode = new Node<E>(data, null);
            int num=1;
            Node<E> temp=head;
            while (num+1<position){
                num++;
                temp=temp.getNext();
            }
            newNode.setNext(temp.getNext());
            temp.setNext(newNode);
            if (newNode.getNext()==null)
                tail=newNode;
        size++;
    }
    public void Display(){
        Node<E> temp=head;
        while (temp!=null){
            System.out.println(temp.getData());
            temp=temp.getNext();
        }
    }



    public class Node<E> {

        private E data;
        private Node<E> next;

        public Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }

        public E getData() {
            return data;
        }

        public void setData(E data) {
            this.data = data;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }
    }

}
