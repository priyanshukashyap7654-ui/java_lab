import java.util.Scanner;

public class Q1 {
    static class Node {
        int val;
        Node prev;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    static Node createDLL(Scanner sc, int n) {
        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());
            if (head == null || tail == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }
        return head;
    }

    static void printBothWays(Node head) {
        if (head == null) {
            System.out.println();
            System.out.println();
            return;
        }

        Node temp = head;
        Node tail = null;

        while (temp != null) {
            System.out.print(temp.val + (temp.next != null ? " " : ""));
            tail = temp;
            temp = temp.next;
        }
        System.out.println();

        temp = tail;
        while (temp != null) {
            System.out.print(temp.val + (temp.prev != null ? " " : ""));
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Node head = createDLL(sc, n);
        printBothWays(head);
        sc.close();
    }
}