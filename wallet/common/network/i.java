package com.xunmeng.pinduoduo.wallet.common.network;

import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.C$Gson$Types;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class i<T> {
    private static final boolean enableErrorReport = AbTest.instance().isFlowControl("app_wallet_safe_callback_report_5750", true);

    public abstract void onFailure(Exception exc);

    public abstract void onResponse(String str, int i);

    public abstract void onResponseErrorWithAction(int i, HttpError httpError, T t, Action action);

    public abstract void onResponseSuccess(int i, T t);

    protected Type getType(Class cls) {
        try {
            Type genericSuperclass = cls.getGenericSuperclass();
            if (genericSuperclass instanceof ParameterizedType) {
                Type f = C$Gson$Types.f(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
                Logger.logD("DDPay.Callback", "type = %s", "0", f);
                return f;
            }
            throw new RuntimeException("Missing type parameter.");
        } catch (Exception e) {
            Logger.e("DDPay.Callback", e);
            return null;
        }
    }

    private void reportException(Throwable th) {
        if (!NewAppConfig.debuggable()) {
            if (!enableErrorReport) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Hc", "0");
                return;
            } else {
                com.xunmeng.pinduoduo.apm.crash.core.a.l().x(th);
                return;
            }
        }
        throw new RuntimeException(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T parseResponseString(String str) throws Throwable {
        Object obj;
        Type type = getType(getClass());
        if (type == null) {
            return null;
        }
        if (!"class java.lang.String".equals(type.toString())) {
            if ("class org.json.JSONObject".equals(type.toString())) {
                obj = new JSONObject(str);
            } else if ("class org.json.JSONArray".equals(type.toString())) {
                obj = new JSONArray(str);
            } else {
                try {
                    return (T) JSONFormatUtils.getGson().fromJson(str, type);
                } catch (JsonSyntaxException e) {
                    Logger.e("DDPay.Callback", e);
                    throw e;
                }
            }
            return obj;
        }
        return str;
    }

    public final void safeOnFailure(Exception exc) {
        try {
            onFailure(exc);
        } catch (Throwable th) {
            reportException(th);
        }
    }

    public final void safeOnResponseErrorWithAction(int i, HttpError httpError, T t, Action action) {
        try {
            onResponseErrorWithAction(i, httpError, t, action);
        } catch (Throwable th) {
            reportException(th);
        }
    }

    public final void safeOnResponseSuccess(int i, T t) {
        try {
            onResponseSuccess(i, t);
        } catch (Throwable th) {
            reportException(th);
        }
    }
}
