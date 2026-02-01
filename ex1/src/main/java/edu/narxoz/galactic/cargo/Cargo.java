package edu.narxoz.galactic.cargo;

public class Cargo {
    private double weightKg;
    private String description;

    public String getDescription() {
        return description;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public Cargo(double weightKg, String description){
        if (weightKg <= 0)
            throw new IllegalArgumentException("Can not be negative");
        this.description = description;
        this.weightKg = weightKg;
    }

}
