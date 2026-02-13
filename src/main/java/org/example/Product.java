package org.example;

public class Product {
    private int productId;
    private String productName;
    private double price;
    private String brand;
    private String category;
    private int rating;
    private int discountPercentage;

    public Product(int productId, String productName, double price, String brand, String category, int rating, int discountPercentage) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.brand = brand;
        this.category = category;
        this.rating = rating;
        this.discountPercentage = discountPercentage;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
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
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public int getDiscountPercentage() {
        return discountPercentage;
    }

    public void setDiscountPercentage(int discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", price=" + price +
                ", brand='" + brand + '\'' +
                ", category='" + category + '\'' +
                ", rating=" + rating +
                ", discountPercentage=" + discountPercentage +
                '}';
    }
}
