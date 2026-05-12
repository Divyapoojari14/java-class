class Product {
    private String productName;
    private double price;
    public Product(String productName, double price) {
        this.productName = productName;
        this.setPrice(price);   
    }
    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative!");
        }
    }
    public static void main(String[] args) {
        Product p1 = new Product("Laptop", 50000);
        System.out.println("Product Name: " + p1.getProductName());
        System.out.println("Price: " + p1.getPrice());
        p1.setPrice(45000);
        System.out.println("Updated Price: " + p1.getPrice());
        p1.setPrice(-1000);
    }
}