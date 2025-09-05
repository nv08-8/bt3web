package vn.iotstar.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnectCate {
	private final String serverName = "localhost";
	private final String dbName = "ServletCRUDMVC";
	private final String portNumber = "1433";
	private final String instance = "";
	private final String userID = "sa";
	private final String password = "nhu@123";

	public Connection getConnection() throws Exception {
		String url = "jdbc:sqlserver://localhost\\MSSQL_SERVER" + ";databaseName=ServletCRUDMVC"
				+ ";encrypt=true;trustServerCertificate=true";
		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		return DriverManager.getConnection(url, "sa", "nhu@123");
	}

	public static void main(String[] args) {
		try {
			System.out.println(new DBConnection().getConnection());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
