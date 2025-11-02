
public class OrderQueue {
    public Node  head;
    public Node tail;

    public OrderQueue(){
        this.head = null;
        this.tail = null;
    }
    public boolean isEmpty(){
        return head == null;
    }
    public void enqueue(String data){
        Node newOrder = new Node(data);
        if(head == null){
            this.head = newOrder;
            this.tail = newOrder;
        }
        else{
            this.tail.next = newOrder;
            tail = newOrder;
        }
        System.out.println(newOrder.data);
    }
    public String dequeue(){
        if(isEmpty()){
            System.out.println("The list is empty");
            return null;
        }
        String temp = head.data;
        head = head.next;
        if(head == null){
            tail = null;
        }
        System.out.println(temp + "is deleted.");
        return temp;
    }
    public String peek(){
        if(isEmpty()){
            return "There no order";
        }
        System.out.println("First order is: " + head.data);
        return head.data;
    }
    public void printOrder(){
        Node current = head;
        if(isEmpty()){
            System.out.println("Queue is empty.");
            return;
        }
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println();
    }
}
