package LINKEDLIST;
class linkedlist{
    Node head;
    Node tail;
    int size;
    void addatTail(int x){
        Node t = new Node(x);
        if(tail==null) {
            addathead(x);
            return;
        }
        else {

            tail.next = t;
            tail = t;
        }
        size++;
    }
    void addathead(int x){
        Node t=new Node(x);
        if(head==null) head=tail=t;
        else{
            t.next=head;
            head=t;
        }
        size++;
    }
    void insert(int val,int idx){
        if(idx<0 || idx>size) System.out.println("Invalid index!");
        else if(idx==0) addathead(val);
        else if(idx==size) addatTail(val);
        else{
            Node temp=head;
            for(int i=0;i<idx;i++){
                temp=temp.next;
            }
            Node t=new Node(val);
            t.next=temp.next;
            temp.next=t;
            size++;

        }
    }
    void deleteathead(){
        if(head==null){
            System.out.println("empty list");
        }
        head=head.next;
        if(head==null) tail=null;
        size--;
    }
    int get(int idx){
        Node t=head;
        for(int i=0;i<idx;i++){
            t=t.next;
        }
        return t.val;

    }
    void display(){
        Node t=head;
        if (head==null) return;
        else{
            while(t!=null){
                System.out.print(t.val+" ");
                t=t.next;
            }
            System.out.println();
        }
    }
}
public class linkedlistdatastructure {
    static void main() {
        linkedlist  ll=new linkedlist();
        ll.addatTail(10);
        ll.addatTail(30);
        ll.addatTail(40);
        ll.addatTail(50);
        ll.addathead(22);
        ll.display();
        ll.deleteathead();
        ll.display();
        System.out.println(ll.size);
        ll.insert(20,0);
        ll.display();
        System.out.println(ll.get(2));
    }



}
