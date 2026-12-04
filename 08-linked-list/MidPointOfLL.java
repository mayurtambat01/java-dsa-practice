import java.util.Scanner;

public class MidPointOfLL {

    public static Node<Integer> takeInput(){
        Node<Integer> head = null,tail = null;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your list");
        int data = s.nextInt();

        while(data != -1){
            Node<Integer> newNode = new Node<>(data);
            if(head==null){
                head = newNode;
                tail = newNode;
            }else{
                tail.next = newNode;
                tail = newNode;
            }
            data = s.nextInt();
        }
        s.close();
        return head;
    }
    public static Node<Integer> midPoint(Node<Integer> head){
        Node<Integer> slow = head,fast = head;
        while((fast.next != null)&&(fast.next.next != null)){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static void main(String[] args){
        Node<Integer> head = takeInput();
        Node<Integer> mid = midPoint(head);
        System.out.println("Mid point of list is: "+mid.data);
    }
}
class Node<T>{
    T data;
    Node<T> next;

    Node(T data){
        this.data = data;
        next = null;
    }
}
