package com.unitconverter.converterapp.models;

import java.util.Arrays;
import java.util.List;

public class UnitRegistry {
    // Пример — только масса. Можно добавить другие типы и расширить
    public static final Unit GRAM = new Unit("грамм", UnitType.MASS, 1.0);
    public static final Unit KILOGRAM = new Unit("килограмм", UnitType.MASS, 1000.0);
    public static final Unit POUND = new Unit("фунт", UnitType.MASS, 453.59237);
    public static final Unit OUNCE = new Unit("унция", UnitType.MASS, 28.3495);

    public static List<Unit> getAllUnits() {
        return Arrays.asList(GRAM, KILOGRAM, POUND, OUNCE);
    }
}
