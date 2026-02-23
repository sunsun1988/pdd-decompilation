package com.xunmeng.pinduoduo.arch.config.internal.abexp;

import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.i;
import com.xunmeng.pinduoduo.arch.config.internal.abexp.a;
import com.xunmeng.pinduoduo.arch.config.j;
import com.xunmeng.pinduoduo.arch.config.m;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c extends com.xunmeng.pinduoduo.arch.config.internal.d.a<a.b> {
    private a.b J;
    private volatile Key L;
    private Map<String, Boolean> K = new ConcurrentHashMap();
    private final Object M = new Object();

    private String N(String str) throws Exception {
        if (str != null) {
            byte[] k = com.xunmeng.pinduoduo.arch.config.e.a.k(str);
            if (k != null) {
                byte[] i = com.xunmeng.pinduoduo.arch.config.e.a.i(k, O(), com.xunmeng.pinduoduo.arch.config.e.a.b());
                if (i != null) {
                    return new String(i);
                }
                Logger.logW("PinRC.ABExpNewStore", "decryptData is null", "0");
                throw new Exception("decryptData is null");
            }
            Logger.logW("PinRC.ABExpNewStore", "decodeValue is null", "0");
            throw new Exception("decodeValue is null");
        }
        Logger.logW("PinRC.ABExpNewStore", "decryptExpInfo value is null", "0");
        throw new Exception("decryptExpInfo value is null");
    }

    private Key O() {
        if (this.L == null) {
            synchronized (this.M) {
                if (this.L == null) {
                    String f = m.d().f(1);
                    if (TextUtils.isEmpty(f)) {
                        i.c(ErrorCode.GetSecretKeyFail.code, "exp get secret key empty");
                        return new SecretKeySpec(com.pushsdk.a.d.getBytes(), "AES");
                    }
                    this.L = new SecretKeySpec(f.getBytes(), "AES");
                }
            }
        }
        return this.L;
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void d(com.xunmeng.pinduoduo.arch.config.bean.a aVar, boolean z) {
        com.xunmeng.pinduoduo.arch.config.internal.g.c.d(aVar, z);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void e(boolean z, boolean z2, boolean z3) {
        com.xunmeng.pinduoduo.arch.config.internal.g.c.e(z, z2, z3);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void f(Set<String> set) {
        com.xunmeng.pinduoduo.arch.config.internal.g.c.g(set);
        com.xunmeng.pinduoduo.arch.config.internal.g.c.f();
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void g(boolean z, String str, boolean z2, boolean z3) {
        com.xunmeng.pinduoduo.arch.config.internal.g.c.h(z, str, z2, z3);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void h(String str) {
        com.xunmeng.pinduoduo.arch.config.internal.g.c.i(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void i(String str) {
        com.xunmeng.pinduoduo.arch.config.internal.g.c.j(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public com.xunmeng.pinduoduo.arch.foundation.a.e<a.b> k(String str, String str2) {
        if (str2 == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072n8", "0");
            return new com.xunmeng.pinduoduo.arch.foundation.a.e(this) { // from class: com.xunmeng.pinduoduo.arch.config.internal.abexp.d

                /* renamed from: a  reason: collision with root package name */
                private final c f8188a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
                public Object get() {
                    return this.f8188a.p();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8188a = this;
                }
            };
        }
        a.b f = a.b.f(str2);
        if (f == null || f.d == null) {
            i.d(ErrorCode.ExpParseFailed.code, "exp from json failed", str);
        }
        if (f != null && f.d != null && f.d.h == 1) {
            try {
                String N = N(f.d.c);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072n9\u0005\u0007%s\u0005\u0007%s", "0", str, N);
                f.d.c = N;
            } catch (Throwable th) {
                Logger.e("PinRC.ABExpNewStore", "parse exception: ", th);
                if (str != null && !Boolean.TRUE.equals(l.h(this.K, str))) {
                    l.I(this.K, str, true);
                    Logger.logI("PinRC.ABExpNewStore", "retry decrypt key: " + str, "0");
                    return k(str, str2);
                }
                f.d.c = null;
                f.d.d = null;
                HashMap hashMap = new HashMap();
                l.I(hashMap, "exp_decrypt_error", Log.getStackTraceString(th));
                l.I(hashMap, "exp_entity", str2);
                i.f(ErrorCode.ExpParseFailed.code, "exp decrypt failed", str, hashMap);
            }
            final a.b bVar = (a.b) com.xunmeng.pinduoduo.arch.foundation.b.e.d(f, this.J);
            return new com.xunmeng.pinduoduo.arch.foundation.a.e(bVar) { // from class: com.xunmeng.pinduoduo.arch.config.internal.abexp.f

                /* renamed from: a  reason: collision with root package name */
                private final a.b f8190a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
                public Object get() {
                    return c.n(this.f8190a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8190a = bVar;
                }
            };
        }
        final a.b bVar2 = (a.b) com.xunmeng.pinduoduo.arch.foundation.b.e.d(f, this.J);
        return new com.xunmeng.pinduoduo.arch.foundation.a.e(bVar2) { // from class: com.xunmeng.pinduoduo.arch.config.internal.abexp.e

            /* renamed from: a  reason: collision with root package name */
            private final a.b f8189a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            public Object get() {
                return c.o(this.f8189a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8189a = bVar2;
            }
        };
    }

    public boolean m(a.b bVar) {
        if (bVar == this.J) {
            return true;
        }
        return false;
    }

    public c() {
        this.s = "ab_exp_update_flag";
        this.t = "ab_exp_update_time";
        this.u = false;
        this.r = com.xunmeng.pinduoduo.arch.config.internal.d.b().f("ab_exp_update_time", com.pushsdk.a.d);
        this.J = new a.b(new ArrayList());
        this.v = new com.xunmeng.pinduoduo.arch.config.internal.util.g("exp_net_update_lock_prefix");
        this.A = com.xunmeng.pinduoduo.arch.config.internal.a.d.f8167a;
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public boolean a() {
        return com.xunmeng.pinduoduo.arch.config.internal.f.b().i("mango_ab_exp");
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void b() {
        com.xunmeng.pinduoduo.arch.config.internal.f.b().d("mango_ab_exp");
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void c(int i) {
        com.xunmeng.pinduoduo.arch.config.internal.f.b().e("mango_ab_exp", i);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public com.xunmeng.pinduoduo.arch.foundation.a.e<j> j() {
        return m.d().s("mango_ab_exp", true);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public long l() {
        return m.j().T();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ a.b p() {
        return this.J;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ a.b n(a.b bVar) {
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ a.b o(a.b bVar) {
        return bVar;
    }
}
