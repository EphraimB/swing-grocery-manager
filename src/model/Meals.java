package model;

/**
 *
 * Meals.java
 *
 * Author: Ephraim Becker
 *
 * The meals model
 */
public class Meals {

    // Class fields
    private int id;
    private String name;

    /**
     * Constructor
     *
     * @param id The recipe id
     * @param name The name of the recipe
     */
    public Meals(int id, String name) {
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
