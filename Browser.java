import java.util.Scanner;

class BrowserHistoryStack {
    private String[] stack;
    private int top;
    private int capacity;

    public BrowserHistoryStack(int size) {
        capacity = size;
        stack = new String[capacity];
        top = -1;
    }

    public void push(String url) {
        if (top == capacity - 1) {
            System.out.println("\n[!] History Full! Cannot visit: " + url);
            return;
        }
        stack[++top] = url;
        System.out.println("\n[+] Visited: " + url);
    }

    public String pop() {
        if (isEmpty()) {
            System.out.println("\n[!] No history to go back to!");
            return null;
        }
        String poppedUrl = stack[top--];
        System.out.println("\n[-] Navigated Back from: " + poppedUrl);
        return poppedUrl;
    }

    public String peek() {
        if (isEmpty()) {
            System.out.println("\n[!] No active page in history.");
            return null;
        }
        return stack[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("\n[!] Browser history is empty.");
            return;
        }
        System.out.println("\n--- Current History (Most Recent First) ---");
        for (int i = top; i >= 0; i--) {
            System.out.println((i == top ? "-> " : "   ") + stack[i]);
        }
        System.out.println("------------------------------------------");
    }
}

public class Browser {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter maximum browser history size: ");
        int historySize = scanner.nextInt();
        scanner.nextLine(); 

        BrowserHistoryStack history = new BrowserHistoryStack(historySize);
        boolean running = true;

        while (running) {
            System.out.println("\n=== BROWSER HISTORY MENU ===");
            System.out.println("1. Visit New Page (Push)");
            System.out.println("2. Click Back Button (Pop)");
            System.out.println("3. View Current Page (Peek)");
            System.out.println("4. Display Full History");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter URL to visit: ");
                    String url = scanner.nextLine();
                    history.push(url);
                    break;
                case 2:
                    history.pop();
                    break;
                case 3:
                    String current = history.peek();
                    if (current != null) {
                        System.out.println("\n[i] Current Page: " + current);
                    }
                    break;
                case 4:
                    history.display();
                    break;
                case 5:
                    running = false;
                    System.out.println("\nExiting browser simulation...");
                    break;
                default:
                    System.out.println("\n[!] Invalid choice. Please select between 1 and 5.");
            }
        }

        scanner.close();
    }
}