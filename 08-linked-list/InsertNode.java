import java.util.Scanner;

public class InsertNode {
    
    public static Node<Integer> takeInput(){
        Node<Integer> head = null,tail = null;
        Scanner s = new Scanner(System.in);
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
    public static Node<Integer> insertNode(Node<Integer> head,int data,int pos){
        Node<Integer> newNode = new Node<>(data);
        if(pos==0){
            newNode.next = head;
            return newNode;
        }
        int i=0;
        Node<Integer> temp = head;

        while (i < pos-1) {
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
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
        head = insertNode(head,100,2);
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
