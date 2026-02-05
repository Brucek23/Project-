//INheritance
public class AddOperation extends AbstractBinaryOperation {

//  Aand B go through binary to decimal then to binary operation in Abstract class
    public AddOperation(String a, String b) {
        super(a, b);
    }

    @Override
    public String compute() {
        int result = getA() + getB();
        return toBinary(result);
    }
}