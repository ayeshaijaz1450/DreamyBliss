
package com.example.dreamybliss;

public class Dessert {

    public int id;
    public String name;
    public String description;
    public String time;
    public String ingredients;
    public String steps;
    public String imageUrl;

    public Dessert(
            int id,
            String name,
            String description,
            String time,
            String ingredients,
            String steps,
            String imageUrl) {

        this.id = id;
        this.name = name;
        this.description = description;
        this.time = time;
        this.ingredients = ingredients;
        this.steps = steps;
        this.imageUrl = imageUrl;
    }
}
