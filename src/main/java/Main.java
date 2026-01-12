
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class Main {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		// TODO Auto-generated method stub
				System.out.println("hello");
				
				abc();
				insertValue();
				insertPartialDynamicValue();
				insertDynamicValue("tomar" , "bhanu");				
				def();
				ghi();
				jkl();
				mno();
				pqr();
				stu();
				vwx();
				

	}
	
	public static  void abc() throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/w3schools", "root", "root");
		
		System.out.println("connection established");
		
		String query = "select * from employees";
		
		Statement stmt = connection.createStatement();
		
		ResultSet rs = stmt.executeQuery(query);
		
		System.out.println("query run successfully..... " );
		
		while(rs.next()) {
			System.out.print( rs.getInt("EmployeeID")+ "       ||      ");
			System.out.print( rs.getString("LastName")+ "                   ||  ");
			System.out.print( rs.getString("FirstName") + "                 ||  ");
			System.out.println( rs.getString("BirthDate") + "      ||  ");
			System.out.println( rs.getString("photo") + "                    ||  ");
			System.out.println( rs.getString("Notes") + "                      ");
			System.out.println();
			
		}
	}	
	
	
	public static void insertValue() throws Exception {
		
        Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/w3schools", "root", "root");
		
		System.out.println("connection established");
		
		String query = "insert into employees (LastName, FirstName) values ('Chouhan', 'Pratibha')";
		
        Statement stmt = connection.createStatement();
		
		int rs = stmt.executeUpdate(query);
		
		if(rs>0) {
			
			System.out.println("data inserted successfully");
			
		}else {
			
			System.out.println("data  not inserted successfully");
			
		}
		
	}
	
	public static void insertPartialDynamicValue() throws Exception {
		
        Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/w3schools", "root", "root");
		
		System.out.println("connection established");
		
		String query = "insert into employees (LastName, FirstName) values (?, ?)";
		
		String sname = "chouhan";
		
		String name = "Mohit";
		
        PreparedStatement stmt = connection.prepareStatement(query);
        
        stmt.setString(1, sname);
        stmt.setString(2, name);
        
		
		int rs = stmt.executeUpdate();
	
		if(rs>0) {
			
			System.out.println("data  partially dynamic inserted successfully");
			
		}else {
			
			System.out.println("data  not inserted successfully");
			
		}
		
	}
	
	
     public static void insertDynamicValue(String sname, String name) throws Exception {
		
        Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/w3schools", "root", "root");
		
		System.out.println("connection established");
		
		String query = "insert into employees (LastName, FirstName) values (?, ?)";
		
		
		
        PreparedStatement stmt = connection.prepareStatement(query);
        
        stmt.setString(1, sname);
        stmt.setString(2, name);
        
		
		int rs = stmt.executeUpdate();
	
		if(rs>0) {
			
			System.out.println("data dynamically  inserted successfully");
			
		}else {
			
			System.out.println("data  not inserted successfully");
			
		}
		
	}
	
	
	
		
		public static void def() throws Exception {
		
			
		Class.forName("com.mysql.cj.jdbc.Driver");
			
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/w3schools", "root", "root");
		
		System.out.println("connection established");
		
		String query2 = "select * from categories";
		
		Statement stmt2 = connection.createStatement();;
		
		ResultSet rs2 = stmt2.executeQuery(query2);
		
		System.out.println("query run successfully..... " );
		
		System.out.println("*****************************category table*******************************8");
		
		System.out.println();
		
		
		while(rs2.next()) {
			
			System.out.print( rs2.getInt("CategoryID")+ "            ||      ");
			
			System.out.print( rs2.getString("CategoryName")+ "                   ||  ");
			
			System.out.print( rs2.getString("Description") + "                         ");
			
			System.out.println();
			
		}
		
		
	}
	
		public static void ghi() throws Exception {
			
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/w3schools", "root", "root");
			
			System.out.println("connection established");
			
			String query3 = "select * from customers";
			
			Statement stmt3 = connection.createStatement();
			
			ResultSet rs3 = stmt3.executeQuery(query3);
			
            System.out.println("*****************************customer table*******************************8");
			
			System.out.println();
			
			while(rs3.next()) {
				
				System.out.print( rs3.getInt("CustomerID")+ "       ||      ");
				
				System.out.print( rs3.getString("CustomerName")+ "            ||   ");
				
				System.out.print( rs3.getString("ContactName") + "            ||   ");
				
				System.out.println( rs3.getString("Address") + "              ||   ");
				
				System.out.println( rs3.getString("PostalCode") + "        ||     ");
				
				System.out.println( rs3.getString("Country") + "          ");
				
			}	
				
			
		}
		
		public static void jkl() throws Exception {
			
            Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/w3schools", "root", "root");
			
			System.out.println("connection established");
			
			String query4 = "select * from orders";
			
			Statement stmt4 = connection.createStatement();
			
			ResultSet rs4 = stmt4.executeQuery(query4);
			
            System.out.println("*****************************order table*******************************8");
			
			System.out.println();
			
			
			while(rs4.next()) {
				
				System.out.print( rs4.getInt("OrderID")+ " || ");
				
				System.out.print( rs4.getInt("CustomerID")+ " ||  ");
				
				System.out.print( rs4.getInt("EmployeeID") + " || ");
				
				System.out.println( rs4.getString("OrderDate") + "      ||     ");
				
				System.out.println( rs4.getInt("ShipperID") + "         ");
				
				
				
				System.out.println();
				
			}
			
			
		}	
			
		public static void mno() throws Exception {
			
            Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/w3schools", "root", "root");
			
			System.out.println("connection established");
			
			String query5 = "select * from order_details";
			
			Statement stmt5 = connection.createStatement();
			
			ResultSet rs5 = stmt5.executeQuery(query5);
			
            System.out.println("*****************************order details*******************************8");
			
			System.out.println();
			
			
			while(rs5.next()) {
				
				System.out.print( rs5.getInt("OrderDetailID")+ " ||  ");
				
				System.out.print( rs5.getInt("OrderID")+ "  ||  ");
				
				System.out.print( rs5.getInt("ProductID") + " ||  ");
				
				System.out.println( rs5.getInt("Quantity") + "            ");
				
				
				
				System.out.println();
				
			}
		}
		
		public static void pqr() throws Exception {
			
            Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/w3schools", "root", "root");
			
			System.out.println("connection established");
			
			String query6 = "select * from products";
			
			Statement stmt6 = connection.createStatement();
			
			ResultSet rs6 = stmt6.executeQuery(query6);
			
            System.out.println("*****************************products*******************************8");
			
			System.out.println();
			
			
			while(rs6.next()) {
				
				System.out.print( rs6.getInt("ProductID") + "  ||  ");
				
				System.out.print( rs6.getString("ProductName") + "            ||  ");
				
				System.out.print( rs6.getInt("SupplierID") + "  ||  ");
				 
				System.out.println( rs6.getInt("CategoryID") + "  ||  ");
				
				System.out.println( rs6.getString("Unit") + "             ");
				
				
				
				System.out.println();
				
			}
		}
		
		public static void  stu() throws Exception {
			
            Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/w3schools", "root", "root");
			
			System.out.println("connection established");
			
			String query7 = "select * from shippers";
			
			Statement stmt7 = connection.createStatement();
			
			ResultSet rs7 = stmt7.executeQuery(query7);
			
            System.out.println("*****************************shippers*******************************8");
			
			System.out.println();
			
			
			while(rs7.next()) {
				
				System.out.print( rs7.getInt("ShipperID")+ "    ||   ");
				
				System.out.print( rs7.getString("ShipperName")+ "             ||   ");
				
				System.out.print( rs7.getString("Phone") + "        ");
				
				
				
				System.out.println();
				
			}
			
			
		}
		
		public static void vwx() throws Exception {
			
            Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/w3schools", "root", "root");
			
			System.out.println("connection established");
			
			String query8 = "select * from suppliers"; 
			
			Statement stmt8 = connection.createStatement();
			
			ResultSet rs8 = stmt8.executeQuery(query8);
			
			System.out.println("*****************************suppliers*******************************8");
			
			System.out.println();
			
			
			while(rs8.next()) {
				
				System.out.print( rs8.getInt("SupplierID")+ "    ||   ");
				
				System.out.print( rs8.getString("SupplierName")+ "              ||  ");
				
				System.out.print( rs8.getString("ContactName") + "              ||  ");
				
				System.out.println( rs8.getString("Address") + "                ||  ");
				
				System.out.println( rs8.getString("City") + "                   ||  ");
				
				System.out.println( rs8.getString("PostalCode") + "      ||   ");
				
				System.out.println( rs8.getString("Country") + "          ||   ");
				
				System.out.println( rs8.getString("Phone") + "       ");
				
				
				
				System.out.println();
				
			}
			
			
		}

}
