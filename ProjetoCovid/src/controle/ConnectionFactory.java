package controle;

import java.sql.Connection;
import java.sql.DriverManager;
public class ConnectionFactory {
private static String usuario = "covid";
private static String senha = "Covid2021";
private static String host = "localhost";
private static String porta = "3306";
private static String bd = "covid";
public static Connection obtemConexao (){
try{
Connection c = DriverManager.getConnection(
"jdbc:mysql://" + host + ":" + porta + "/" + bd, usuario, senha);
return c;
}
catch (Exception e){
e.printStackTrace();
return null;
		}
	}
}