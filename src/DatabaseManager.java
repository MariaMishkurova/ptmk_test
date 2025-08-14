import java.sql.*;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

public class DatabaseManager {
    public Connection connection;
    static final String url = "jdbc:postgresql://aws-1-eu-north-1.pooler.supabase.com:6543/postgres";
    static final String user = "postgres.xsgpadgczxczycrmfrep";
    static final String pass = "Ptmk_bd_pass";
    public DatabaseManager() {
        try {
            this.connection = DriverManager.getConnection(url, user, pass);
            System.out.println("Подключение к базе данных прошло успешно");
        } catch (SQLException e) {
            System.out.println("Ошибка при подключении к базе данных: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void createTable(){
        try {
            Statement statement = this.connection.createStatement();
            String st = "CREATE TABLE IF NOT EXISTS workers(name TEXT, birthdate DATE, gender TEXT CHECK " +
                    "(gender IN ('male', 'female')));";
            statement.executeUpdate(st);
            statement.close();
            System.out.println("Таблица создана или найдена успешно");
        } catch(SQLException e2){
            System.out.println("Ошибка при подключении к базе данных: " + e2.getMessage());
            e2.printStackTrace();
        }
    }
    public void insertWorkersBatch(Connection connection, List<Worker> workers) throws SQLException {
        String st = "INSERT INTO workers(name, birthdate, gender) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(st)) {
            for (Worker w : workers) {
                ps.setString(1, w.name);
                ps.setDate(2, Date.valueOf(w.birthdate));
                ps.setString(3, w.gender);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    public void insertFWorkersBatch(Connection connection, List<Worker> f_workers) throws SQLException {
        String st = "INSERT INTO workers(name, birthdate, gender) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(st)) {
            for (Worker w : f_workers) {
                ps.setString(1, w.name);
                ps.setDate(2, Date.valueOf(w.birthdate));
                ps.setString(3, "male");
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    public void show_f(Connection connection){
        String st = "SELECT name, birthdate, gender FROM workers " +
                "WHERE gender = 'male' AND name LIKE 'F%' ORDER BY name";

        long startTime = System.currentTimeMillis();

        try (Statement statement = connection.createStatement()) {
            ResultSet rs = statement.executeQuery(st);
            while (rs.next()) {
                String name = rs.getString("name");
                Date birthdateSql = rs.getDate("birthdate");
                String gender = rs.getString("gender");

                LocalDate birthdate = birthdateSql.toLocalDate();
                int age = Period.between(birthdate, LocalDate.now()).getYears();

                System.out.println(name + ", " + birthdate + ", " + gender + ", " + age);
            }

            rs.close();
        } catch (SQLException e1) {
            System.out.println("Ошибка при выводе элементов: " + e1.getMessage());
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Время выполнения: " + (endTime - startTime) + " мс");

    }
    public void createIndexIfNotExists(Connection connection) {
        String sql = "CREATE INDEX IF NOT EXISTS idx_workers_gender_name " +
                "ON workers (gender, name)";

        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println("Ошибка при создании индекса: " + e.getMessage());
        }
    }
    public void show_f_faster(Connection connection){
        createIndexIfNotExists(connection);
        show_f(connection);

    }

}
