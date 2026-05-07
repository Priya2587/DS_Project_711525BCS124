package messagingsystem;

import java.util.*;
class Message {
    String text;
    int priority;

    Message(String text, int priority) {
        this.text = text;
        this.priority = priority;
    }
}

public class messagingsystem {

    static ArrayList<Message> list = new ArrayList<>();
    static void insert(String text, int priority) {
        list.add(new Message(text, priority));
    }
    static void display() {
        if (list.isEmpty()) {
            System.out.println("No messages available");
            return;
        }

        for (Message m : list) {
            System.out.println(m.text + " (Priority: " + m.priority + ")");
        }
    }
    static void heapify(int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && list.get(left).priority > list.get(largest).priority) {
            largest = left;
        }

        if (right < n && list.get(right).priority > list.get(largest).priority) {
            largest = right;
        }
   if (largest != i) {
            Collections.swap(list, i, largest);
            heapify(n, largest);
        }
    }
    static void heapSort() {
        int n = list.size();
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(n, i);
        }
        for (int i = n - 1; i > 0; i--) {
            Collections.swap(list, 0, i);
            heapify(i, 0);
        }
    }
    static void search(String key) {
        boolean found = false;

        for (Message m : list) {
            if (m.text.equalsIgnoreCase(key)) {
                System.out.println("Found: " + m.text + " (Priority: " + m.priority + ")");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Message not found");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- Messaging System ---");
            System.out.println("1. Insert Message");
            System.out.println("2. Display Messages");
            System.out.println("3. Sort by Priority (Heap Sort)");
            System.out.println("4. Search Message");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine(); 

            switch (ch) {

                case 1:
                    System.out.print("Enter message: ");
                    String msg = sc.nextLine();

                    System.out.print("Enter priority: ");
                    int p = sc.nextInt();

                    insert(msg, p);
                    break;

                case 2:
                    display();
                    break;

                case 3:
                    heapSort();
                    System.out.println("Messages sorted by priority");
                    break;

                case 4:
                    System.out.print("Enter message to search: ");
                    String key = sc.nextLine();
                    search(key);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}


