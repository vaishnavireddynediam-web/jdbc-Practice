package database_tasks;
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;
	public class DBConnection {
	private static final String URL = 
	"jdbc:mysql://localhost:3306/jdbc_students_database";
	private static final String USER ="root";
	private static final String PASSWORD = "admin@123";
	public static Connection getConnection() {
		Connection con = null;
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection(
					URL, USER, PASSWORD
					);
		System.out.println("Database Connected Successfullly!");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return con;
	}
	}
