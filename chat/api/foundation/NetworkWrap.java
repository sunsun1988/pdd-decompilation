package com.xunmeng.pinduoduo.chat.api.foundation;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes3.dex */
public class NetworkWrap {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class BaseResponse {
        @SerializedName(Consts.ERRPR_CODE)
        public long errorCode;
        @SerializedName(Consts.ERROR_MSG)
        public String errorMsg;
        public JsonElement result;
        public boolean success;

        public BaseResponse() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static abstract class a<T> extends CMTCallback<BaseResponse> {
        private Class<T> e;

        public abstract void a(b bVar, T t);

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: b */
        public void onResponseSuccess(int i, BaseResponse baseResponse) {
            b bVar;
            if (baseResponse == null) {
                PLog.logW(com.pushsdk.a.d, "\u0005\u00072Qi", "0");
                return;
            }
            long j = baseResponse.errorCode;
            if (!TextUtils.isEmpty(baseResponse.errorMsg)) {
                PLog.logW("NetworkWrap", "response has error message: " + baseResponse.errorMsg, "0");
            }
            if (j == 0 && TextUtils.isEmpty(baseResponse.errorMsg)) {
                bVar = null;
            } else {
                bVar = new b(baseResponse.errorCode, baseResponse.errorMsg);
            }
            if (baseResponse.result == null) {
                a(bVar, null);
            } else {
                c(bVar, baseResponse.result);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        public void c(b bVar, JsonElement jsonElement) {
            a(bVar, f.d(jsonElement, this.e));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: d */
        public BaseResponse parseResponseString(String str) throws Throwable {
            try {
                return (BaseResponse) new Gson().fromJson(str, (Class<Object>) BaseResponse.class);
            } catch (JsonSyntaxException e) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00072Qn\u0005\u0007%s", "0", str);
                throw e;
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            a(new b(-1L, ImString.getString((int) R.string.app_chat_like_network_error)), null);
        }

        public a(Class<T> cls) {
            this.e = cls;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            a(new b(i, (String) m.b.a(httpError).g(i.f8962a).c(ImString.getString((int) R.string.app_chat_like_network_error))), null);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static abstract class c<T> extends a<List<T>> {
        private Class<T> e;

        public c(Class<T> cls) {
            super(null);
            this.e = cls;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
        public void c(b bVar, JsonElement jsonElement) {
            if (jsonElement instanceof com.google.gson.g) {
                a(bVar, f.h((com.google.gson.g) jsonElement, this.e));
            } else {
                a(bVar, null);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public long f8958a;
        public String b;

        public b(long j, String str) {
            this.f8958a = j;
            this.b = str;
        }

        public String toString() {
            return com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.getDefault(), "error code: %d, error message: %s", Long.valueOf(this.f8958a), this.b);
        }
    }

    public static void a(String str, Map<String, String> map, a aVar) {
        b(str, new JSONObject(map), aVar);
    }

    public static void b(String str, JSONObject jSONObject, a aVar) {
        d(str, jSONObject.toString(), aVar);
    }

    public static void c(String str, JsonObject jsonObject, a aVar) {
        d(str, jsonObject.toString(), aVar);
    }

    public static void d(String str, String str2, a aVar) {
        e(str, str2, com.xunmeng.pinduoduo.aj.c.b(), aVar);
    }

    public static void e(String str, String str2, HashMap<String, String> hashMap, a aVar) {
        if (TextUtils.isEmpty(str)) {
            PLog.logW("NetworkWrap", com.pushsdk.a.d, "0");
            return;
        }
        String str3 = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + str;
        PLog.logD(com.pushsdk.a.d, "\u0005\u00072QH\u0005\u0007%s\u0005\u0007%s", "0", str3, str2);
        HttpCall.Builder callback = HttpCall.get().method("POST").url(str3).header(hashMap).callback(aVar);
        if (!TextUtils.isEmpty(str2)) {
            callback.params(str2).build().execute();
        } else {
            callback.build().execute();
        }
    }
}
