package lab11;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SecurityTest {

	@Test
	public void testLoginEmptyUserId() {
String userId = "", password = "Freddy99";
Security security = new Security();
boolean actual = security.login(userId, password);
boolean expected = false;
assertEquals(expected, actual);
// assertFalse(actual);   // can also use this assert
 }

	@Test
	public void testEmptyPassword() {
String userId = "Freddy12", password = "";
Security security = new Security();
boolean actual = security.login(userId, password);
boolean expected = false;
assertEquals(expected, actual);
// assertFalse(actual);   // can also use this assert
 }

	@Test
	public void testValidIDAndPassword() {
String userId = "Freddy12", password = "Password1";
Security security = new Security();
boolean actual = security.login(userId, password);
boolean expected = true;
assertEquals(expected, actual);
// assertFalse(actual);   // can also use this assert
 }
	

	@Test
	public void testShortPassword() {
String userId = "Freddy12", password = "Pass1";
Security security = new Security();
boolean actual = security.login(userId, password);
boolean expected = false;
assertEquals(expected, actual);
// assertFalse(actual);   // can also use this assert
 }
}
