package com.xunmeng.pinduoduo.x;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static String f26244a = "data:image/gif;base64,";
    public static String b = "data:image/png;base64,";
    public static String c = "data:image/jpeg;base64,";
    public static String d = "data:image/x-icon;base64,";
    public static String e = "data:";

    public static boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int o = l.o(str, "?");
        if (o != -1) {
            str = i.b(str, 0, o);
        }
        String lowerCase = str.toLowerCase();
        if (!lowerCase.endsWith("jpg") && !lowerCase.endsWith("jpeg") && !lowerCase.endsWith("png") && !lowerCase.endsWith("gif") && !lowerCase.endsWith("webp") && !lowerCase.endsWith("ico") && !lowerCase.endsWith("bmp")) {
            return false;
        }
        return true;
    }
}
