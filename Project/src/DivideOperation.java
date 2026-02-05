public class DivideOperation extends AbstractBinaryOperation {

    public DivideOperation(String a, String b) {
        super(a, b);
    }

    @Override
    public String compute() {
        //        THis is to avoid a mathematical error

        int divisor = getB();


        if (divisor == 0) {
            throw new ArithmeticException("Division by zero");
        }

        int result = getA() / divisor;
        return toBinary(result);
    }
}