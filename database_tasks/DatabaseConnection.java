package database_tasks;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DatabaseConnection {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter Student Name:");
		String name = sc.nextLine();
		System.out.print("Enter roll_no:");
		String roll_no = sc.nextLine();
		System.out.print("Enter Marks:");
		int Marks = sc.nextInt();
		String sql="INSERT INTO student"
				+"(name, roll_no, Marks) "
				+"VALUES (?,?,?)";
		  try (Connection con = DBConnection.getConnection();
		             PreparedStatement ps = con.prepareStatement(sql)) {

		            ps.setString(1, name);
		            ps.setString(2,roll_no );
		            ps.setInt(3, Marks);
		            
		            int result = ps.executeUpdate();

		            if (result > 0) {
		                System.out.println("Student Inserted Successfully!");
		            }

		        } catch (SQLException e) {

		            e.printStackTrace();

		        }

		        sc.close();
		    }
	}

