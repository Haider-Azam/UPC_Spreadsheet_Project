package NewParser.Cells;

import java.util.ArrayList;
import java.util.HashMap;

public class FormulaCellObserver {
    public HashMap<String, FormulaCellUpdater> map = new HashMap<>();
    public FormulaCellObserver() {
        map = new HashMap<>();
    }
    //Add formula to observer map if exists or create new one if it doesn't
    public void addCellObserver(String cellName, String formulaCellName) {
        if(map.containsKey(cellName)) {
            FormulaCellUpdater CellUpdater = map.get(cellName);
            CellUpdater.addFormulaCell(formulaCellName);
        }
        else {
            FormulaCellUpdater CellUpdater = new FormulaCellUpdater();
            CellUpdater.addFormulaCell(formulaCellName);
            map.put(cellName, CellUpdater);
        }

        //Search the map for cellName in value lists and also adds the formulaCell to it as well
        for(String key : map.keySet()) {
            FormulaCellUpdater updater = map.get(key);
            ArrayList<String> dependencies =updater.getFormulaCells();
            if (dependencies.contains(cellName)){
                updater.addFormulaCell(formulaCellName);
            }
            //If cellName inside its own list, it is a loop and should throw error
            if(dependencies.contains(key)) {
                throw new ArithmeticException("Formula Loop detected; Formula contains itself.");
            }
        }
    }

    //Updates all formulaCells containing this cell
    public void updateCellObserver(String cellName) {
        if(map.containsKey(cellName)) {
            FormulaCellUpdater formulaCellUpdater = map.get(cellName);
            formulaCellUpdater.updateFormulaCell();
        }
    }
}
