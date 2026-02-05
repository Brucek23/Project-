// Abstract class to be inherited by all binary operations
// It partially fulfills the BinaryOperation contract
public abstract class AbstractBinaryOperation implements BinaryOperation {

    private String binaryA;
    private String binaryB;

    public AbstractBinaryOperation(String binaryA, String binaryB) {
        this.binaryA = binaryA;
        this.binaryB = binaryB;
    }

    protected int toDecimal(String binary) {
        return Integer.parseInt(binary, 2);
    }


    protected String toBinary(int decimal) {
        return Integer.toBinaryString(decimal);
    }

    protected int getA() {
        return toDecimal(binaryA);
    }

    protected int getB() {
        return toDecimal(binaryB);
    }
}
