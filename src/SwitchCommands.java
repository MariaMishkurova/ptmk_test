import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SwitchCommands {
    public SwitchCommands(int parameter1, String parameter2) throws SQLException {
        DatabaseManager db = new DatabaseManager();
        switch(parameter1) {
            case 1 -> db.createTable();
            case 2 -> {
                Worker worker = new Worker(parameter2);
                worker.add(db.connection);
            }
            case 3 -> {
                String sql_str = "SELECT DISTINCT name, birthdate, gender " +
                        "FROM workers ORDER BY name, birthdate;";
                try (Statement statement = db.connection.createStatement()) {
                    ResultSet rs = statement.executeQuery(sql_str);

                    while (rs.next()) {
                        String name = rs.getString("name");
                        String birthdate = rs.getString("birthdate");
                        String gender = rs.getString("gender");
                        Worker worker = new Worker(name, birthdate, gender);
                        System.out.println(worker);
                    }

                    rs.close();
                } catch (SQLException e1) {
                    System.out.println("Ошибка при выводе элементов" + e1.getMessage());
                }
            }
            case 4 -> {
                db.insertWorkersBatch(db.connection, Worker.generateWorkers());
                db.insertFWorkersBatch(db.connection, Worker.generateFWorkers());
            }
            case 5 -> {
                db.show_f(db.connection);
            }
            case 6 -> {
                db.show_f_faster(db.connection);
            }
        }


    }
}
