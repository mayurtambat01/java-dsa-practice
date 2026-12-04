import java.util.Scanner;

public class InsertNodeRecursive {

	public static Node<Integer> takeInput(){
		Scanner s = new Scanner(System.in);
		Node<Integer> head = null,tail = null;
		int data = s.nextInt();
		
		while(data != -1) {
			Node<Integer> newNode = new Node<Integer>(data);
			if(head==null) {
				head = newNode;
				tail = newNode;
			}else {
				tail.next = newNode;
				tail = newNode;
			}
			data = s.nextInt();
		}
		s.close();
		return head;
	}
	public static void print(Node<Integer> head) {
		if(head==null) {
			return;
		}
		System.out.print(head.data+" ");
		print(head.next);
	}
	public static Node<Integer> insertR(Node<Integer> head,int data,int pos){
        if(pos==0){
            Node<Integer> newNode = new Node<>(data);
            newNode.next = head;
            return newNode;
        }
        head.next = insertR(head.next, data, pos-1);
        return head;
    }
	
	public static void main(String[] args) {
		Node<Integer> head = takeInput();
		head = insertR(head, 60, 5);
		print(head);
	}
}
