import java.util.Objects;

public class Length {

    private final double number;
    private final LengthUnit lengthUnit;

    public Length(double number, LengthUnit lengthUnit) {
        this.number = number;
        this.lengthUnit = lengthUnit;
    }

    public Length minus(Length otherLength) {
        Length thisInMeters = this.convert(LengthUnit.M);
        Length otherInMeters = otherLength.convert(LengthUnit.M);

        return new Length(thisInMeters.number - otherInMeters.number, LengthUnit.M);
    }


    public Length plus(Length otherLength) {
        Length thisInMeters = this.convert(LengthUnit.M);
        Length otherInMeters = otherLength.convert(LengthUnit.M);

        return new Length(thisInMeters.number + otherInMeters.number, LengthUnit.M);
    }

    public Length convert(LengthUnit targetUnit) {
        double count = this.number / this.lengthUnit.unit * targetUnit.unit;
        return new Length(count, targetUnit);
    }

    @Override
    public String toString() {
        int num = (int) this.number;

        return num + this.lengthUnit.unitName;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Length length)) return false;

        Length thisInMeters = this.convert(LengthUnit.M);
        Length otherInMeters = length.convert(LengthUnit.M);

        return thisInMeters.number == otherInMeters.number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, lengthUnit);
    }

    public double getNumber() {
        return number;
    }

}
