public class main{
    class Node{
            int data;
            int next;

            Node(int data){
                this.data= data;
                this.next= next;
            }
    }
public static void main(String[] args){
    Node first = new Node(10);
    Node second = new Node(20);
    Node third = new Node(30);

    first.next= second;
    second.next = third;

    System.out.println(first.data);
    System.out.println(first.next.data);
    System.out.println(first.next.next.data);
}

}