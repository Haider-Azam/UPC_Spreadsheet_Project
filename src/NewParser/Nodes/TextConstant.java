package NewParser.Nodes;

public class TextConstant implements FormulaNode {
    public String text;
    public TextConstant(String text) {
        this.text = text;
    }

    @Override
    public double getValue() {
        return 0;
    }
}
