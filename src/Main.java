import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String [] args) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        int parameter1 = scanner.nextInt();
        String parameter2 = scanner.nextLine();
        new SwitchCommands(parameter1, parameter2);
    }
}

