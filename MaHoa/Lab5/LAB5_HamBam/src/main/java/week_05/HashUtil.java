package week_05;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;

/** Hàm băm dùng chung: băm văn bản (UTF-8) và băm tệp theo khối 8 KB. */
public final class HashUtil {

    private HashUtil() {
    }

    /** Đổi mảng byte sang chuỗi hex thường (vd 0a1b...). */
    public static String toHex(byte[] data) {
        StringBuilder sb = new StringBuilder(data.length * 2);
        for (byte b : data) {
            sb.append(Character.forDigit((b >> 4) & 0xF, 16));
            sb.append(Character.forDigit(b & 0xF, 16));
        }
        return sb.toString();
    }

    /** Băm một chuỗi văn bản bằng thuật toán cho trước (MD5, SHA-1, SHA-256, SHA-512). */
    public static String hashText(String algorithm, String text) throws Exception {
        MessageDigest md = MessageDigest.getInstance(algorithm);
        byte[] digest = md.digest(text.getBytes(StandardCharsets.UTF_8));
        return toHex(digest);
    }

    /** Băm toàn bộ một tệp (đọc từng khối 8 KB nên không tốn bộ nhớ với tệp lớn). */
    public static String hashFile(String algorithm, Path file) throws Exception {
        MessageDigest md = MessageDigest.getInstance(algorithm);
        byte[] buffer = new byte[8192];
        try (InputStream in = Files.newInputStream(file)) {
            int read;
            while ((read = in.read(buffer)) != -1) {
                md.update(buffer, 0, read);
            }
        }
        return toHex(md.digest());
    }
}
