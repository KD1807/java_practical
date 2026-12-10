package Abc;

import java.util.*;

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> ids = new ArrayList<Integer>();
        HashMap<Integer, String> books = new HashMap<Integer, String>();

        int choice;

        do {
            System.out.println("\n1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Display Books");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (books.containsKey(id)) {
                        System.out.println("Book ID already exists!");
                    } else {
                        System.out.print("Enter Book Name: ");
                        String name = sc.nextLine();

                        ids.add(id);
                        books.put(id, name);
                        System.out.println("Book added successfully.");
                    }
                    break;


                case 2:
                    System.out.print("Enter Book ID to delete: ");
                    id = sc.nextInt();

                    if (books.containsKey(id)) {
                        books.remove(id);
                        ids.remove(Integer.valueOf(id));
                        System.out.println("Book deleted successfully.");
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to search: ");
                    id = sc.nextInt();

                    if (books.containsKey(id)) {
                        System.out.println("Book Name: " + books.get(id));
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Book ID to update: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    if (books.containsKey(id)) {
                        System.out.print("Enter new Book Name: ");
                        String name = sc.nextLine();

                        books.put(id, name);
                        System.out.println("Book updated successfully.");
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 5:
                    System.out.println("Library Books:");
                    for (int bookId : ids) {
                        System.out.println(bookId + " : " + books.get(bookId));
                    }
                    break;

                case 6:
                    System.out.println("Exiting Library System.");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
