package week_05;

/** Băm MD5 (128 bit). MD5 đã yếu với va chạm, chỉ dùng để học và kiểm tra toàn vẹn cơ bản. */
public final class MD5Util {

    private MD5Util() {
    }

    public static String md5(String text) throws Exception {
        return HashUtil.hashText("MD5", text);
    }
}
