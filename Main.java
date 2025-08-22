package Book_Publisher;

public class Main {
    public static void main(String[] args) {
        // Create a publisher
        Publisher penguin = new Publisher("Penguin Books", "New York");

        // Create books and assign to publisher
        Book book1 = new Book("1984", "George Orwell", 1949, penguin);
        Book book2 = new Book("Animal Farm", "George Orwell", 1945, penguin);

        // Print book details
        System.out.println(book1);
        System.out.println(book2);
    }
}
