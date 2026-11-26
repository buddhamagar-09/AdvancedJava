package javaBean;


public class Product {
    private int productId;
    private String name;
    private double price;

    public Product() { }                     // no-arg constructor (required)

    public int getProductId()            { return productId; }
    public void setProductId(int id)     { this.productId = id; }

    public String getName()              { return name; }
    public void setName(String n)        { this.name = n; }

    public double getPrice()             { return price; }
    public void setPrice(double p)       { this.price = p; }
}