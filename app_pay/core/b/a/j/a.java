package com.xunmeng.pinduoduo.app_pay.core.b.a.j;

import android.util.Log;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_pay.core.b.a.j.a;
import com.xunmeng.pinduoduo.app_pay.core.b.e;
import com.xunmeng.pinduoduo.app_pay.core.j;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    Runnable f7664a;
    private int f = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_pay.core.b.a.j.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class C0413a extends h {

        /* renamed from: a  reason: collision with root package name */
        boolean f7666a;
        WeakReference<BaseFragment> b;
        c c;
        String d;
        e.a e;

        private C0413a(WeakReference<BaseFragment> weakReference, c cVar, String str, e.a aVar) {
            this.f7666a = false;
            this.b = weakReference;
            this.c = cVar;
            this.d = str;
            this.e = aVar;
        }

        @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.j.h
        public void g(JSONObject jSONObject, int i) {
            BaseFragment baseFragment;
            boolean z = false;
            try {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072bS\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), jSONObject.toString(2));
            } catch (JSONException e) {
                Logger.w("wechat_pap_pay", e);
            }
            if (this.f7666a) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072bT", "0");
                return;
            }
            WeakReference<BaseFragment> weakReference = this.b;
            if (weakReference != null && (baseFragment = weakReference.get()) != null && baseFragment.isAdded()) {
                switch (jSONObject.optInt("status", 0)) {
                    case 10001:
                        this.e.a();
                        z = true;
                        break;
                    case 10002:
                        long min = Math.min(jSONObject.optLong("wait_time", 0L), com.xunmeng.pinduoduo.app_pay.a.r());
                        if (min >= 0) {
                            a.e(a.this, 1);
                            a.this.c(this.b, this.d, 1000 * min, this.e, this);
                            break;
                        } else {
                            this.e.d();
                            z = true;
                            break;
                        }
                    case 10003:
                        this.e.c(jSONObject.optJSONObject("error_info"));
                        z = true;
                        break;
                    default:
                        this.e.d();
                        z = true;
                        break;
                }
                if (z) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072c1", "0");
                    this.f7666a = true;
                    if (a.this.f7664a != null) {
                        com.xunmeng.pinduoduo.app_pay.f.c(a.this.f7664a);
                    }
                    this.c.d();
                    return;
                }
                return;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072bU", "0");
            this.e.d();
            this.c.d();
        }

        public void i() {
            c cVar = this.c;
            if (cVar != null) {
                cVar.e();
            }
        }

        public boolean h() {
            return this.f7666a;
        }
    }

    static /* synthetic */ int e(a aVar, int i) {
        int i2 = aVar.f + i;
        aVar.f = i2;
        return i2;
    }

    private C0413a g(WeakReference<BaseFragment> weakReference, String str, e.a aVar) {
        c cVar = new c(str);
        C0413a c0413a = new C0413a(weakReference, cVar, str, aVar);
        cVar.b = c0413a;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_wechat_pappay_inbox_4750", true)) {
            cVar.c();
        }
        return c0413a;
    }

    public void b(WeakReference<BaseFragment> weakReference, String str, long j, e.a aVar) {
        if (aVar == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072bx", "0");
            return;
        }
        this.f = 1;
        c(weakReference, str, j, aVar, g(weakReference, str, aVar));
    }

    public void c(final WeakReference<BaseFragment> weakReference, final String str, long j, final e.a aVar, final C0413a c0413a) {
        if (j > 0) {
            Runnable runnable = new Runnable(this, weakReference, str, aVar, c0413a) { // from class: com.xunmeng.pinduoduo.app_pay.core.b.a.j.b

                /* renamed from: a  reason: collision with root package name */
                private final a f7667a;
                private final WeakReference b;
                private final String c;
                private final e.a d;
                private final a.C0413a e;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7667a.d(this.b, this.c, this.d, this.e);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7667a = this;
                    this.b = weakReference;
                    this.c = str;
                    this.d = aVar;
                    this.e = c0413a;
                }
            };
            this.f7664a = runnable;
            com.xunmeng.pinduoduo.app_pay.f.b("wechat_pap_pay#papPayQueryDelay", runnable, j);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072bO\u0005\u0007%d", "0", Long.valueOf(j));
            return;
        }
        d(weakReference, str, aVar, c0413a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void d(WeakReference<BaseFragment> weakReference, String str, e.a aVar, C0413a c0413a) {
        BaseFragment baseFragment;
        if (c0413a.h()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072c6", "0");
            c0413a.i();
        } else if (weakReference != null && (baseFragment = weakReference.get()) != null && baseFragment.isAdded()) {
            if (this.f > com.xunmeng.pinduoduo.app_pay.a.q()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072cs", "0");
                aVar.d();
                c0413a.i();
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ct\u0005\u0007%d", "0", Integer.valueOf(this.f));
            i(str, aVar, c0413a);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072cr", "0");
            c0413a.i();
        }
    }

    private void i(String str, final e.a aVar, final C0413a c0413a) {
        String d = j.d();
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "times", String.valueOf(this.f));
        l.K(hashMap, "order_sn", str);
        HttpCall.get().method("post").url(d).header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(new com.xunmeng.pinduoduo.pay_core.g<JSONObject>() { // from class: com.xunmeng.pinduoduo.app_pay.core.b.a.j.a.1
            @Override // com.xunmeng.pinduoduo.pay_core.g
            public void c(int i, HttpError httpError) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072dg\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), String.valueOf(httpError));
                c0413a.i();
                aVar.b(httpError);
            }

            @Override // com.xunmeng.pinduoduo.pay_core.g
            public void d(Exception exc) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072cB\u0005\u0007%s", "0", Log.getStackTraceString(exc));
                c0413a.i();
                aVar.d();
            }

            @Override // com.xunmeng.pinduoduo.pay_core.g
            /* renamed from: g */
            public void e(int i, JSONObject jSONObject) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072bY", "0");
                if (jSONObject == null) {
                    c(0, null);
                } else {
                    c0413a.g(jSONObject, 0);
                }
            }
        }).build().execute();
    }
}
