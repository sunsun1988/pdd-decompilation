package com.xunmeng.pinduoduo.basekit.util;

import android.app.PddActivityThread;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.Character;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class StringUtil {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f8797a = true;

    public static boolean isLetterOrDigit(char c) {
        if (('A' > c || c > 'Z') && ('a' > c || c > 'z')) {
            return '0' <= c && c <= '9';
        }
        return true;
    }

    private static boolean isLetterOrDigit(int i) {
        if ((65 > i || i > 90) && (97 > i || i > 122)) {
            return 48 <= i && i <= 57;
        }
        return true;
    }

    public static String makeATag(String str, String str2) {
        return com.xunmeng.pinduoduo.aop_defensor.h.h("<a href=\"%s\">%s</a>", str, str2);
    }

    public static String aTagToPlainText(String str) {
        Matcher matcher = Pattern.compile("<a.*?>(.*?)</a>", 2).matcher(str);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (matcher.find()) {
            int start = matcher.start();
            int end = matcher.end();
            sb.append(com.xunmeng.pinduoduo.aop_defensor.i.b(str, i, start));
            sb.append(matcher.group(1));
            i = end;
        }
        sb.append(com.xunmeng.pinduoduo.aop_defensor.i.b(str, i, com.xunmeng.pinduoduo.aop_defensor.l.m(str)));
        return sb.toString();
    }

    public static int compareString(String str, String str2) {
        if (str == null) {
            return 1;
        }
        if (str2 == null) {
            return -1;
        }
        return str.compareTo(str2);
    }

    public static boolean containsChinese(String str) {
        return Pattern.compile("[一-龥]").matcher(str).find();
    }

    public static boolean containsSpace(String str) {
        return str.contains(" ");
    }

    public static final Set<String> filterAsrString(String str) {
        HashSet hashSet = new HashSet();
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(com.xunmeng.pinduoduo.aop_defensor.l.l(str)) != 0) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            boolean z = false;
            while (i < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                int codePointAt = str.codePointAt(i);
                i += Character.charCount(codePointAt);
                if (Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS.equals(Character.UnicodeBlock.of(codePointAt))) {
                    if (!z) {
                        sb.setLength(0);
                        z = true;
                    }
                    sb.appendCodePoint(codePointAt);
                } else if (!z && isLetterOrDigit(codePointAt)) {
                    sb.appendCodePoint(codePointAt);
                }
            }
            String sb2 = sb.toString();
            hashSet.add(sb2);
            if (z && !TextUtils.isEmpty(sb2) && com.xunmeng.pinduoduo.aop_defensor.l.m(sb2) >= 3) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.m(sb2) == 3) {
                    hashSet.add(com.xunmeng.pinduoduo.aop_defensor.i.a(sb2, 1));
                } else {
                    hashSet.add(com.xunmeng.pinduoduo.aop_defensor.i.b(sb2, 0, 2));
                    hashSet.add(com.xunmeng.pinduoduo.aop_defensor.i.b(sb2, com.xunmeng.pinduoduo.aop_defensor.l.m(sb2) - 2, com.xunmeng.pinduoduo.aop_defensor.l.m(sb2)));
                }
            }
        }
        return hashSet;
    }

    public static String filterInvalidChar(String str) {
        return Pattern.compile("[^a-z^A-Z^0-9^一-龥~!@#$%^&()_+\"/?':.',\\x20]+$").matcher(str).replaceAll(com.pushsdk.a.d);
    }

    public static final String filterStringCJK(String str) {
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(com.xunmeng.pinduoduo.aop_defensor.l.l(str)) != 0) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                int codePointAt = str.codePointAt(i);
                i += Character.charCount(codePointAt);
                if (Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS.equals(Character.UnicodeBlock.of(codePointAt)) || isLetterOrDigit(codePointAt)) {
                    sb.appendCodePoint(codePointAt);
                }
            }
            return sb.toString();
        }
        return null;
    }

    public static CharSequence getMaxLengthStr(int i, CharSequence charSequence) {
        if (charSequence == null) {
            return com.pushsdk.a.d;
        }
        if (i > 0 && com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence) > i) {
            return ((Object) com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, 0, i)) + "...";
        }
        return charSequence;
    }

    public static String getNonNullString(String str) {
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public static String getPercentString(float f) {
        return com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%d%%", Integer.valueOf((int) (f * 100.0f)));
    }

    public static String getSecretNumber(String str, int i) {
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 0) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) <= i) {
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.m(str); i2++) {
                    sb.append("*");
                }
                return sb.toString();
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) <= i + 4) {
                return "****" + com.xunmeng.pinduoduo.aop_defensor.i.b(str, 4, com.xunmeng.pinduoduo.aop_defensor.l.m(str));
            } else {
                return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, (com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 4) - 4) + "****" + com.xunmeng.pinduoduo.aop_defensor.i.b(str, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 4, com.xunmeng.pinduoduo.aop_defensor.l.m(str));
            }
        }
        return "***";
    }

    public static String ifNullToEmpty(String str) {
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public static boolean isALetter(String str) {
        return !Pattern.compile("[^a-zA-Z]").matcher(str).matches();
    }

    public static boolean isChineseChar(char c) {
        return Pattern.compile("[一-龥]").matcher(String.valueOf(c)).find();
    }

    public static boolean isDigital(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public static boolean isEmoji(char c) {
        boolean find = Pattern.compile("[🀀-\u1f3ff]|[🐀-\u1f7ff]|[☀-⟿]", 66).matcher(String.valueOf(c)).find();
        if ((c != 0 && c != '\t' && c != '\n' && c != '\r' && ((c < ' ' || c > 55295) && (c < 57344 || c > 65533))) || find) {
            return true;
        }
        return false;
    }

    public static boolean isPhoneHashed(String str) {
        if (f8797a && !str.startsWith("*#*")) {
            return false;
        }
        return true;
    }

    public static boolean isSpace(char c) {
        if (c == ' ') {
            return true;
        }
        return false;
    }

    public static boolean isValidPassword(String str) {
        return Pattern.compile("[a-zA-Z0-9`~!@#$%^&*()_+-={}|\\[\\]\\:\"\\\\;'<>?,./]{6,16}$").matcher(str).matches();
    }

    public static String phoneHashValue(String str) {
        if (f8797a) {
            return makeMd5("*#*" + str + "#*#");
        }
        return str;
    }

    public static String removeBlanks(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        for (int length = sb.length() - 1; length >= 0; length--) {
            if (' ' == sb.charAt(length) || '\n' == sb.charAt(length) || '\t' == sb.charAt(length) || '\r' == sb.charAt(length)) {
                sb.deleteCharAt(length);
            }
        }
        return sb.toString();
    }

    public static String replaceAll(String str, String str2, String str3) {
        int i;
        if (str == null) {
            return null;
        }
        if (isEmpty(str2)) {
            return str;
        }
        if (str3 == null) {
            str3 = com.pushsdk.a.d;
        }
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
        int m2 = com.xunmeng.pinduoduo.aop_defensor.l.m(str2);
        int m3 = com.xunmeng.pinduoduo.aop_defensor.l.m(str3);
        int i2 = 0;
        if (m2 == m3) {
            i = m;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                int indexOf = str.indexOf(str2, i3);
                if (indexOf == -1) {
                    break;
                }
                i4++;
                i3 = indexOf + m2;
            }
            if (i4 == 0) {
                return str;
            }
            i = m - (i4 * (m2 - m3));
        }
        int indexOf2 = str.indexOf(str2, 0);
        if (indexOf2 == -1) {
            return str;
        }
        StringBuilder sb = new StringBuilder(i);
        while (indexOf2 != -1) {
            sb.append(com.xunmeng.pinduoduo.aop_defensor.i.b(str, i2, indexOf2));
            sb.append(str3);
            i2 = indexOf2 + m2;
            indexOf2 = str.indexOf(str2, i2);
        }
        sb.append(com.xunmeng.pinduoduo.aop_defensor.i.b(str, i2, m));
        return sb.toString();
    }

    public static String toHexString(byte[] bArr) {
        return toHexString(bArr, com.pushsdk.a.d);
    }

    public static String toHexString(byte[] bArr, String str) {
        if (bArr != null && bArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (byte b : bArr) {
                if (sb.length() > 0 && !TextUtils.isEmpty(str)) {
                    sb.append(str);
                }
                int i = b & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        }
        return com.pushsdk.a.d;
    }

    public static String wrapperNull(String str, String str2) {
        if (str != null) {
            return str;
        }
        return str2;
    }

    public static int counterChars(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.m(str); i2++) {
            char charAt = str.charAt(i2);
            if (charAt > 0 && charAt < 127) {
                i++;
            } else {
                i += 2;
            }
        }
        return i;
    }

    public static final String filterUCS4(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int i = 0;
        if (str.codePointCount(0, com.xunmeng.pinduoduo.aop_defensor.l.m(str)) == com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        while (i < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            int codePointAt = str.codePointAt(i);
            i += Character.charCount(codePointAt);
            if (!Character.isSupplementaryCodePoint(codePointAt)) {
                sb.appendCodePoint(codePointAt);
            }
        }
        return sb.toString();
    }

    public static String get32UUID() {
        return replaceAll(UUID.randomUUID().toString(), "-", com.pushsdk.a.d);
    }

    public static String get36UUID() {
        return UUID.randomUUID().toString();
    }

    public static String getNonNullTrimString(String str) {
        return com.xunmeng.pinduoduo.aop_defensor.l.l(getNonNullString(str));
    }

    public static String getString(int i) {
        return ImString.getStringForAop(PddActivityThread.getApplication(), i);
    }

    public static String getString(int i, Object... objArr) {
        return ImString.getStringForAop(PddActivityThread.getApplication(), i, objArr);
    }

    public static boolean isEmpty(String str) {
        return TextUtils.isEmpty(str);
    }

    public static boolean isEmptyOrNull(String str) {
        if (TextUtils.isEmpty(str) || com.xunmeng.pinduoduo.aop_defensor.l.S("null", str)) {
            return true;
        }
        return false;
    }

    public static boolean isEqualIgnoreBroadSense(String str, String str2) {
        if (isEmpty(str)) {
            return isEmpty(str2);
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2);
    }

    public static boolean isValidEmail(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile(".+@.+\\..+").matcher(str).matches();
    }

    public static String makeMd5(String str) {
        return MD5Utils.digest(str);
    }

    public static String normalizeUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!str.contains("://")) {
            return "http://" + str;
        }
        return str;
    }

    public static String opt(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str;
    }

    public static String trimChars(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) * 2 <= i) {
            return str;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.m(str); i3++) {
            char charAt = str.charAt(i3);
            if (charAt > 0 && charAt < 127) {
                i2++;
            } else {
                i2 += 2;
            }
        }
        if (i2 <= i) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < com.xunmeng.pinduoduo.aop_defensor.l.m(str); i5++) {
            char charAt2 = str.charAt(i5);
            if (charAt2 > 0 && charAt2 < 127) {
                i4++;
            } else {
                i4 += 2;
            }
            if (i4 > i) {
                break;
            }
            sb.append(charAt2);
        }
        return sb.toString();
    }

    public static String trimEnd(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1;
        int i = m;
        while (i >= 0 && str.charAt(i) <= ' ') {
            i--;
        }
        if (i == m) {
            return str;
        }
        return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i + 1);
    }

    public static String trimStart(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int i = 0;
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1;
        while (i <= m && str.charAt(i) <= ' ') {
            i++;
        }
        if (i == 0) {
            return str;
        }
        return com.xunmeng.pinduoduo.aop_defensor.i.b(str, i, m + 1);
    }
}
