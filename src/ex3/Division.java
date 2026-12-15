package ex3;

public class Division extends DoubleExpression{
    public Division(Expression left, Expression right) {
        super(left, right);
    }

    public int apply(int a, int b) {
        return a / b;
    }
}
