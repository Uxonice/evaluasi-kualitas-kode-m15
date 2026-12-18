/**
 * Pengujian ekuivalensi perilaku antara UserService (asli) dan UserServiceRefactored.
 */
public class UserServiceTest {

  private static int passed = 0;

  private static void assertEquals(String label, String expected, String actual) {
    if (!expected.equals(actual)) {
      throw new AssertionError(
          "FAIL [" + label + "]: expected='" + expected + "', actual='" + actual + "'");
    }
    passed++;
    System.out.println("PASS [" + label + "] -> " + actual);
  }

  public static void main(String[] args) {
    UserService legacy = new UserService();
    UserServiceRefactored refactored = new UserServiceRefactored();

    Object[][] cases = {
      {"admin_super", "admin", "Ahmad", 21, "a@polije.ac.id", true, "super", 1},
      {"admin_regular", "admin", "Ahmad", 21, "a@polije.ac.id", true, "staff", 1},
      {"admin_inactive", "admin", "Ahmad", 21, "a@polije.ac.id", false, "super", 1},
      {"admin_too_young", "admin", "Ahmad", 18, "a@polije.ac.id", true, "super", 1},
      {"user_adult", "user", "Budi", 20, "b@polije.ac.id", true, "member", 2},
      {"user_young", "user", "Budi", 17, "b@polije.ac.id", true, "member", 2},
      {"unknown_type", "guest", "Citra", 25, "c@polije.ac.id", true, "none", 3},
    };

    for (Object[] c : cases) {
      String label = (String) c[0];
      String type = (String) c[1];
      String name = (String) c[2];
      int age = (int) c[3];
      String email = (String) c[4];
      boolean isActive = (boolean) c[5];
      String role = (String) c[6];
      int dept = (int) c[7];

      String expected = legacy.processUser(type, name, age, email, isActive, role, dept);
      String actual =
          refactored.processUser(
              new UserServiceRefactored.UserRequest(
                  type, name, age, email, isActive, role, dept));
      assertEquals(label, expected, actual);
    }

    // Uji tambahan null-safety pada versi refactored
    assertEquals("null_request", "Unknown", refactored.processUser(null));
    System.out.println("ALL " + passed + " ASSERTIONS PASSED.");
  }
}
