import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

public class Worker {
    public String name;
    public LocalDate birthdate;
    public String gender;
    public Worker(String args){
        String [] info = args.split(" ");
        this.name = info[1];
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.birthdate = LocalDate.parse(info[2], formatter);
        this.gender = info[3];
    }
    public Worker(String name, String birthdate, String gender){
        this.name = name;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.birthdate = LocalDate.parse(birthdate, formatter);
        this.gender = gender;
    }
    public Worker(String name, LocalDate birthdate, String gender){
        this.name = name;
        this.birthdate = birthdate;
        this.gender = gender;
    }
    public void add(Connection connection){
        try {
            Statement statement = connection.createStatement();
            String sql_string2 = "INSERT INTO workers(name, birthdate, gender) VALUES " +
                    "('"+this.name+"','"+this.birthdate+"', '"+this.gender+"');";
            statement.executeUpdate(sql_string2);
            statement.close();
            System.out.println("Элемент добавлен");
        } catch(SQLException e3){
            System.out.println("Ошибка при создании элемента" + e3.getMessage());
        }
    }
    public int calculate_age(){
        LocalDate currentDate = LocalDate.now();
        return Period.between(birthdate, currentDate).getYears();
    }
    @Override
    public String toString() {
        return this.name + ", " + this.birthdate + ", " + this.gender + ", " + this.calculate_age();
    }

    public static List<Worker> generateWorkers() {
        List<Worker> workers = new ArrayList<>(1000000);
        Random rnd = new Random();
        char[] letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

        // Сколько сотрудников на каждую букву
        int perLetter = 1000000 / letters.length;

        for (char firstLetter : letters) {
            for (int i = 0; i < perLetter; i++) {
                // Случайный пол
                String gender = rnd.nextBoolean() ? "male" : "female";

                String lastName = firstLetter + randomString(rnd, 6);
                String firstName = (char)('A' + rnd.nextInt(26)) + randomString(rnd, 4);
                String fatherName = (char)('A' + rnd.nextInt(26)) + randomString(rnd, 7);

                // Дата рождения (1960–2000 годы)
                LocalDate birthdate = LocalDate.of(
                        1960 + rnd.nextInt(41), // год
                        1 + rnd.nextInt(12),    // месяц
                        1 + rnd.nextInt(28)     // день
                );
                Worker w = new Worker(lastName + " " + firstName +" " + fatherName, birthdate, gender);
                // Добавляем сотрудника
                workers.add(w);
            }
        }
        return workers;
    }

    public static List<Worker> generateFWorkers() {
        List<Worker> f_workers = new ArrayList<>(100);
        Random rnd = new Random();
        for (int i = 0; i < 100; i++) {
            String lastName = "F" + randomString(rnd, 6);
            String firstName = (char) ('A' + rnd.nextInt(26)) + randomString(rnd, 4);
            String fatherName = (char) ('A' + rnd.nextInt(26)) + randomString(rnd, 7);

            LocalDate birthdate = LocalDate.of(
                    1960 + rnd.nextInt(41), // год
                    1 + rnd.nextInt(12),    // месяц
                    1 + rnd.nextInt(28)     // день
            );
            Worker w = new Worker(lastName + " " + firstName + " " + fatherName, birthdate, "male");
            f_workers.add(w);
        }
        return f_workers;
    }

    private static String randomString(Random rnd, int length) {
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(alphabet.charAt(rnd.nextInt(alphabet.length())));
        }
        return sb.toString();
    }

}