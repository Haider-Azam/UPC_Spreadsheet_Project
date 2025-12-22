package NewParser.Nodes;

import NewParser.SingletonSpreadsheet;

public class CellReference implements FormulaNode {
    public String reference;
    public double value;
    public CellReference(String reference) {
        this.reference = reference;
    }

    @Override
    public double getValue() {
        //Get the spreadsheet from singleton class and then get the value at coordinates.
        try {
            return Double.parseDouble(SingletonSpreadsheet.getInstance().getCellMatrix().get(reference).getValue());
        }
        catch (Exception e) {
            return 0;
        }
    }
}
