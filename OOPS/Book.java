public class Book {
    // Member variables - private
    private String name;
    private Author author;  // Book has an Author
    private double price;
    private int qtyInStock;
    
    // Parameterized Constructor
    public Book(String name, Author author, double price, int qtyInStock){
        this.name = name;
        this.author = author;
        this.price = price;
        this.qtyInStock = qtyInStock;
    }
    
    // Getters
    public String getName(){
        return name;
    }
    
    public Author getAuthor(){
        return author;
    }
    
    public double getPrice(){
        return price;
    }
    
    public int getQtyInStock(){
        return qtyInStock;
    }
    
    // Setters
    public void setName(String name){
        this.name = name;
    }
    
    public void setPrice(double price){
        this.price = price;
    }
    
    public void setQtyInStock(int qtyInStock){
        this.qtyInStock = qtyInStock;
    }
    
    // To print book details including author details
    public String toString(){
        return "Book[name=" + name + ", " + author.toString() + ", price=" + price + ", qtyInStock=" + qtyInStock + "]";
    }
    
    public static void main(String[] args) {
        // Create Author object
        Author a = new Author("J.K. Rowling", "jkrowling@email.com", 'F');
        
        // Create Book object
        Book b = new Book("Harry Potter", a, 499.99, 50);
        
        // Print all details
        System.out.println("Book Details:");
        System.out.println(b);
        
        System.out.println("\nAccessing using Getters:");
        System.out.println("Book Name: " + b.getName());
        System.out.println("Author Name: " + b.getAuthor().getName());
        System.out.println("Author Email: " + b.getAuthor().getEmail());
        System.out.println("Price: " + b.getPrice());
        System.out.println("Quantity: " + b.getQtyInStock());
        
        // Test setter
        b.setPrice(449.99);
        b.setQtyInStock(100);
        System.out.println("\nAfter updating:");
        System.out.println(b);
    }
}