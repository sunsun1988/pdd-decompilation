package com.xunmeng.pinduoduo.basekit.http.callback;

import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.f;
import com.xunmeng.pinduoduo.net_base.hera.c;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class CommonCallback<T> extends BaseCallback {
    public static com.android.efix.a efixTag;

    public abstract void onResponseSuccess(int i, T t);

    public void onResponseSuccess(int i, T t, com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
        Map<String, Object> hashMap;
        if (d.c(new Object[]{new Integer(i), t, aVar}, this, efixTag, false, 4736).f1422a) {
            return;
        }
        if (aVar != null) {
            hashMap = aVar.b;
        } else {
            hashMap = new HashMap<>();
        }
        onResponseSuccess(i, (int) t, hashMap);
    }

    public void onResponseSuccess(int i, Object obj, T t) {
        if (d.c(new Object[]{new Integer(i), obj, t}, this, efixTag, false, 4738).f1422a) {
            return;
        }
        onResponseSuccess(i, t);
    }

    public void onResponseSuccess(int i, T t, Map<String, Object> map) {
        if (d.c(new Object[]{new Integer(i), t, map}, this, efixTag, false, 4737).f1422a) {
            return;
        }
        onResponseSuccess(i, t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T] */
    public T parseResponseString(String str) throws Throwable {
        Gson gson;
        Object obj;
        e c = d.c(new Object[]{str}, this, efixTag, false, 4739);
        if (c.f1422a) {
            return (T) c.b;
        }
        Type a2 = f.a(getClass());
        if (!"class java.lang.String".equals(a2.toString())) {
            if ("class org.json.JSONObject".equals(a2.toString())) {
                obj = new JSONObject(str);
            } else if ("class org.json.JSONArray".equals(a2.toString())) {
                obj = new JSONArray(str);
            } else {
                try {
                    if (c.c()) {
                        gson = JSONFormatUtils.getGson();
                    } else {
                        gson = com.xunmeng.pinduoduo.basekit.http.gmonitor.a.f8772a;
                    }
                    str = (T) gson.fromJson(str, a2);
                    return str;
                } catch (JsonSyntaxException e) {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00072gI\u0005\u0007%s\u0005\u0007%s", "0", (Object[]) new Object[]{str, a2});
                    throw e;
                }
            }
            return obj;
        }
        return str;
    }

    @Deprecated
    public T parseResponseStringToEmbeddedList(String str, String str2) throws Throwable {
        e c = d.c(new Object[]{str, str2}, this, efixTag, false, 4741);
        if (c.f1422a) {
            return (T) c.b;
        }
        return (T) JSONFormatUtils.a(str, str2, f.a(getClass()));
    }

    public T parseResponseStringWrapper(String str) throws Throwable {
        e c = d.c(new Object[]{str}, this, efixTag, false, 4740);
        if (c.f1422a) {
            return (T) c.b;
        }
        return parseResponseString(str);
    }
}
