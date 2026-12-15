package ex3;

class Addition extends DoubleExpression {
    Addition(Expression l, Expression r) {
        super(l, r);
    }

    public int apply(int a, int b) {
        return a + b;
    }
}
