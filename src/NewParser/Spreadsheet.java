package NewParser;
import NewParser.Cells.*;

import java.io.FileWriter;
import java.util.*;
import java.util.regex.*;
import java.io.FileReader;
import java.io.IOException;

public class Spreadsheet {
    public TreeMap<String, Cell> cellMatrix;
    public SingletonSpreadsheet spreadsheetInstance;
    FormulaCellObserver formulaCellObserver;

    public int maxCol,maxRow;
    Parser parser;

    public Spreadsheet() {
        spreadsheetInstance = SingletonSpreadsheet.getInstance();
        cellMatrix = spreadsheetInstance.getCellMatrix();
        formulaCellObserver =  new FormulaCellObserver();

        parser = new Parser();

    }

    //65 in ASCII gives A
    //We will only consider A to Z for now
    public String numToLetter(int num){
        StringBuilder column = new StringBuilder();
        while (num > 0) {
            num--; // Adjust because Excel columns are 1-based
            char letter = (char) ('A' + (num % 26));
            column.insert(0, letter);
            num /= 26;
        }
        return column.toString();
    }

    public int colToNumber(String col){
        int result = 0;
        for (char c : col.toCharArray()) {
            result = result * 26 + (c - 'A' + 1);
        }
        return result;
    }

    //Find the corners of the spreadsheet for display and saving later
    public void getCorner(){
        Pattern pattern = Pattern.compile("([A-Z]+)(\\d+)");
        int temp_maxCol = 0;
        int temp_maxRow = 0;

        for (String cell_coord : cellMatrix.keySet()) {
            Matcher matcher = pattern.matcher(cell_coord);
            if (matcher.matches()) {
                String letters = matcher.group(1);
                int row = Integer.parseInt(matcher.group(2));
                int col = colToNumber(letters);

                temp_maxCol = Math.max(temp_maxCol, col);
                temp_maxRow = Math.max(temp_maxRow, row);
            }
        }

        maxCol = temp_maxCol;
        maxRow = temp_maxRow;

    }

    public String convertToString(){
        getCorner();
        //Create a base matrix of commas to separate values
        String base = ("|".repeat(maxCol-1)+"\n").repeat(maxRow);
        StringBuilder builder = new StringBuilder(base);

        Pattern pattern = Pattern.compile("([A-Z]+)(\\d+)");

        for (String cell_coord : cellMatrix.keySet()) {
            Matcher matcher = pattern.matcher(cell_coord);
            if (matcher.matches()) {
                String letters = matcher.group(1);
                int row = Integer.parseInt(matcher.group(2));
                int col = colToNumber(letters);
                builder.insert((col-1) + ((row-1)*(maxCol)), cellMatrix.get(cell_coord).getContent());
            }
        }
        return builder.toString();
    }

    public void display(){
        getCorner();
        //Create a base matrix of commas to separate values
        String base = ("|".repeat(maxCol-1)+"\n").repeat(maxRow);
        StringBuilder builder = new StringBuilder(base);

        Pattern pattern = Pattern.compile("([A-Z]+)(\\d+)");

        for (String cell_coord : cellMatrix.keySet()) {
            Matcher matcher = pattern.matcher(cell_coord);
            if (matcher.matches()) {
                String letters = matcher.group(1);
                int row = Integer.parseInt(matcher.group(2));
                int col = colToNumber(letters);
                builder.insert((col-1) + ((row-1)*(maxCol)), cellMatrix.get(cell_coord).getValue());
            }
        }
        System.out.print(builder.toString());
        //System.out.print(convertToString(";"));
    }

    public static boolean isNumeric(String strNum) {
        if (strNum == null) {
            return false;
        }
        try {
            Double.parseDouble(strNum);
        } catch (NumberFormatException nfe) {
            return false;
        }
        return true;
    }

    public void setCellValue(String coordinate, String value){
        Cell cell;

        if (isNumeric(value)) {
            cell = new NumberCell(value);
        } else if (value.charAt(0) == '=') {
            parser.buildExpression(value);
            cell = new FormulaCell(value,parser.getExpression());

            //Add all cell references to observer
            List<String> references = parser.getCellReferences();
            for (String reference : references) {
                formulaCellObserver.addCellObserver(reference, coordinate);
            }
        } else {
            cell = new TextCell(value);
        }
        cellMatrix.put(coordinate, cell);
        //Check if cell is needed for a formula and update it
        formulaCellObserver.updateCellObserver(coordinate);
    }

    public String getCellValue(String coordinate){
        return cellMatrix.get(coordinate).getValue();
    }

    public void saveToFile(String filename){
        try (FileWriter fw = new FileWriter(filename+".txt")){
            //Write to csv file
            fw.write(convertToString());
        }
        catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }

    public void loadFromFile(String filename){
        try (FileReader fr = new FileReader(filename+".txt")){
            StringBuilder content = new StringBuilder();
            char c;
            int i,col=1,row=1;
            //Write to csv file
            while ((i = fr.read()) != -1) {
                c=(char)i;
                if (c == '|') {
                    if (!content.isEmpty()) {
                        setCellValue(numToLetter(col)+row,String.valueOf(content));
                        content.delete(0, content.length());
                    }
                    col++;

                } else if (c == '\n') {
                    if (!content.isEmpty()) {
                        setCellValue(numToLetter(col)+row,String.valueOf(content));
                        content.delete(0, content.length());
                    }
                    col=1;
                    row++;
                }
                else{
                    content.append(c);
                }

            }
        }
        catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }
}
