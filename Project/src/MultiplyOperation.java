public class MultiplyOperation extends AbstractBinaryOperation {

    public MultiplyOperation(String a, String b) {
        super(a, b);
    }

    @Override
    public String compute() {
        int result = getA() * getB();
        return toBinary(result);
    }
}