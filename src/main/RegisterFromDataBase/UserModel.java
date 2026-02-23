package main.RegisterFromDataBase;

public class UserModel {
	
	 	private String firstName;
	    private String lastName;
	    private String email;
	    private String password;
	    private String phone;
	    private String loginName;

	    public UserModel(String firstName, String lastName, String email,
	                     String password, String phone, String loginName) {
	        this.firstName = firstName;
	        this.lastName = lastName;
	        this.email = email;
	        this.password = password;
	        this.phone = phone;
	        this.loginName = loginName;
	    }

	    public String getFirstName() { return firstName; }
	    public String getLastName() { return lastName; }
	    public String getEmail() { return email; }
	    public String getPassword() { return password; }
	    public String getPhone() { return phone; }
	    public String getLoginName() { return loginName; }
    }


