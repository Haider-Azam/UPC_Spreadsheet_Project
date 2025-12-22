package NewParser;

import NewParser.Nodes.FormulaNode;
import NewParser.Nodes.NumberConstant;
import NewParser.Nodes.TextConstant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;

//This will be my implementation of an expression builder
public class Parser {
    public HashMap<String, Integer> precedence;
    public StringBuilder build;
    public ArrayList<String> functions ;

    public Factory fact;

    public ArrayList<String> nodes;
    public ArrayList<String> cellReferences;
    public Stack<FormulaNode> treeNodes;
    public Parser(){
        precedence = new HashMap<>();
        precedence.put("^", 4);
        precedence.put("/", 3);
        precedence.put("*", 3);
        precedence.put("+", 2);
        precedence.put("-", 2);

        build = new StringBuilder();
        functions = new ArrayList<>();
        functions.add("max");
        functions.add("min");
        functions.add("sum");
        functions.add("mean");

        fact=new Factory();
        nodes = new ArrayList<>();
        cellReferences = new ArrayList<>();
        treeNodes = new Stack<>();
    }
    public void buildExpression(String formula) {
        if(formula.charAt(0)=='=')
            formula = formula.substring(1);
        else
            throw new IllegalArgumentException("Invalid formula!");
        char[] chars = formula.toCharArray();
        Stack<String> stack = new Stack<>();
        for (char ch : chars) {

            if (ch == '(') {
                //Functions always have left parenthesis immediately after them
                String functionCheck=build.toString();
                if(functions.contains(functionCheck)){
                    stack.push(functionCheck);
                    build.setLength(0);

                    //This will serve as a function delimiter
                    build.append("|");
                    operandToOutput();
                }
                else
                    operandToOutput();
                stack.push(String.valueOf(ch));
            }
            else if (ch == ')') {
                operandToOutput();
                //Empty stack until reaching left parenthesis
                while(!stack.isEmpty() && !stack.peek().equals("(")){
                    stackToOutput(stack.pop());
                }
                stack.pop();

                if(functions.contains(stack.peek())){
                    stackToOutput(stack.pop());
                }
            }
            else if (ch == ','){
                operandToOutput();
                while(!stack.isEmpty() && !stack.peek().equals("(")){
                    stackToOutput(stack.pop());
                }

            }
            else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                operandToOutput();

                while(!stack.isEmpty() && !stack.peek().equals("(")  && precedence.get(stack.peek())>=precedence.get(String.valueOf(ch))){
                    stackToOutput(stack.pop());
                }

                stack.push(String.valueOf(ch));
            }
            else if (ch == '^') {
                operandToOutput();
                stack.push(String.valueOf(ch));
            }
            else{
                build.append(ch);
            }
        }

        //After all the characters have been read, output the operand and entire stack
        operandToOutput();
        while(!stack.isEmpty()){
            stackToOutput(stack.pop());
        }
    }

    //Operands will be initialized into formulaNodes, they can be number, text, cell, cell ranges
    //They can be transformed into FormulaNodes as a unary operation
    //We will disregard text as they are not used in formulas
    public void operandToOutput(){
        if(!build.isEmpty()) {
            String operand = build.toString();

            //Operand is a cell range
            if(operand.contains(":")){
                parseRange(operand);
            }
            else if(operand.equals("|")){
                treeNodes.push(fact.buildTextConstant(operand));
            }
            //If not cell range then it could be a number
            else try {
                    treeNodes.push(fact.buildNumberConstant(Double.parseDouble(operand)));
                }
                //If neither of them then it is a cell reference
                catch(NumberFormatException e) {
                    cellReferences.add(operand);
                    treeNodes.push(fact.buildCellReference(operand));
                }
        }
        build.setLength(0);
    }

    //Operators will be initialized into formulaNodes, they can be operator, functions
    //They require multiple nodes to work with and will be done later
    public void stackToOutput(String element){
        nodes.add(element);
        //It is a function
        if(functions.contains(element)){
            ArrayList<FormulaNode> children = new ArrayList<>();
            //As we added a delimiter, we will pop elements for the function until reaching it.

            FormulaNode curr=null;
            while(!treeNodes.isEmpty()){
                try{
                    curr = treeNodes.pop();
                    if(((TextConstant) curr).text.equals("|")){
                        break;
                    }
                }
                catch (Exception ignored) {
                    //If not text then it will be a parameter
                    children.add(curr);
                }
            }
            treeNodes.push(fact.buildFunction(element, children.toArray(new FormulaNode[children.size()])));
        }
        else{
            FormulaNode right = treeNodes.pop();
            FormulaNode left;
            try{
                left = treeNodes.pop();
            }
            catch(Exception e) {
                left = new NumberConstant(0);
            }

            treeNodes.push(fact.buildOperator(element.toCharArray()[0],left,right));
        }
    }

    public ArrayList<String> getCellReferences(){
        return cellReferences;
    }

    //Get the start and end of cell range and add the cellReference node for each cell in range
    //ParseRange was gotten from ChatGPT
    public void parseRange(String range){
        String[] parts = range.split(":");
        int startColumn = columnNameToNumber(parts[0].replaceAll("\\d", ""));
        int endColumn = columnNameToNumber(parts[1].replaceAll("\\d", ""));
        int startRow = Integer.parseInt(parts[0].replaceAll("\\D", ""));
        int endRow = Integer.parseInt(parts[1].replaceAll("\\D", ""));

        for (int col = startColumn; col <= endColumn; col++) {
            for (int row = startRow; row <= endRow; row++) {
                String cell = columnNumberToName(col) + row;
                cellReferences.add(cell);
                treeNodes.push(fact.buildCellReference(cell));
            }
        }
    }
    // Converts column name (A, AA) to number (1, 27)
    private static int columnNameToNumber(String name) {
        int result = 0;
        for (char c : name.toCharArray()) {
            result = result * 26 + (c - 'A' + 1);
        }
        return result;
    }
    // Converts column number (1, 27) to name (A, AA)
    private static String columnNumberToName(int number) {
        StringBuilder sb = new StringBuilder();
        while (number > 0) {
            number--;
            sb.insert(0, (char) ('A' + (number % 26)));
            number /= 26;
        }
        return sb.toString();
    }
    public FormulaNode getExpression(){
        assert(treeNodes.size() == 1);
        return treeNodes.pop();
    }
}
