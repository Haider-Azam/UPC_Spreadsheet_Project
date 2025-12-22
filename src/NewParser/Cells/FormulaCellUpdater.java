package NewParser.Cells;

import NewParser.SingletonSpreadsheet;

import java.util.ArrayList;
import java.util.TreeMap;

public class FormulaCellUpdater {
    ArrayList<String> FormulaCells;
    public FormulaCellUpdater() {
        FormulaCells =  new ArrayList<>();
    }
    public void addFormulaCell(String formulaCellName) {
        FormulaCells.add(formulaCellName);
    }
    public void addFormulaCelllist(ArrayList<String> otherList) {
        FormulaCells.addAll(otherList);
    }
    public ArrayList<String> getFormulaCells() {
        return FormulaCells;
    }
    public void removeFormulaCell(String formulaCell) {
        FormulaCells.remove(formulaCell);
    }
    //Tells each of the formula cells they need to be updated before returning value
    public void updateFormulaCell() {
        TreeMap<String, Cell> spreadsheet = SingletonSpreadsheet.getInstance().getCellMatrix();
        for(String formulaCellName : FormulaCells) {
            FormulaCell formulaCell = (FormulaCell) spreadsheet.get(formulaCellName);
            formulaCell.requireUpdate();
        }
    }

}
