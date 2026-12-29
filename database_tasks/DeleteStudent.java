package database_tasks;
	import java.sql.Connection;
	import java.sql.PreparedStatement;
	import java.sql.SQLException;
	public class DeleteStudent {
		public static void main(String[]args) {
			String sql="DELETE FROM students  WHERE id =?";
			try (Connection con = DBConnection.getConnection();
					PreparedStatement ps = con.prepareStatement(sql)){
						ps.setInt(1, 1);

						int result= ps.executeUpdate();

						if (result > 0) {

						System.out.println("Student deleted Successfully!");

						} else {

						System.out.println("Student Not Found!");

						}
			}catch (SQLException e) {

						e.printStackTrace();
						}

						}
					
		}
