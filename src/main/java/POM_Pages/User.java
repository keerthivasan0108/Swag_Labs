package POM_Pages;

public class User {
	public String username;
	public String password;
	public User(String username, String password) {
		
		this.username = username;
		this.password = password;
	}
	
	public void printt() {
		System.out.println(this.username+" "+this.password);
	}
	
}
