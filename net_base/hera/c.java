package com.xunmeng.pinduoduo.net_base.hera;

import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18285a = null;
    public static boolean b = false;
    private static boolean h = true;
    private static boolean i = true;
    private static boolean j;

    public static void d(boolean z) {
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, null, f18285a, true, 9934).f1422a) {
            return;
        }
        j = z;
        Logger.logI("OptNetUtils", "setEnablePreLoadJsonAb:" + z, "0");
    }

    public static void e(boolean z) {
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, null, f18285a, true, 9935).f1422a) {
            return;
        }
        b = z;
        Logger.logI("OptNetUtils", "setUseAysnPreHeatingInHttpCall:" + z, "0");
    }

    public static List<String> f(String str) {
        e c = d.c(new Object[]{str}, null, f18285a, true, 9936);
        if (c.f1422a) {
            return (List) c.b;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                return g(new JSONArray(str));
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074ao\u0005\u0007%s", "0", l.r(th));
        }
        return null;
    }

    public static List<String> g(JSONArray jSONArray) {
        e c = d.c(new Object[]{jSONArray}, null, f18285a, true, 9937);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            String optString = jSONArray.optString(i2, null);
            if (!TextUtils.isEmpty(optString)) {
                arrayList.add(optString);
            }
        }
        return arrayList;
    }

    public static boolean c() {
        if (i && j) {
            return true;
        }
        return false;
    }
}
