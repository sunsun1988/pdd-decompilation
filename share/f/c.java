package com.xunmeng.pinduoduo.share.f;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
class c {
    private final Context g;
    private final com.xunmeng.pinduoduo.share.b.a h;
    private boolean i = false;
    private String j;
    private String k;

    private void l(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                int optInt = jSONObject.optInt("dev_type", 0);
                if (optInt == 1) {
                    String string = jSONObject.getString("dev_app");
                    a m = m(optInt, f(string));
                    if (m != null) {
                        this.i = true;
                        this.j = m.f20752a;
                        this.k = m.b;
                        this.h.R = optInt;
                        this.h.S = string;
                        this.h.b = jSONObject.optString("share_code");
                        return;
                    }
                }
            } catch (Exception e) {
                Logger.e("AppShare.SDKParams", e);
            }
        }
    }

    private a m(int i, String str) {
        try {
            return n(i, new JSONObject(str));
        } catch (Exception e) {
            Logger.e("AppShare.SDKParams", e);
            return null;
        }
    }

    private a n(int i, JSONObject jSONObject) {
        String optString = jSONObject.optString("id");
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        a aVar = new a();
        if (i != 1) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074TP", "0");
            return null;
        }
        aVar.f20752a = optString;
        aVar.b = jSONObject.optString("internal");
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context b() {
        return new b(this.g, this.h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String c(String str) {
        if (this.i) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074TB\u0005\u0007%s\u0005\u0007%s", "0", this.j, str);
            this.h.V = this.k;
            return this.j;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074TC\u0005\u0007%s", "0", str);
        this.h.V = str;
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String d() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074TD", "0");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String e() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074TO", "0");
        return this.h.w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, com.xunmeng.pinduoduo.share.b.a aVar) {
        this.g = context;
        this.h = aVar;
        l(aVar.T);
    }

    public static String f(String str) {
        try {
            com.xunmeng.pinduoduo.secure_interface.c a2 = com.xunmeng.pinduoduo.secure_interface.d.a();
            return new String(a2.d(com.xunmeng.pinduoduo.basekit.commonutil.a.b(str), a2.y(16).getBytes()));
        } catch (Exception e) {
            Logger.e("AppShare.SDKParams", e);
            return com.pushsdk.a.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f20752a;
        String b;

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.i;
    }
}
