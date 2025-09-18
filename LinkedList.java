import java.util.Scanner;
class Node{
    int val;
    Node next;
    Node(int v){
        val = v;
        next = null;
    }
}
class Linked{
    Node head;
    void insert_at_head(int val){
        Node newnode = new Node(val);
        if(head == null){
            head = newnode;
        }
        else{
            newnode.next = head;
            head = newnode;
        }
    }
    void insert_at_tail(int val){
        Node newnode = new Node(val);
        if(head == null){
            head = newnode;
        }
        else{
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = newnode;
        }
    }
    void delete_at_head(){
        if(head == null){
            System.out.println("the list is empty we can not able to delete at head");
        }
        else{
            head = head.next;
        }
    }
    void delete_at_tail(){
        if(head == null){
            System.out.println("the list is empty we can not able to delete at tail");
        }
        else if(head.next == null){
            head = null;
        }
        else{
            Node temp = head;
            while(temp.next.next != null){
                temp = temp.next;
            }
            temp.next = null;
        }
    }
    void display(){
        if(head == null){
            System.out.println("the list is empty we can not able to print the elements");
        }
        else{
            Node temp = head;
            while(temp != null){
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }
}
public class LinkedList {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        Linked list = new Linked();
        while(true){
            System.out.println("1.insert_at_head \n 2.insert_at_tail \n 3.delete_at_head \n 4.delete_at_tail \n 5.display \n");
            int ch = read.nextInt();
            if(ch == 1){
                int val = read.nextInt();
                list.insert_at_head(val);
            }
            else if(ch == 2){
                int val = read.nextInt();
                list.insert_at_tail(val);
            }
            else if(ch == 3){
                list.delete_at_head();
            }
            else if(ch == 4){
                list.delete_at_tail();
            }
            else if(ch == 5){
                list.display();
            }
            else{
                System.out.println("invalid choice");
                break;
            }
        }
        read.close();
    }
}
