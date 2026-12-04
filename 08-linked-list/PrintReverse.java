import java.util.Scanner;

public class PrintReverse {
    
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
    public static void printReverse(Node<Integer> head){
        if(head==null){
            return;
        }
        printReverse(head.next);
        System.out.print(head.data+" ");
    }

    public static void main(String[] args){
        Node<Integer> head = takeInput();
        printReverse(head);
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