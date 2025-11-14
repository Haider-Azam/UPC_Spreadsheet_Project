import java.util.Comparator;
import java.util.regex.*;

public class CoordComparator implements Comparator<String> {
    public Pattern pattern = Pattern.compile("([A-Z]+)(\\d+)");

    public String swap(String str){
        Matcher matcher = pattern.matcher(str);
        if (matcher.matches()) {
        return matcher.group(2)+matcher.group(1);
        }
        return str;
    }

    @Override
    public int compare(String str1, String str2) {
        try {
            str1 = swap(str1);
            str2 = swap(str2);
            return str2.compareTo(str1);
        }
        catch (Exception e) {
            System.out.println(e);
        }
        return 0;

    }

}
