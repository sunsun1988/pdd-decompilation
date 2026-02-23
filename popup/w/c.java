package com.xunmeng.pinduoduo.popup.w;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static a a(String str) {
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            return new a(null, 0);
        }
        char c = 65535;
        if (l.i(str) == 1634673382 && l.R(str, "fade_in_with_snapshot")) {
            c = 0;
        }
        if (c == 0) {
            str2 = "fade_out";
        }
        return new a(str2, 0);
    }
}
