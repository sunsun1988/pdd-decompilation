package com.xunmeng.pinduoduo.vita.patch.b;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    public static boolean d(String str) {
        if (str != null && l.m(str) != 0) {
            return false;
        }
        return true;
    }

    public static boolean e(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str != null && str2 != null) {
            return l.R(str, str2);
        }
        return false;
    }

    public static List<Integer> f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        return arrayList;
    }

    public static <T> T b(Gson gson, String str, Class<T> cls) {
        try {
            return (T) gson.fromJson(str, (Class<Object>) cls);
        } catch (JsonSyntaxException e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    public static boolean c(String str, String str2) {
        int i;
        int i2;
        if (e(str, str2)) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        String[] k = l.k(str, "\\.");
        String[] k2 = l.k(str2, "\\.");
        int max = Math.max(l.m(str), l.m(str2));
        for (int i3 = 0; i3 < max; i3++) {
            if (i3 < k.length) {
                i = h.c(k[i3]);
            } else {
                i = 0;
            }
            if (i3 < k2.length) {
                i2 = h.c(k2[i3]);
            } else {
                i2 = 0;
            }
            if (i != i2) {
                return false;
            }
        }
        return true;
    }
}
