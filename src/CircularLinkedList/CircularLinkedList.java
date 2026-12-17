package CircularLinkedList;

public class CircularLinkedList<E> {
    private Node<E> tail=null;
    private int size=0;

    public int size() {return size;}
    public boolean isEmpty(){return size()==0;}
    public void addFirst(E data){
        Node<E> newNode= new Node<E>(data,null);
        if (isEmpty()){
            tail=newNode;
            newNode.setNext(tail);
        }
        else {
            newNode.setNext(tail.getNext());
            tail.setNext(newNode);
        }
        size++;
    }
    public void addLast(E data){
        addFirst(data);
        tail=tail.getNext();
    }
    public E getFirst(){
        if (isEmpty()) return null;
        return tail.getNext().getData();
    }
    public E getLast(){
        if (isEmpty()) return null;
        return tail.getData();
    }
    public E removeFirst(){
        if (isEmpty()) return null;
        E delete = tail.getNext().getData();
        if (tail==tail.getNext()){
            tail=null;
        }
        else {
            tail.setNext(tail.getNext().getNext());
        }
        size--;
        return delete;
    }
    public E removeLast(){
        if (isEmpty()) return null;
        E delete = tail.getData();
        if (size==1) tail=null;
        else {
          Node<E>  temp=tail.getNext();
            while (temp.getNext()!=tail){
                temp=temp.getNext();
            }
            temp.setNext(tail.getNext());
            tail=temp;
        }
        size--;
        return delete;
    }
    public void Display(){
        if (isEmpty()) System.out.println("this list is empty");
        Node<E> temp=tail.getNext();
        do {
            System.out.println(temp.getData()+"--->");
            temp=temp.getNext();
        }while (temp!=tail.getNext());

    }






    class Node<E> {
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
