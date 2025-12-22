package NewParser;

import java.util.Comparator;
import java.util.regex.*;

public class CoordComparator implements Comparator<String> {
    public Pattern pattern = Pattern.compile("([A-Z]+)(\\d+)");

    public int colToNumber(String col){
        int result = 0;
        for (char c : col.toCharArray()) {
            result = result * 26 + (c - 'A' + 1);
        }
        return result;
    }

    public String swap(String str){
        Matcher matcher = pattern.matcher(str);
        if (matcher.matches()) {
        return matcher.group(2)+matcher.group(1);
        }
        return str;
    }

    @Override
    public int compare(String str1, String str2) {
        int row1=0, col1=0, row2=0, col2=0;
        //Base case with no nodes
        if (str1.equals(str2)) {
            return 0;
        }

        //Separate the rows and columns of the coordinates
        Matcher matcher = pattern.matcher(str1);
        if (matcher.matches()) {
            row1 = Integer.parseInt(matcher.group(2));
            col1 = colToNumber(matcher.group(1));
        }

        matcher = pattern.matcher(str2);
        if (matcher.matches()) {
            row2 = Integer.parseInt(matcher.group(2));
            col2 = colToNumber(matcher.group(1));


        }
        if (row1 != row2){
            return row2-row1;
        }
        else{
            return col2-col1;
        }

    }

}
