import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

/**
 * Layanan pemrosesan pengguna hasil refactoring untuk menurunkan kompleksitas,
 * menghilangkan deep nesting, dan mematuhi standar kualitas kode Java.
 */
public class UserServiceRefactored {

  private static final int MIN_ADULT_AGE = 18;
  private static final String TYPE_ADMIN = "admin";
  private static final String TYPE_USER = "user";
  private static final String ROLE_SUPER = "super";

  private static final String RESULT_UNKNOWN = "Unknown";
  private static final String RESULT_INACTIVE_ADMIN = "Inactive Admin";
  private static final String RESULT_TOO_YOUNG = "Too young";
  private static final String RESULT_YOUNG_USER = "Young User";

  private final Map<String, Function<UserRequest, String>> handlers =
      Map.of(
          TYPE_ADMIN, this::processAdmin,
          TYPE_USER, this::processRegularUser);

  /**
   * Parameter Object untuk menggantikan 7 parameter primitif pada metode asli.
   *
   * @param type jenis pengguna ("admin" atau "user")
   * @param name nama pengguna
   * @param age usia pengguna
   * @param email alamat email pengguna
   * @param isActive status keaktifan akun
   * @param role peran otorisasi pengguna
   * @param departmentId identitas departemen
   */
  public record UserRequest(
      String type,
      String name,
      int age,
      String email,
      boolean isActive,
      String role,
      int departmentId) {}

  /**
   * Memproses data pengguna menggunakan Strategy Map dispatch dan Guard Clauses.
   *
   * @param request objek permintaan pengguna
   * @return label klasifikasi hasil pemrosesan pengguna
   */
  public String processUser(UserRequest request) {
    if (request == null || request.type() == null) {
      return RESULT_UNKNOWN;
    }
    Function<UserRequest, String> handler = handlers.get(request.type());
    return handler != null ? handler.apply(request) : RESULT_UNKNOWN;
  }

  private String processAdmin(UserRequest request) {
    if (!isAdult(request.age())) {
      return RESULT_TOO_YOUNG;
    }
    if (!request.isActive()) {
      return RESULT_INACTIVE_ADMIN;
    }
    if (Objects.equals(ROLE_SUPER, request.role())) {
      return "Admin Super: " + request.name();
    }
    return "Admin: " + request.name();
  }

  private String processRegularUser(UserRequest request) {
    if (!isAdult(request.age())) {
      return RESULT_YOUNG_USER;
    }
    return "User: " + request.name();
  }

  private boolean isAdult(int age) {
    return age > MIN_ADULT_AGE;
  }
}
