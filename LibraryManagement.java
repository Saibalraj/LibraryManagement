import java.util.*;

class Book {
    String id, title;
    boolean available = true;
    Book(String id, String title) { this.id=id; this.title=title; }
    public String toString() { return id + " | " + title + " | " + (available?"Available":"Borrowed"); }
}

public class LibraryManagement {
    private static Map<String, Book> books = new LinkedHashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Add Book 2.View Books 3.Borrow 4.Return 5.Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt(); sc.nextLine();
            switch (ch) {
                case 1: add(); break;
                case 2: view(); break;
                case 3: borrow(); break;
                case 4: ret(); break;
                default: System.out.println("Thank you! Visit Again"); return;
            }
        }
    }

    private static void add() {
        System.out.print("Book ID: "); String id = sc.nextLine();
        if (books.containsKey(id)) { System.out.println("ID exists."); return; }
        System.out.print("Title: "); String title = sc.nextLine();
        books.put(id, new Book(id, title));
        System.out.println("Added.");
    }

    private static void view() {
        System.out.println("\nLibrary Books:");
        books.values().forEach(System.out::println);
    }

    private static void borrow() {
        System.out.print("Book ID to borrow: "); String id = sc.nextLine();
        Book b = books.get(id);
        if (b==null) { System.out.println("Not found."); return; }
        if (!b.available) { System.out.println("Already borrowed."); return; }
        b.available = false; System.out.println("You borrowed: " + b.title);
    }

    private static void ret() {
        System.out.print("Book ID to return: "); String id = sc.nextLine();
        Book b = books.get(id);
        if (b==null) { System.out.println("Not found."); return; }
        if (b.available) { System.out.println("Book wasn't borrowed."); return; }
        b.available = true; System.out.println("Returned: " + b.title);
    }
}
