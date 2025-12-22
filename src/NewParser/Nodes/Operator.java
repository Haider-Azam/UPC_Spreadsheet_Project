package NewParser.Nodes;

public class Operator implements FormulaNode {
    protected char op;
    private FormulaNode left;
    private FormulaNode right;

    public Operator(char op, FormulaNode left, FormulaNode right) {
        this.op = op;
        this.left = left;
        this.right = right;
    }

    public double getValue(){
        double left = this.left.getValue();
        double right = this.right.getValue();
        switch (op) {
            case '+':
                return left + right;

            case '-':
                return left - right;

            case '*':
                return left * right;

            case '^':
                return Math.pow(left, right);

            case '/': {
                if (right != 0) {
                    return left / right;
                } else
                    throw new ArithmeticException("Cannot divide by zero");
            }
            default:
                throw new ArithmeticException("Unknown operator");
        }
    }

    public String toString() {
        return "OP: "+this.op;
    }

    public FormulaNode getLeft() {
        return this.left;
    }

    public FormulaNode getRight() {
        return this.right;
    }
}