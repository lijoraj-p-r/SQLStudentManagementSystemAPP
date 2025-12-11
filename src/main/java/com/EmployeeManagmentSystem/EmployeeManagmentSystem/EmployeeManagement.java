package com.EmployeeManagmentSystem.EmployeeManagmentSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


class EmployeeManagement {	
		Scanner scan = new Scanner(System.in);
		Connection con=null;
		String dPath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/appdb";
		String user = "root";
		String password = "lijo";

		public EmployeeManagement() {
		try {
		Class.forName(dPath);
		con=DriverManager.getConnection(url,user,password);
		}
		catch (Exception e) {
		e.printStackTrace();
		}

		}

		public String getEmployeeById(int id) {
		    // FIX 1: Initialize to an empty string, not null
		    String resultString = ""; 
		    PreparedStatement ps = null;
		    ResultSet rs = null;

		    try {
		        // Assume 'con' (Connection object) is available in the scope
		        String sql = "select * from employee where id=?";
		        ps = con.prepareStatement(sql);
		        ps.setInt(1, id);
		        rs = ps.executeQuery();
		        
		        while (rs.next()) {
		            // FIX 2: Use the new variable name
		            resultString += rs.getInt(1) + " " + 
		                            rs.getString(2) + " " + 
		                            rs.getInt(3) + " " + 
		                            rs.getInt(4) + " " + 
		                            rs.getString(5) + " " + 
		                            rs.getString(6) + " \n"; // Removed extra " hii" here

		            // If you only expect ONE employee ID to match, you can return immediately
		            // return resultString; 
		        }
		        
		        // FIX 3: Return the result string gathered in the loop
		        return resultString;

		    } catch (Exception e) {
		        e.printStackTrace();
		        // Return null or throw a custom exception upon failure
		        return "failed"; 

		    } finally {
		        // FIX 4: Proper cleanup
		        try {
		            if (rs != null) rs.close();
		            if (ps != null) ps.close();
		            // Do not close the 'con' connection here if you reuse it in other methods
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }
		    // This line "return hii;" would only be reached if the try/catch/finally
		    // somehow finished *without* a return statement, which is impossible 
		    // with the code above.
		}



		String getAllEmployees() {
		PreparedStatement ps=null;

		ResultSet rs = null;

		try {

		String sql = "select * from employee";

		ps=con.prepareStatement(sql);

		rs=ps.executeQuery();
		String str = "";
		
		while(rs.next()) {

		str += rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3)+" "+rs.getInt(4)+" "+rs.getString(5)+" "+rs.getString(6) + "\n";

		}
		return str;
		}

		catch (Exception e) {

		e.printStackTrace();

		}

		finally {

		try {

		ps.close();

		rs.close();

		}

		catch (Exception e) {

		e.printStackTrace();

		}

		}
		return "Error";
		}
		

		public String addEmployee(int id, String name, int salary, int phone, String email, String type) {

		    // SQL statement must match the NEW table structure: id, name, age, num, place, worrk
		    // We assume 'salary' maps to 'age', 'phone' maps to 'num', 'email' maps to 'place', and 'type' maps to 'worrk'.
		    String sql = "INSERT INTO employee (id, name, age, num, place, worrk) VALUES (?, ?, ?, ?, ?, ?)";
		    
		    // Use try-with-resources for automatic PreparedStatement closure
		    try (PreparedStatement pstmt = con.prepareStatement(sql)) {
		        
		        // Map input parameters to the actual table columns:
		        pstmt.setInt(1, id);       // Maps to 'id'
		        pstmt.setString(2, name);  // Maps to 'name'
		        pstmt.setInt(3, salary);   // Maps to 'age' (using salary value for age column)
		        pstmt.setInt(4, phone);    // Maps to 'num' (using phone value for num column)
		        pstmt.setString(5, email); // Maps to 'place' (using email value for place column)
		        pstmt.setString(6, type);  // Maps to 'worrk' (using type value for worrk column)

		        // Use executeUpdate() for DML statements (INSERT, UPDATE, DELETE)
		        int rowsAffected = pstmt.executeUpdate();

		        // Check the result
		        if (rowsAffected > 0) {
		            return "added";
		        } else {
		            return "failed: 0 rows affected";
		        }

		    } catch (SQLException e) {
		        // Print the stack trace for debugging
		        e.printStackTrace();
		        // Return a clear error message including the SQL Exception
		        return "failed: Database error: " + e.getMessage();
		    }
		}



		String updateEmployee(int id, String choice, String newValue) {
			
			    // Necessary resources: Connection (con), PreparedStatement (ps), Scanner (sc) for input
			    PreparedStatement ps = null;
			    Scanner sc = new Scanner(System.in);
			    int noOfRowsAffected = 0; // variable to store the result of the update

			    try {
			        // 1. Establish Connection (Assuming a utility method exists)

			        // 2. Display Menu and Get Input according to choice
			        
			        
			        String sql = ""; // SQL query string

			        switch (choice) {
			            case "A":
			                // 3. Create PS in the particular case for Name
			                sql = "UPDATE Employee SET name = ? WHERE id = ?";
			               
			                ps = con.prepareStatement(sql);
			                // 4. Set data in PS
			                ps.setString(1, newValue);
			                ps.setInt(2, id);
			                break;
			            case "B":
			                // 3. Create PS in the particular case for Phone
			                sql = "UPDATE Employee SET num = ? WHERE id = ?";
			               
			                ps = con.prepareStatement(sql);
			                // 4. Set data in PS
			                ps.setString(1, newValue);
			                ps.setInt(2, id);
			                break;
			            case "C":
			                // 3. Create PS in the particular case for Email
			                sql = "UPDATE Employee SET place = ? WHERE id = ?";
			                
			                ps = con.prepareStatement(sql);
			                // 4. Set data in PS
			                ps.setString(1, newValue);
			                ps.setInt(2, id);
			                break;
			            default:
			                // Other invalid
			                System.out.println("Invalid choice. Update aborted.");
			                return "failed"; // Exit the method
			        }

			        // 5. Execute query
			        noOfRowsAffected = ps.executeUpdate();

			        // 6. Display nora (Number Of Rows Affected)
			        if (noOfRowsAffected > 0) {
			            return"Employee with ID " + id + " updated successfully. Rows affected: " + noOfRowsAffected;
			        } else {
			            return "Employee with ID " + id + " not found or no changes made.";
			        }

			    } catch (SQLException e) {
			        // Handle database-related exceptions
			        System.err.println("Database error: " + e.getMessage());
			    } catch (Exception e) {
			        // Handle other exceptions
			        System.err.println("An unexpected error occurred: " + e.getMessage());
			    } finally {
			        // 7. Close resources in finally with null checks
			        if (ps != null) {
			            try {
			                ps.close();
			            } catch (SQLException e) {
			                System.err.println("Error closing PreparedStatement: " + e.getMessage());
			            }
			        }
			        if (con != null) {
			            try {
			                con.close();
			            } catch (SQLException e) {
			                System.err.println("Error closing Connection: " + e.getMessage());
			            }
			        }
			    }
			        // Note: The Scanner (sc) closure is usually managed outside or at application exit, 
			        // but if strictly scoped to this method, it would be closed here.
			        // sc.close(); 
				return "failed";
			    
			

		// display menu A->update name , B->phone , c->email other invalid

		//get input according to choice

		// create ps in the perticular case

		//set data in ps

		// execuet query

		// display nora

		//close resources in finally with null checks
		}


		String deleteEmployee(int id) {
			
			    // Necessary resources: Connection (con), PreparedStatement (ps)
			    PreparedStatement ps = null;
			    int noOfRowsAffected = 0; // variable to store the result of the delete

			    try {
			        // 1. Establish Connection

			        // 2. Create PS
			        String sql = "DELETE FROM Employee WHERE id = ?";
			        ps = con.prepareStatement(sql);

			        // 3. Set id in PS
			        ps.setInt(1, id);

			        // 4. Execute query
			        noOfRowsAffected = ps.executeUpdate();

			        // 5. Display result
			        if (noOfRowsAffected > 0) {
			            return "Employee with ID " + id + " deleted successfully. Rows affected: " + noOfRowsAffected;
			        } else {
			            return "Employee with ID " + id + " not found.";
			        }

			    } catch (SQLException e) {
			        // Handle database-related exceptions
			        System.err.println("Database error: " + e.getMessage());
			    } catch (Exception e) {
			        // Handle other exceptions
			        System.err.println("An unexpected error occurred: " + e.getMessage());
			    } finally {
			        // 6. Close resource in finally with null checks
			        if (ps != null) {
			            try {
			                ps.close();
			            } catch (SQLException e) {
			                System.err.println("Error closing PreparedStatement: " + e.getMessage());
			            }
			        }
			        if (con != null) {
			            try {
			                con.close();
			            } catch (SQLException e) {
			                System.err.println("Error closing Connection: " + e.getMessage());
			            }
			        }
			    }
				return "falied";
			 
		// create ps

		// set id in ps

		// query

		// display result

		// close resource
		}
}


		
