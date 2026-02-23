package com.xunmeng.pinduoduo.effect.e_component.utils;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    public static int a(String str) {
        return b(str, 0);
    }

    public static int b(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                Logger.w("NumberUtils", e);
            }
        }
        return i;
    }

    public static long c(String str, long j) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException e) {
                Logger.w("NumberUtils", e);
            }
        }
        return j;
    }
}
