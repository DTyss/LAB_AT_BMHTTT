package week_05;

/** Băm họ SHA: SHA-1 (160 bit), SHA-256 (256 bit), SHA-512 (512 bit). */
public final class SHAUtil {

    private SHAUtil() {
    }

    /** variant nhận "SHA-1", "SHA-256" hoặc "SHA-512". */
    public static String sha(String variant, String text) throws Exception {
        return HashUtil.hashText(variant, text);
    }
}
