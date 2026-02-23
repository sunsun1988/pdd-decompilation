package com.xunmeng.pinduoduo.face_anti_spoofing_ui.c;

import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.C$Gson$Types;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class g<T> {
    public abstract void d(int i, HttpError httpError);

    public abstract void g(int i, T t);

    public abstract void h(String str, int i) throws JSONException;

    protected Type m(Class cls) {
        try {
            Type genericSuperclass = cls.getGenericSuperclass();
            if (genericSuperclass instanceof ParameterizedType) {
                Type f = C$Gson$Types.f(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
                Logger.logD("FaceAntiSpoofing.Callback", "type = %s", "0", f);
                return f;
            }
            throw new RuntimeException("Missing type parameter.");
        } catch (Exception e) {
            Logger.e("FaceAntiSpoofing.Callback", e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T l(String str) throws Throwable {
        Object obj;
        Type m = m(getClass());
        if (m == null) {
            return null;
        }
        if (!"class java.lang.String".equals(m.toString())) {
            if ("class org.json.JSONObject".equals(m.toString())) {
                obj = new JSONObject(str);
            } else if ("class org.json.JSONArray".equals(m.toString())) {
                obj = new JSONArray(str);
            } else {
                try {
                    return (T) JSONFormatUtils.getGson().fromJson(str, m);
                } catch (JsonSyntaxException e) {
                    Logger.e("FaceAntiSpoofing.Callback", e);
                    throw e;
                }
            }
            return obj;
        }
        return str;
    }
}
