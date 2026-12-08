package week_05;

import org.mindrot.jbcrypt.BCrypt;

/** Băm mật khẩu bằng BCrypt (có salt, có cost - băm chậm để chống dò). */
public final class BCryptUtil {

    private BCryptUtil() {
    }

    /** Băm mật khẩu với cost 12. Mỗi lần băm cho chuỗi khác nhau vì salt ngẫu nhiên. */
    public static String hash(char[] password) {
        return BCrypt.hashpw(new String(password), BCrypt.gensalt(12));
    }

    /** Kiểm tra mật khẩu có khớp với chuỗi băm đã lưu hay không. */
    public static boolean verify(char[] password, String stored) {
        try {
            return BCrypt.checkpw(new String(password), stored);
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }
}
