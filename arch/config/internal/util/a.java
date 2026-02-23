package com.xunmeng.pinduoduo.arch.config.internal.util;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.Type;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static Gson d = new Gson();

    public static <T> T b(String str, Type type) {
        if (type != null && !TextUtils.isEmpty(str)) {
            try {
                return (T) d.fromJson(str, type);
            } catch (Exception e) {
                Logger.e("PinRC.GsonUtil", "fromJson exception", e);
            }
        }
        return null;
    }

    public static <T> T c(String str, Class<T> cls) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                return (T) d.fromJson(str, (Class<Object>) cls);
            } catch (Exception e) {
                Logger.e("PinRC.GsonUtil", "fromJson class exception", e);
            }
        }
        return null;
    }

    public static String a(Object obj) {
        if (obj == null) {
            return com.pushsdk.a.d;
        }
        try {
            return d.toJson(obj);
        } catch (Exception e) {
            Logger.e("PinRC.GsonUtil", "toJson exception", e);
            return com.pushsdk.a.d;
        }
    }
}
