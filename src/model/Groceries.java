package model;

public class Groceries {

    private int id;
    private String grocery;
    private String category;
    private Unit unit;

    /**
     * Constructor
     *
     * @param id The grocery id
     * @param grocery The grocery name
     * @param category The category of the grocery
     * @param unit The unit of the grocery
     */
    public Groceries(int id, String grocery, String category, Unit unit) {
        this.id = id;
        this.grocery = grocery;
        this.category = category;
        this.unit = unit;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getGrocery() {
        return grocery;
    }

    public String getCategory() {
        return category;
    }

    public Unit getUnit() {
        return unit;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setGrocery(String grocery) {
        this.grocery = grocery;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    @Override
    public String toString() {
        return grocery;
    }
}
