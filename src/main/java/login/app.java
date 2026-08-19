package login;

import java.util.ResourceBundle;

public class app {
	public int user_login(String user_id,String id_pass)
	{
	ResourceBundle rb=ResourceBundle.getBundle("refernce");
	String username=rb.getString("username");
	String password=rb.getString("password");
	
	if(user_id.equals(username) && id_pass.equals(password))
	 return 1;
	else return 0;
	}

}
