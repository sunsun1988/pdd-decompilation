package com.xunmeng.pinduoduo.net_base.hera.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    public static int a(String str, int i) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u0007IN\u0005\u0007%s", "0");
            }
        }
        return i;
    }

    public static long b(String str, long j) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException unused) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u0007IN\u0005\u0007%s", "0");
            }
        }
        return j;
    }
}
