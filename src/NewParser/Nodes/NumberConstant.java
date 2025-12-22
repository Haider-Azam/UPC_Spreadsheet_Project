package NewParser.Nodes;

public class NumberConstant implements FormulaNode {
    public double number;
    public NumberConstant(double number) {
        this.number = number;
    }

    public double getValue() {
        return number;
    }
}
