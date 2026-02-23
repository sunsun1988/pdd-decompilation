package com.xunmeng.pinduoduo.sensitive_api.d.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static Class<c> e;

    public static void b(String str, String str2, String[] strArr, String str3) {
        Class<c> cls;
        if (strArr != null && strArr.length > 0 && (cls = e) != null) {
            try {
                c newInstance = cls.newInstance();
                for (String str4 : strArr) {
                    newInstance.a(str, str2, str4 + " " + str3);
                }
            } catch (Throwable th) {
                Logger.e("ControlMonitor", th);
            }
        }
    }

    public static void a(String str, String str2, String str3) {
        Class<c> cls;
        if (!TextUtils.isEmpty(str3) && (cls = e) != null) {
            try {
                cls.newInstance().a(str, str2, str3);
            } catch (Throwable th) {
                Logger.e("ControlMonitor", th);
            }
        }
    }

    public static b d(String str, String str2) {
        return null;
    }

    public static void c(b bVar) {
    }
}
