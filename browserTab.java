package capstone;

import java.util.*;

class Tab {
    String url;
    Tab next, prev;

    Tab(String url) {
        this.url = url;
    }
}

class Browser {
    Tab head = null;
    Tab current = null;

    Stack<String> closedTabs = new Stack<>();
    Stack<String> tempStack = new Stack<>();

    void openTab(String url) {
        Tab newTab = new Tab(url);

        if (head == null) {
            head = newTab;
            current = newTab;
        } else {
            current.next = newTab;
            newTab.prev = current;
            current = newTab;
        }
        System.out.println("Opened: " + url);
    }

    void nextTab() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Current Tab: " + current.url);
        } else {
            System.out.println("No next tab");
        }
    }

    void prevTab() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Current Tab: " + current.url);
        } else {
            System.out.println("No previous tab");
        }
    }

    void closeTab() {
        if (current == null) return;

        closedTabs.push(current.url);
        System.out.println("Closed: " + current.url);

        if (current.prev != null)
            current.prev.next = current.next;

        if (current.next != null)
            current.next.prev = current.prev;

        if (current == head)
            head = current.next;

        if (current.next != null)
            current = current.next;
        else
            current = current.prev;
    }

    void reopenTab(int pos) {
        if (closedTabs.isEmpty()) {
            System.out.println("No recently closed tabs");
            return;
        }

        if (pos <= 0 || pos > closedTabs.size()) {
            System.out.println("Invalid position");
            return;
        }

        for (int i = 1; i < pos; i++) {
            tempStack.push(closedTabs.pop());
        }

        String url = closedTabs.pop();
        openTab(url);
        System.out.println("Reopened: " + url);

        while (!tempStack.isEmpty()) {
            closedTabs.push(tempStack.pop());
        }
    }

    void searchTab(String key) {
        Tab temp = head;

        while (temp != null) {
            if (temp.url.equalsIgnoreCase(key)) {
                System.out.println("Tab Found: " + temp.url);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Tab not found");
    }

    void clearAllTabs() {
        head = null;
        current = null;
        closedTabs.clear();
        System.out.println("All tabs cleared");
    }

    void display() {
        Tab temp = head;

        if (temp == null) {
            System.out.println("No tabs open");
            return;
        }

        System.out.println("\n--- Open Tabs ---");

        while (temp != null) {
            if (temp == current)
                System.out.println("[ " + temp.url + " ]  <-- Current");
            else
                System.out.println(temp.url);
            temp = temp.next;
        }

        System.out.println("\nCurrent Tab: " + current.url);
    }
}

public class browserTab {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Browser b = new Browser();

        while (true) {
            System.out.println("\n-------- The Features of the Browser --------\n");
            System.out.println("\n1. Open new tab \n2. Move to Next tab \n3. Move to Previous tab \n4. Close the tab \n5. Display all tabs \n6. Search the specific tab \n7. Reopen the tab \n8. Clear All tabs \n9. Exit");
            System.out.print("\nEnter one of the above options : ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter URL: ");
                    b.openTab(sc.nextLine());
                    break;

                case 2:
                    b.nextTab();
                    break;

                case 3:
                    b.prevTab();
                    break;

                case 4:
                    b.closeTab();
                    break;

                case 5:
                    b.display();
                    break;

                case 6:
                    System.out.print("Enter URL to search: ");
                    b.searchTab(sc.nextLine());
                    break;

                case 7:
                    System.out.print("Enter position to reopen (1 = last closed): ");
                    int pos = sc.nextInt();
                    b.reopenTab(pos);
                    break;

                case 8:
                    b.clearAllTabs();
                    break;

                case 9:
                    System.exit(0);
            }
        }
    }
}