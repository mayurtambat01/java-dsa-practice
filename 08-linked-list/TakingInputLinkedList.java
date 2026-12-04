import java.util.Scanner;

public class TakingInputLinkedList {
  
    public static Node<Integer> takeInput(){
        Node<Integer> head = null,tail = null;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your list");
        int data = s.nextInt();

        while(data != -1){
            Node<Integer> newNode = new Node<>(data);
            if(head == null){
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
    public static void print(Node<Integer> head){
        while (head != null) {
            System.out.print(head.data+" ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args){
        Node<Integer> head = takeInput();
        print(head);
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