public enum LengthUnit {

    MM(1000., "MM"),
    CM(100., "CM"),
    M(1., "M"),
    KM(0.001, "KM");

    final double unit;
    final String unitName;

    LengthUnit(double unit, String unitName) {
        this.unit = unit;
        this.unitName = unitName;
    }


    public double between(Length firstLength, Length secondLength) {
        Length firstL = firstLength.convert(LengthUnit.this);
        Length secondL = secondLength.convert(LengthUnit.this);

        return secondL.getNumber() - firstL.getNumber();
    }
}
