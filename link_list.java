public class link_list{
    class Node{
        int data;
        Node next;
    }
    private Node head;
    private Node tail;
    int size = 0;
    public void addFirst(int val){
        Node nn = new Node();
        nn.data = val;
        if(size==0){
            head = nn;
            tail = nn;
            size++;
        }
        else{
            nn.next = head;
            head = nn;
            size++;
        }
    }
    public void addLast(int val){ 
        Node nn = new Node();
        nn.data = val;
        if(size==0){
            addFirst(val);

    }
    else{
        tail.next = nn;
        tail = nn;
        size++;
    }
    }
    public void print(){
        print(head);
    }
    private void print(Node head){
        Node temp = head;
        while(temp.next != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
    }
}
public Node getNode(int idx){

}
public void addAtanyIndex(int val,int idx){

}
public int removeFirst(){

}
public int removeLast(){

}
}