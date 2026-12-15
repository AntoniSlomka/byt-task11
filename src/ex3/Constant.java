package ex3;

class Constant extends Expression {
    private final int value;

    Constant(int value) {
        this.value = value;
    }

    public int evaluate() {
        return value;
    }
}
