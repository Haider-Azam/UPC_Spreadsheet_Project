import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Spreadsheet spreadsheet = new Spreadsheet();
        boolean flag = true;
        String choice;
        String coordinate, value;

        while (flag) {
            System.out.println("\n=== SIMPLE SPREADSHEET MENU ===");
            System.out.println("1. Set cell value");
            System.out.println("2. Get cell value");
            System.out.println("3. Display spreadsheet");
            System.out.println("4. Save spreadsheet (S2V)");
            System.out.println("5. Load spreadsheet (S2V)");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            choice = scan.nextLine();

            Pattern pattern = Pattern.compile("[^;]+");
            Matcher matcher = pattern.matcher(choice);
            while (matcher.find()) {
                System.out.println(matcher.group());  // A, B, C, D
            }

            switch (choice) {
                case "1" :
                    // 1. Set cell value
                    {
                        System.out.println("\n Enter coordinate:");
                        coordinate = scan.nextLine();
                        System.out.println("\n Enter value:");
                        value = scan.nextLine();
                        spreadsheet.setCellValue(coordinate, value);
                        break;
                    }

                case "2" :
                    // Get cell value
                {
                    System.out.println("\n Enter coordinate:");
                    coordinate = scan.nextLine();
                    try{
                    value = spreadsheet.getCellValue(coordinate);
                    System.out.printf("Value of cell at coordinate %s is: %s\n", coordinate, value);
                    }
                    catch(Exception e){
                        System.out.println(e);
                    }
                    break;
                }
                case "3" :
                    // 3. Display spreadsheet
                {
                    spreadsheet.display();
                    break;
                }
                case "4" :
                    // Save spreadsheet
                {
                    System.out.println("\n Enter file name:");
                    value = scan.nextLine();
                    spreadsheet.saveToFile(value);
                    break;
                }
                case "5" :
                    // Load spreadsheet
                {
                    System.out.println("\n Enter file name:");
                    value = scan.nextLine();
                    spreadsheet.loadFromFile(value);
                    break;
                }
                case "6" :
                    // Exit
                    flag=false;
                    break;
                default :
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
