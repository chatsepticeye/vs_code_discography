package LINKEDLIST;
class linkedlist{
    Node head;
    Node tail;
    int size;
    void addAtTail(int val){
        Node temp=new Node(val);
        if(tail==null) head=tail=temp;
        else{
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    void addAthead(int val){
        Node temp=new Node(val);
        if(head==null) head=tail=temp;
        else{
            temp.next=head;
            head=temp;
        }
        size++;

    }
    void deleteAthead(){
        if(head==null){
            System.out.println("List is Empty");
            return;
        }
        head=head.next;
        if(head==null) tail=null;
        size--;
    }
    void display(){
        if(head==null) return;
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}
public class LinkedListDATASTRUCTURE {
    static void main() {
        linkedlist ll=new linkedlist();
        ll.addAtTail(10);
        ll.addAtTail(33);
        ll.addAtTail(103);
        ll.addAtTail(888);
        ll.display();
        ll.addAthead(111);
        ll.display(); ll.display();
        ll.deleteAthead(); ll.display();
        System.out.println(ll.size);

    }
}
