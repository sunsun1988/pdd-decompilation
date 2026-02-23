package com.xunmeng.pinduoduo.sa.e;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    public static ContentResolver a(Context context, String str) {
        Context a2;
        if (Build.VERSION.SDK_INT >= 30 && com.xunmeng.pinduoduo.sensitive_api.e.b.g() && (a2 = a.a(context, str)) != null) {
            return a2.getContentResolver();
        }
        return context.getContentResolver();
    }

    public static Object b(Context context, Class cls, String str) {
        Context a2;
        if (Build.VERSION.SDK_INT >= 30 && com.xunmeng.pinduoduo.sensitive_api.e.b.g() && (a2 = a.a(context, str)) != null) {
            return a2.getSystemService(cls);
        }
        return context.getSystemService(cls);
    }
}
