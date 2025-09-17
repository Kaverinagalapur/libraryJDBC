package model;

public class CalcOperation {
    private int id;
    private String name;
    private String expression;

    public CalcOperation(int id, String name, String expression) {
        this.id = id;
        this.name = name;
        this.expression = expression;
    }

    public int getId() { return id; }
    public String getName() { return name; }
}

