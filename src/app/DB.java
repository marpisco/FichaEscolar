package app;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB {
	private static final String URL = "jdbc:sqlite:ficha.db";
	
	public static Connection connect() {
		try {
			Connection conn = DriverManager.getConnection(URL);
			System.out.println("Ligado à base de dados!");
			return conn;
		}
		catch (Exception e){
			System.out.println(e.getMessage());
			return null;
		}
	}
}
