public class GenericNumericClass<T extends Number> {
    private T value;

    public GenericNumericClass(T value) {
        this.value = value;
    }
    
    
    public T getValue() {
        return value;
    }
    
    public void setValue(T value) {
        this.value = value;
    }

    public double getReciprocal() {
        if (value.doubleValue() == 0) {
            throw new ArithmeticException("Cannot calculate reciprocal of zero");
        }
        return 1.0 / value.doubleValue();
    }

    public double getFractionalPart() {
        double doubleValue = value.doubleValue();
        return doubleValue - Math.floor(doubleValue);
    }


    public static <T extends Number, U extends Number> boolean areAbsoluteValuesEqual(T num1, U num2) {
        double abs1 = Math.abs(num1.doubleValue());
        double abs2 = Math.abs(num2.doubleValue());
        
        double epsilon = 1e-10;
        return Math.abs(abs1 - abs2) < epsilon;
    }

    public <U extends Number> boolean isAbsoluteEqual(GenericNumericClass<U> other) {
        return areAbsoluteValuesEqual(this.value, other.value);
    }
    
    @Override
    public String toString() {
        return "GenericNumeric{" + "value=" + value + '}';
    }

    public static void main(String[] args) {
        GenericNumericClass<Integer> intNum = new GenericNumericClass<>(5);
        GenericNumericClass<Double> doubleNum = new GenericNumericClass<>(9.76);
        GenericNumericClass<Float> floatNum = new GenericNumericClass<>(3.14f);
        GenericNumericClass<Long> longNum = new GenericNumericClass<>(10L);

        System.out.println("Reciprocal of " + intNum.getValue() + " = " + intNum.getReciprocal());
        System.out.println("Reciprocal of " + doubleNum.getValue() + " = " + doubleNum.getReciprocal());
        System.out.println("Reciprocal of " + floatNum.getValue() + " = " + floatNum.getReciprocal());
        System.out.println("Reciprocal of " + longNum.getValue() + " = " + longNum.getReciprocal());

        System.out.println("\n--- Part (c): Fractional Part ---");
        System.out.println("Fractional part of " + doubleNum.getValue() + " = " + doubleNum.getFractionalPart());
        
        GenericNumericClass<Double> negativeNum = new GenericNumericClass<>(-9.76);
        System.out.println("Fractional part of " + negativeNum.getValue() + " = " + negativeNum.getFractionalPart());
        
        GenericNumericClass<Double> wholeNum = new GenericNumericClass<>(5.0);
        System.out.println("Fractional part of " + wholeNum.getValue() + " = " + wholeNum.getFractionalPart());
        
        GenericNumericClass<Float> piNum = new GenericNumericClass<>(3.14159f);
        System.out.println("Fractional part of " + piNum.getValue() + " = " + piNum.getFractionalPart());
    }
}
