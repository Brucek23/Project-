public class SubtractOperation extends AbstractBinaryOperation {

    public SubtractOperation(String a, String b) {
        super(a, b);
    }

    @Override
    public String compute() {
        int result = getA() - getB();
//THere is no way to handle negative data since i didn't use two's complement
        if (result < 0) {
            throw new ArithmeticException("Negative binary result not allowed");
        }

        return toBinary(result);
    }
}