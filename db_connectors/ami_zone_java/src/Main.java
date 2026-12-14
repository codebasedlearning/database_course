import java.sql.*;

public class Main {

    // sometimes this is needed: ?useSSL=false&allowPublicKeyRetrieval=true
    //Database.connect("jdbc:postgresql://localhost:$port/postgres", user = user, password = password)
    //return DriverManager.getConnection("jdbc:mariadb://localhost:"+port+"/ami_zone",

    public static Connection connectToAmiZone(String port, String user, String password) throws SQLException {
        return
        DriverManager.getConnection(
            "jdbc:postgresql://localhost:"+port+"/postgres?options=-c%20search_path=ami_zone,public",
            user,
            password
        );
    }

    public static void printAllPizzas(Connection connection) throws SQLException {
        String sql = "SELECT * FROM shop_product WHERE name like ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, "%Pizza%");

        // traverse the result set
        ResultSet rs = statement.executeQuery();
        while (rs.next()) {
            System.out.println(" - "+rs.getString("name")+", "+rs.getString("price"));
        }
    }

    public static void main(String[] args) throws SQLException {
        // try to connect
        var connection = connectToAmiZone("5438","root","root");
        // use db
        printAllPizzas(connection);
    }
}
