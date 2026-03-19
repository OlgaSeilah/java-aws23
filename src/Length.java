import java.math.BigDecimal;
import java.math.RoundingMode;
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

        BigDecimal firstNumber = new BigDecimal(thisInMeters.number).setScale(4, RoundingMode.HALF_UP);
        BigDecimal secondNumber = new BigDecimal(otherInMeters.number).setScale(4, RoundingMode.HALF_UP);

        return new Length(firstNumber.subtract(secondNumber).doubleValue(), LengthUnit.M);
    }


    public Length plus(Length otherLength) {
        Length thisInMeters = this.convert(LengthUnit.M);
        Length otherInMeters = otherLength.convert(LengthUnit.M);

        BigDecimal firstNumber = new BigDecimal(thisInMeters.number).setScale(4, RoundingMode.HALF_UP);
        BigDecimal secondNumber = new BigDecimal(otherInMeters.number).setScale(4, RoundingMode.HALF_UP);

        return new Length(firstNumber.add(secondNumber).doubleValue(), LengthUnit.M);
    }

    public Length convert(LengthUnit targetUnit) {
        double count = this.number / this.lengthUnit.unit * targetUnit.unit;
        return new Length(count, targetUnit);
    }

    @Override
    public String toString() {
        BigDecimal bDNumber = new BigDecimal(this.number);

        if (bDNumber.scale() == 0) {
            return bDNumber + this.lengthUnit.unitName;
        }

        return bDNumber.setScale(1, RoundingMode.HALF_UP) + this.lengthUnit.unitName;
    }


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Length length)) return false;

        Length thisInMeters = this.convert(LengthUnit.M);
        Length otherInMeters = length.convert(LengthUnit.M);

        BigDecimal firstNumber = new BigDecimal(thisInMeters.number).setScale(4, RoundingMode.HALF_UP);
        BigDecimal secondNumber = new BigDecimal(otherInMeters.number).setScale(4, RoundingMode.HALF_UP);

        return firstNumber.compareTo(secondNumber) == 0;
    }

    @Override
    public int hashCode() {
        BigDecimal inMeters = new BigDecimal(this.convert(LengthUnit.M).number)
                .setScale(4, RoundingMode.HALF_UP);
        return Objects.hash(inMeters);
    }

    public double getNumber() {
        return number;
    }

}
