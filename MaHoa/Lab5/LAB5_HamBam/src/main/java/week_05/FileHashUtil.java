package week_05;

import java.nio.file.Path;

/** Băm tệp để kiểm tra tính toàn vẹn: so vân tay băm trước và sau khi truyền. */
public final class FileHashUtil {

    private FileHashUtil() {
    }

    public static String hashFile(String algorithm, Path file) throws Exception {
        return HashUtil.hashFile(algorithm, file);
    }

    /** So sánh không phân biệt hoa thường; true nếu hai vân tay trùng nhau. */
    public static boolean matches(String expected, String actual) {
        return expected != null && actual != null
                && expected.trim().equalsIgnoreCase(actual.trim());
    }
}
