package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.text.TextUtils;
import java.nio.charset.Charset;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class av {
    public static String a(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        int i3 = 0;
        while (i2 < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            int codePointAt = str.codePointAt(i2);
            String str3 = new String(Character.toChars(codePointAt));
            i3 += Math.min(2, str3.getBytes(Charset.forName("UTF-8")).length);
            if (i3 > i * 2) {
                break;
            }
            sb.append(str3);
            i2 += Character.charCount(codePointAt);
        }
        if (!TextUtils.isEmpty(sb.toString())) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(sb.toString()) < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                return sb.toString() + str2;
            }
            return sb.toString();
        }
        return com.pushsdk.a.d;
    }
}
