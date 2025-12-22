package NewParser.Cells;

public class Cell {
    public String content;
    public Cell(){
        this.content = "";
    }

    public Cell(String content){
        this.content = content;
    }

    public void setValue(String value){
        content = value;
    }
    public String getValue(){
        return content;
    }
    //Most cells only need content to store it's data
    public String getContent(){return content;}
}
