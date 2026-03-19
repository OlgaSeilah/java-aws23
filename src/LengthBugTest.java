import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LengthBugTest {
    // 1. Floating point precision — берём числа, которые дают реальную погрешность
    @Test
    void testEqualsFloatingPointPrecision() {
        Length a = new Length(1, LengthUnit.MM);
        Length b = new Length(0.001, LengthUnit.M); 
        assertEquals(a, b);
    }

    @Test
    void testEqualsFloatingPointPrecision1() {
        Length a = new Length(45, LengthUnit.M);
        Length b = new Length(45_000, LengthUnit.MM);
        assertEquals(a, b);
    }
    @Test
    void testEqualsFloatingPointPrecision2() {
        Length a = new Length(1, LengthUnit.MM);
        Length b = new Length(0.000001, LengthUnit.KM);
        assertEquals(a, b);
    }

    @Test
    void testEqualsFloatingPointPrecision3() {
        Length a = new Length(0.0578, LengthUnit.KM);
        Length b = new Length(57.8, LengthUnit.M);
        assertEquals(a, b);
    }

    // 2. hashCode не соответствует equals
    @Test
    void testHashCodeConsistencyWithEquals() {
        Length a = new Length(10, LengthUnit.M);
        Length b = new Length(1000, LengthUnit.CM);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    // 3. toString обрезает дробную часть
    @Test
    void testToStringWithDecimal() {
        Length a = new Length(5.7, LengthUnit.M);
        assertEquals("5.7M", a.toString()); // упадёт, вернёт "5M"
    }

    @Test
    void testToStringWithDecimal1() {
        Length a = new Length(1000.0000, LengthUnit.M);
        assertEquals("1000M", a.toString());
    }

    @Test
    void testToStringWithDecimal2() {
        Length a = new Length(45.0001, LengthUnit.M);
        assertEquals("45.0M", a.toString());
    }

//    @Test
//    void testToStringWithDecimal3() {
//        Length a = new Length(5.7, LengthUnit.M);
//        assertEquals("5.7M", a.toString());
//    }

    @Test
    void testPlusPreservesUnit() {
        Length a = new Length(10, LengthUnit.CM);
        Length b = new Length(10, LengthUnit.CM);
        Length result = a.plus(b);
        assertEquals("20CM", result.toString());
    }

    @Test
    void testMinusPreservesUnit() {
        Length a = new Length(30, LengthUnit.CM);
        Length b = new Length(10, LengthUnit.CM);
        Length result = a.minus(b);
        assertEquals("20CM", result.toString()); // упадёт, вернёт "0M"
    }

}
