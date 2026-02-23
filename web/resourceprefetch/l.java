package com.xunmeng.pinduoduo.web.resourceprefetch;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import java.io.IOException;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.web.resourceprefetch.a.a f26118a;
    public String b;
    public volatile boolean c = false;
    private WeakReference<a> g;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    private void i(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766L", "0");
            return;
        }
        String optString = jSONObject.optString("src");
        String optString2 = jSONObject.optString("type");
        String optString3 = jSONObject.optString("size");
        if (!TextUtils.isEmpty(optString2) && m(optString2)) {
            if (!l(optString3)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000767m\u0005\u0007%s", "0", optString3);
                return;
            } else if (TextUtils.isEmpty(optString)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000767o", "0");
                return;
            } else {
                ResourcePrefetchItemQueue a2 = g.b().a();
                a2.add(new f(this.b, optString2, optString, this.f26118a.d(), i));
                Logger.logI(com.pushsdk.a.d, "\u0005\u000767Y\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(a2.size()), optString);
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000766N\u0005\u0007%s", "0", optString2);
    }

    private boolean j() {
        if (TextUtils.isEmpty(this.f26118a.e())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000767Z", "0");
            return true;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y(this.f26118a.e(), "false"));
    }

    private int k(int i) {
        return Math.min(i, this.f26118a.f());
    }

    public void d() {
        a aVar = this.g.get();
        if (aVar != null) {
            aVar.a();
        }
    }

    public void f(String str) {
        try {
            int i = 0;
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765O\u0005\u0007%s", "0", Integer.valueOf(str.length()));
            JSONArray jSONArray = new JSONArray(str);
            Integer consumeRecord = g.b().a().getConsumeRecord(this.f26118a.d());
            g.b().a().setJsonMaxCountRecord(this.f26118a.d(), Integer.valueOf(k(jSONArray.length())));
            g.b().a().putJsonStringRecord(this.f26118a.d(), str);
            if (consumeRecord != null) {
                i = consumeRecord.intValue();
            }
            while (i < k(jSONArray.length())) {
                if (this.c) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000765P", "0");
                    return;
                } else {
                    i(jSONArray.optJSONObject(i), i);
                    i++;
                }
            }
            j.b(this.b, this.f26118a.d(), true);
        } finally {
            try {
            } finally {
            }
        }
    }

    public l(a aVar, com.xunmeng.pinduoduo.web.resourceprefetch.a.a aVar2, String str) {
        this.f26118a = aVar2;
        this.b = str;
        this.g = new WeakReference<>(aVar);
    }

    private void h() {
        String jsonStringRecord = g.b().a().getJsonStringRecord(this.f26118a.d());
        if (!TextUtils.isEmpty(jsonStringRecord)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007653", "0");
            f(jsonStringRecord);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000765M\u0005\u0007%s", "0", this.f26118a.d());
        QuickCall.m(this.f26118a.d()).l(true).E(false).L().w(new QuickCall.b<String>() { // from class: com.xunmeng.pinduoduo.web.resourceprefetch.l.1
            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(IOException iOException) {
                Logger.e("Uno.ResourcePrefetchProduceTask", "onFailure: error is %s", iOException);
                j.b(l.this.b, l.this.f26118a.d(), false);
                l.this.d();
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(com.xunmeng.pinduoduo.arch.quickcall.f<String> fVar) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000764Z", "0");
                if (fVar == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007650", "0");
                    l.this.d();
                    return;
                }
                String h = fVar.h();
                if (TextUtils.isEmpty(h)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007654", "0");
                    l.this.d();
                    return;
                }
                l.this.f(h);
            }
        });
    }

    private boolean l(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007680", "0");
            return true;
        } else if (com.xunmeng.pinduoduo.web.resourceprefetch.a.b.a().h() >= ((int) com.xunmeng.pinduoduo.aop_defensor.h.f(str))) {
            return true;
        } else {
            return false;
        }
    }

    private boolean m(String str) {
        return com.xunmeng.pinduoduo.web.resourceprefetch.a.b.a().g().contains(str);
    }

    public void e() {
        if (!j()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764x\u0005\u0007%s", "0", this.f26118a.d());
            d();
        } else if (TextUtils.isEmpty(this.f26118a.d())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764y", "0");
            d();
        } else if (g.b().a().isJsonLoaded(this.f26118a.d())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007651", "0");
            d();
        } else {
            h();
        }
    }
}
