package NewParser.Cells;

import NewParser.Nodes.FormulaNode;

public class FormulaCell extends Cell {
    FormulaNode formulaTree;
    double value;
    boolean update;
    public FormulaCell(String content,FormulaNode tree){
        super(content);
        formulaTree = tree;
        update=true;
    }
    //To be called after updating
    void setValue(double value){
        this.value=value;
    }

    //We will store all formula cells in a normal list.
    //when they initialize or change, we calculate all the formulaCell values
    public String getValue(){
        if(update){
            updateValue();
            update=false;
        }
        return String.valueOf(value);
    }
    public void updateValue(){
        value=formulaTree.getValue();
    }
    //Change formula to only update on retrieval to reduce number of updates
    public void requireUpdate(){
        update=true;
    }

}
