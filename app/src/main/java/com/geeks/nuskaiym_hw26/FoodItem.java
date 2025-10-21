package com.geeks.nuskaiym_hw26;

public class FoodItem {
    private String name;
    private String price;
    private int image;
    private float rating;
    private String category;

    public FoodItem(String name, String price, int image, float rating, String category) {
        this.name = name;
        this.price = price;
        this.image = image;
        this.rating = rating;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
