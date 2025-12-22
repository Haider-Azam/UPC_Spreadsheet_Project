package NewParser.Nodes;

import java.util.ArrayList;
import java.util.Collections;

public class FunctionCall implements FormulaNode {
    public String name;
    public double value;
    public FormulaNode[] parameters;

    public FunctionCall(String name, FormulaNode[] parameters) {
        this.name = name;
        this.parameters = parameters;
    }

    @Override
    public double getValue() {
        ArrayList<Double> values = new ArrayList<Double>();
        for (FormulaNode param : this.parameters){
            values.add(param.getValue());
        }

        return switch (name) {
            case "max" -> Collections.max(values);
            case "min" -> Collections.min(values);
            case "sum" -> values.stream().mapToDouble(Double::doubleValue).sum();
            case "mean" -> values.stream().mapToDouble(Double::doubleValue).average().getAsDouble();
            default -> throw new ArithmeticException("Unknown operator");
        };
    }
}
