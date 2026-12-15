package ex3;

public abstract class DoubleExpression extends Expression {
    private final Expression left, right;

    DoubleExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    public int evaluate() {
        return apply(left.evaluate(), right.evaluate());
    }

    public abstract int apply(int a, int b);
}

