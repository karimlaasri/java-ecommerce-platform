package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class SingletonConnection {
	public static Connection connection;
	static{
	try{
			Class.forName("com.mysql.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:8889/mshop","root","root");
			
		}catch(Exception e){
			System.out.println("Error"+e);
	}
}
	 static Connection getConnection(){
		return connection;
	}
}