import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConexion {
    private final String url = "jdbc:mysql://localhost:3306/empresa";
    private final String user = "root";
    private final String password = "p!5Dr63?Ea]Zi2mfp|8?";

    public Connection empezarConexion() {
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}


