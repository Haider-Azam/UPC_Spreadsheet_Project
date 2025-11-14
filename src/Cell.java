public class Cell {
    String content;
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
}
