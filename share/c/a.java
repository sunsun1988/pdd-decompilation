package com.xunmeng.pinduoduo.share.c;

import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.share.aa;
import com.xunmeng.pinduoduo.share.af;
import com.xunmeng.pinduoduo.share.utils.u;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static final String e;
    private static final String f;
    private static final String g;
    private static final String h;
    private static final String i;

    private static void j(String str, String str2, long j, BaseCallback baseCallback) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074RN\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        if (baseCallback == null) {
            baseCallback = new BaseCallback() { // from class: com.xunmeng.pinduoduo.share.c.a.4
            };
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            new HttpCall.Builder().url(str).header(c.b()).method("POST").params(str2).requestTimeout(j).callbackOnMain(false).callback(baseCallback).build().execute();
        } else {
            baseCallback.onFailure(new IllegalAccessException("url or request is null"));
        }
    }

    static {
        String a2 = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.b);
        e = a2;
        f = a2 + "/api/flow/audience/share/types";
        g = a2 + "/api/flow/audience/share/perform";
        h = a2 + "/api/flow/audience/share/element";
        i = a2 + "/api/flow/audience/share/content";
    }

    public static void a(String str, long j, final aa<com.xunmeng.pinduoduo.share.c.c.c> aaVar) {
        j(f, str, j, new CommonCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.share.c.a.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i2, JSONObject jSONObject) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074RM\u0005\u0007%s", "0", jSONObject);
                aa.this.a((com.xunmeng.pinduoduo.share.c.c.c) JSONFormatUtils.fromJson(jSONObject, com.xunmeng.pinduoduo.share.c.c.c.class));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074S4\u0005\u0007%d", "0", Integer.valueOf(i2));
                u.a(8);
                aa.this.a(null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.e("AppShare.ShareNetService", "types onFailure", exc);
                u.a(8);
                aa.this.a(null);
            }
        });
    }

    public static void b(String str, long j, final aa<com.xunmeng.pinduoduo.share.c.c.b> aaVar) {
        j(h, str, j, new CommonCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.share.c.a.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i2, JSONObject jSONObject) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074S8\u0005\u0007%s", "0", jSONObject);
                aa.this.a((com.xunmeng.pinduoduo.share.c.c.b) JSONFormatUtils.fromJson(jSONObject, com.xunmeng.pinduoduo.share.c.c.b.class));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074S9\u0005\u0007%d", "0", Integer.valueOf(i2));
                u.a(8);
                aa.this.a(null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.e("AppShare.ShareNetService", "element onFailure", exc);
                u.a(8);
                aa.this.a(null);
            }
        });
    }

    public static void c(String str) {
        j(g, str, 0L, null);
    }

    public static void d(com.xunmeng.pinduoduo.share.c.b.a aVar, final aa<com.xunmeng.pinduoduo.share.c.c.a> aaVar) {
        if (!af.b()) {
            aaVar.a(null);
        } else {
            j(i, aVar.f(), af.f(), new CommonCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.share.c.a.3
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: b */
                public void onResponseSuccess(int i2, JSONObject jSONObject) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074S6\u0005\u0007%s", "0", jSONObject);
                    aa.this.a((com.xunmeng.pinduoduo.share.c.c.a) JSONFormatUtils.fromJson(jSONObject, com.xunmeng.pinduoduo.share.c.c.a.class));
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i2, HttpError httpError) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074Sh\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i2), httpError);
                    aa.this.a(null);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    Logger.e("AppShare.ShareNetService", "content onFailure", exc);
                    aa.this.a(null);
                }
            });
        }
    }
}
