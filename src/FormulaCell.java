public class FormulaCell extends Cell{
    String content;
    int value;
    public FormulaCell(String content){
        super(content);
    }

    void setValue(int value){
        this.value=value;
    }

    //We will store all formula cells in a normal list.
    //when they initialize or change, we calculate all the formulaCell values
    public String getValue(){
        return String.valueOf(value);
    }
}
