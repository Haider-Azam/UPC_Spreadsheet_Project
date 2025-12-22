package NewParser;

import NewParser.Nodes.*;

public class Factory {

    public FormulaNode buildOperator(char op, FormulaNode left, FormulaNode right) {
        return new Operator(op, left, right);
    }


    public FormulaNode buildFunction(String name, FormulaNode[] parameters) {
        return new FunctionCall(name, parameters);
    }


    public FormulaNode buildNumberConstant(double number) {
        return new NumberConstant(number);
    }


    public FormulaNode buildTextConstant(String text) {
        return new TextConstant(text);
    }


    public FormulaNode buildCellReference(String reference) {
        return new CellReference(reference);
    }


    public FormulaNode buildError(String detail) {
        return null;//new Error(detail);
    }
}