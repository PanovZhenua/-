package com.unitconverter.converterapp.models;

public class Unit {
    private String name;
    private UnitType type;
    private double toBaseFactor; // коэф. пересчёта к базовой (например, граммы)

    public Unit(String name, UnitType type, double toBaseFactor) {
        this.name = name;
        this.type = type;
        this.toBaseFactor = toBaseFactor;
    }

    public String getName() {
        return name;
    }

    public UnitType getType() {
        return type;
    }

    // перевод значения из этой единицы в целевую
    public double convertTo(Unit to, double value) {
        double inBase = value * toBaseFactor;
        return inBase / to.toBaseFactor;
    }

    @Override
    public String toString() {
        return name;
    }
}
