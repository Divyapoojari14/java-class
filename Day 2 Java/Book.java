class Book {
    String title;
    String author;
    double price;
    void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("----------------------");
    }
    public static void main(String[] args) {
        Book b1 = new Book();
        b1.title = "Java Programming";
        b1.author = "James Gosling";
        b1.price = 450.0;
        Book b2 = new Book();
        b2.title = "Python Basics";
        b2.author = "Guido van Rossum";
        b2.price = 400.0;
        b1.displayDetails();
        b2.displayDetails();
    }
}