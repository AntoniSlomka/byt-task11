package ex3;

public class Multiplication extends DoubleExpression{
    public Multiplication(Expression left, Expression right) {
        super(left, right);
    }

    public int apply(int a, int b) {
        return a * b;
    }
}
