import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnexion {
    private static final String URL = "jdbc:postgres://localhost:5432/product_mangement_db";
    private static final String USER = "product_manager_user";
    private static final String PASSWORD = "123456";

    public Connection getDBConnection() {
        try {
            return DriverManager.getConnection(URL , USER , PASSWORD);
        }catch (SQLException e){
            throw new RuntimeException("Connexion error: " + e.getMessage());
        }
    }
}

