package RestaurantOrderManagement;

public class LinkedQueue<T> {
    private Node<T> head, tail;
    private int count;

    LinkedQueue() {
        head = null;
        tail = null;
        count = 0;
    }
    //operations
    //enqueue
    public void enqueue(T element){
        Node<T> node = new Node<>(element);
        if(isEmpty()){
            head =node;
            tail = node;
        }
        else{
            tail.setNext(node);
            tail = node;
        }
        count++;
    }

    //dequeue
    public T dequeue(){
        if(isEmpty())
            return null;
        T removed = head.getElement();
        head = head.getNext();
        count--;
        if(isEmpty())
            tail = null;
        return removed;
    }
    // first element
    public T first() {
        if (isEmpty())
            return null;
        return head.getElement();
    }
    // last element
    public T last() {
        if (isEmpty())
            return null;
        return tail.getElement();
    }

    // isempty
    public boolean isEmpty() {
        return count == 0;
    }

    //size
    public int size() {
        return count;
    }
    //display
    public void display(){
        if(isEmpty())
            return;
        Node<T> currentAddress = head;
        while (currentAddress != null){
            System.out.println(currentAddress.getElement());
            currentAddress = currentAddress.getNext();
        }
    }

    //clear
    public void clear(){
        head    = null;
        tail = null;
        count=0;
        System.out.println("cleared");
    }
}
