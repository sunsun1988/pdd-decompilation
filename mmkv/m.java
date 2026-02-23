package com.xunmeng.pinduoduo.mmkv;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class m {
    public static <T> boolean a(T t, String str) {
        if (t == null) {
            if (!MMKVCompat.g) {
                Logger.logE("PreConditions", str, "0");
                return false;
            }
            throw new NullPointerException(str);
        }
        return true;
    }

    public static <T> boolean b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            if (!MMKVCompat.g) {
                Logger.logE("PreConditions", str2, "0");
                return false;
            }
            throw new NullPointerException(str2);
        }
        return true;
    }
}
