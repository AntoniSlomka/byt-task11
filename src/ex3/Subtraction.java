package ex3;

public class Subtraction extends DoubleExpression{
    public Subtraction(Expression left, Expression right) {
        super(left, right);
    }

    public int apply(int a, int b) {
        return a - b;
    }
}
