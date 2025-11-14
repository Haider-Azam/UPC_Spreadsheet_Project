import java.io.FileWriter;
import java.util.*;
import java.util.regex.*;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class Spreadsheet {
    public TreeMap<String, Cell> cellMatrix;
    public TreeMap<Character, Integer> alphabetMap;

    //A list to store all possible formulas that will be calculated
    List<Cell> formulaCellList;

    public int maxCol,maxRow;

    public Spreadsheet() {
        cellMatrix = new TreeMap<>((new CoordComparator()));
        alphabetMap = new TreeMap<>();
        formulaCellList = new ArrayList<>();

        for (int i = 0; i < 26; i++) {
            alphabetMap.put(numToLetter(i), i);
        }
    }

    //65 in ASCII gives A
    //We will only consider A to Z for now
    public char numToLetter(int num){
        return (char) (65+num);
    }
    public int letterToNum(char letter){
        return ((int) letter)-65;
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

    public String convertToString(String seperator){
        getCorner();
        //Create a base matrix of commas to separate values
        String base = (seperator.repeat(maxCol-1)+"\n").repeat(maxRow);
        StringBuilder builder = new StringBuilder(base);

        Pattern pattern = Pattern.compile("([A-Z]+)(\\d+)");

        for (String cell_coord : cellMatrix.keySet()) {
            Matcher matcher = pattern.matcher(cell_coord);
            System.out.println(cell_coord);
            if (matcher.matches()) {
                String letters = matcher.group(1);
                int row = Integer.parseInt(matcher.group(2));
                int col = colToNumber(letters);
                builder.insert((col-1) + ((row-1)*(maxCol)), cellMatrix.get(cell_coord).getValue());
            }
        }
        return builder.toString();
    }

    public void display(){
        System.out.print(convertToString(","));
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
        }
        else {
            cell = new TextCell(value);
        }
        cellMatrix.put(coordinate, cell);
    }

    public String getCellValue(String coordinate){
        return cellMatrix.get(coordinate).getValue();
    }

    public void saveToFile(String filename){
        try (FileWriter fw = new FileWriter(filename+".txt")){
            //Write to csv file
            fw.write(convertToString(";"));
        }
        catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }

    public void loadFromFile(String filename){
        try (FileReader fr = new FileReader(filename+".txt")){
            StringBuilder content = new StringBuilder();
            char c;
            int i,col=0,row=1;
            //Write to csv file
            while ((i = fr.read()) != -1) {
                c=(char)i;
                if (c == ';') {
                    if (!content.isEmpty()) {
                        setCellValue(String.valueOf(numToLetter(col))+row,String.valueOf(content));
                        content.delete(0, content.length());
                    }
                    col++;

                } else if (c == '\n') {
                    if (!content.isEmpty()) {
                        setCellValue(String.valueOf(numToLetter(col))+row,String.valueOf(content));
                        content.delete(0, content.length());
                    }
                    col=0;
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
