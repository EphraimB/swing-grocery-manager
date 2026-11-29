package model;

/**
 *
 * Recipe.java
 *
 * Author: Ephraim Becker
 *
 * The recipe model
 */
public class Recipe {

    // Class fields
    private int id;
    private String name;

    /**
     * Constructor
     *
     * @param id The recipe id
     * @param name The name of the recipe
     */
    public Recipe(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Makes it return the name
    @Override
    public String toString() {
        return name;
    }

    // Getters
    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}
