package web.service;

/**
 * Business logic to handle login functions.
 * 
 * @author Ahsan.
 */
public class LoginService {

	/**
	 * Static method returns true for successful login, false otherwise.
	 * @param username
	 * @param password
	 * @param dob
	 * @return
	 */
	public static boolean login(String username, String password, String dob) {
		// Match a fixed user name, password, and dob.
		if (username == null || password == null || dob == null) {
			return false;
		}

		// Validation: basic check for empty strings
		if (username.isEmpty() || password.isEmpty() || dob.isEmpty()) {
			return false;
		}

		// Supported users - Updated with user details
		// User: Vasu Tyagi, ID: s224613835, DOB: 2003-06-13
		if ("s224613835".equals(username) && "vasu_pass".equals(password) && "2003-06-13".equals(dob)) {
			return true;
		}
		if ("vasu".equals(username) && "vasu_pass".equals(password) && "2003-06-13".equals(dob)) {
			return true;
		}
		if ("ahsan".equals(username) && "ahsan_pass".equals(password) && "1990-01-01".equals(dob)) {
			return true;
		}
		if ("testuser".equals(username) && "test_pass".equals(password) && "2000-12-31".equals(dob)) {
			return true;
		}
		
		return false;
	}
}
