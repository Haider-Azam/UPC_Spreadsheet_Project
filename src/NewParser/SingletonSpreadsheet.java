package NewParser;

import NewParser.Cells.Cell;

import java.util.TreeMap;

public class SingletonSpreadsheet{
    TreeMap<String, Cell> cellMatrix;
    private static SingletonSpreadsheet instance;
    private SingletonSpreadsheet() {
        this.cellMatrix = new TreeMap<>((new CoordComparator()));;
    }
    public static SingletonSpreadsheet getInstance() {
        if (instance == null)
        {
            instance =  new SingletonSpreadsheet();
            return instance;
        }
        else
            return instance;
    }
    public TreeMap<String, Cell> getCellMatrix() {
        return cellMatrix;
    }
}
