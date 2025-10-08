package dev.igor.models;

public class Product {
    private String id;
    private String category;
    private String description;
    private String price;

    public Product(String id, String category, String description, String price) {
        this.id = id;
        this.category = category;
        this.description = description;
        this.price = price;
    }

    public Product() {
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getPrice() {
        return price;
    }
    public void setPrice(String price) {
        this.price = price;
    }
    
    @Override
    public String toString() {  
        return "Product [id=" + id + ", category=" + category + ", description=" + description + ", price=" + price + "]";
    }
}
