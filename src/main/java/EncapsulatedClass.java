import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EncapsulatedClass {
	
	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
       
		EncapsulatedClass e = new EncapsulatedClass();
	//	e.insertEmployee("Chouhan", "Ruchi");
	//	e.display();
		customerData("Aman Bhaiya", "Paris");
	}

	
	
	private static final String url = "jdbc:mysql://localhost:3306/w3schools";
	
	private static final String username = "root";
	
	private static final String password = "root";
	
	
	private static  Connection getConnection() throws Exception {
		
		System.out.println("connection created!!");
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
        return DriverManager.getConnection(url, username, password);    
        
    } 
	
	
	public static void customerData(String Name, String City) throws Exception {
		
		String query = "insert into customers (CustomerName, City) values (?,?)";
		String query2 = "select * from customers where city = ?";
		
			Connection con = getConnection();

			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, Name);
			
            ps.setString(2, City);
            
            ps.executeUpdate();
            
            System.out.println("insert query run successfully!!");
            
            
            //select query 
            
            PreparedStatement ps1 = con.prepareStatement(query2);
            
            ps1.setString(1, City);
            
            ResultSet rs = ps1.executeQuery();
            
            System.out.println("Select query run successfully!!, data fetched..!!");
            
            while(rs.next()) {
    			
    			System.out.print( rs.getString("CustomerName")+ "                   ||  ");
    			System.out.print( rs.getString("City") + "                   ");
    			
    			System.out.println();
    			
    		}	
	
	}
	public  void display() throws Exception {
		
		String query = "select * from employees";
		
		Connection con = getConnection();
		
		Statement st = con.createStatement();
		
        ResultSet rs = st.executeQuery(query);
        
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
	
	
	public  void insertEmployee(String lName, String fName) throws Exception {
		
		String query = "insert into employees (LastName, FirstName) values (?, ?)";
		
		try {
			Connection con = getConnection();
			
			PreparedStatement ps = con.prepareStatement(query);
			
			ps.setString(1, lName);
			
            ps.setString(2, fName);
            
            ps.executeUpdate();
            
            System.out.println("query run successfully!!");
            
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
