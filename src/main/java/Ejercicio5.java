import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.vibur.dbcp.ViburDBCPDataSource;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        
		DataSource ds = createDataSourceWithStatementsCache();
		try{
			Connection con = ds.getConnection();
			System.out.println("connexion.isValid(0) = " + con.isValid(0));
			
		} catch (SQLException e) {
			e.printStackTrace();
			
		} catch (Exception e) {
			e.printStackTrace(System.err);
		}
	} 
	
	public static DataSource createDataSourceWithStatementsCache() {
		ViburDBCPDataSource ds = new ViburDBCPDataSource();
		
	    ds.setJdbcUrl("jdbc:hsqldb:mem:sakila;shutdown=false");
	    ds.setUsername("sa");
	    ds.setPassword("");

	    ds.setPoolInitialSize(10);
	    ds.setPoolMaxSize(100);

	    ds.setConnectionIdleLimitInSeconds(30);
	    ds.setTestConnectionQuery("isValid");

	    ds.setLogQueryExecutionLongerThanMs(500);
	    ds.setLogStackTraceForLongQueryExecution(true);

	    ds.setStatementCacheMaxSize(200);

	    ds.start(); // the connection pool needs to be started before it can be used
	    return ds;
	} 

}
