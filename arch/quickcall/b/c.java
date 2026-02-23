package com.xunmeng.pinduoduo.arch.quickcall.b;

import android.os.SystemClock;
import com.aimi.android.common.http.CquickCallBizLogicDelegate;
import com.android.efix.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.quickcall.NeedReturnException;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.UnknownHostException;
import java.util.List;
import okhttp3.OkHttpClient;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.f;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8352a;
    private static c e;
    private static a f;
    private static Class<? extends a> g;
    private static boolean h;

    public static c b() {
        e c = com.android.efix.d.c(new Object[0], null, f8352a, true, 21042);
        if (c.f1422a) {
            return (c) c.b;
        }
        if (e == null) {
            synchronized (c.class) {
                if (e == null) {
                    e = new c();
                }
            }
        }
        return e;
    }

    public void c(a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f8352a, false, 21076).f1422a) {
            return;
        }
        synchronized (this) {
            if (f == null) {
                f = aVar;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072rc", "0");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public void checkTagIllegalOrNot(Object obj) {
        a d;
        if (!com.android.efix.d.c(new Object[]{obj}, this, f8352a, false, 21094).f1422a && (d = d()) != null) {
            d.checkTagIllegalOrNot(obj);
        }
    }

    public a d() {
        a newInstance;
        e c = com.android.efix.d.c(new Object[0], this, f8352a, false, 21078);
        if (c.f1422a) {
            return (a) c.b;
        }
        if (!h) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (this) {
                if (!h) {
                    h = true;
                    if (f == null && (newInstance = g.newInstance()) != null) {
                        f = newInstance;
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072rF\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
                    }
                }
            }
        }
        if (f == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072rN", "0");
        }
        return f;
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public boolean debugToolisReady() {
        e c = com.android.efix.d.c(new Object[0], this, f8352a, false, 21121);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        a d = d();
        if (d != null) {
            return d.debugToolisReady();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public boolean enableUsePnetFeatureInDebugTool() {
        e c = com.android.efix.d.c(new Object[0], this, f8352a, false, 21122);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        a d = d();
        if (d != null) {
            return d.enableUsePnetFeatureInDebugTool();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public f getApiCall(af afVar, com.xunmeng.pinduoduo.net_base.hera.model.c cVar) {
        e c = com.android.efix.d.c(new Object[]{afVar, cVar}, this, f8352a, false, 21088);
        if (c.f1422a) {
            return (f) c.b;
        }
        a d = d();
        if (d != null) {
            return d.getApiCall(afVar, cVar);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public boolean getLiteAb(String str, boolean z) {
        e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8352a, false, 21105);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        a d = d();
        if (d != null) {
            return d.getLiteAb(str, z);
        }
        return z;
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public String getShardValueFromshardKey(String str) {
        e c = com.android.efix.d.c(new Object[]{str}, this, f8352a, false, 21125);
        if (c.f1422a) {
            return (String) c.b;
        }
        a d = d();
        if (d != null) {
            return d.getShardValueFromshardKey(str);
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public f getWebfastCall(af afVar, com.xunmeng.pinduoduo.net_base.hera.model.c cVar) {
        e c = com.android.efix.d.c(new Object[]{afVar, cVar}, this, f8352a, false, 21085);
        if (c.f1422a) {
            return (f) c.b;
        }
        a d = d();
        if (d != null) {
            return d.getWebfastCall(afVar, cVar);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public OkHttpClient getWebfastClient() {
        e c = com.android.efix.d.c(new Object[0], this, f8352a, false, 21091);
        if (c.f1422a) {
            return (OkHttpClient) c.b;
        }
        a d = d();
        if (d != null) {
            return d.getWebfastClient();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public List<String> lookupIpForHost(String str) throws UnknownHostException {
        e c = com.android.efix.d.c(new Object[]{str}, this, f8352a, false, 21083);
        if (c.f1422a) {
            return (List) c.b;
        }
        a d = d();
        if (d != null) {
            return d.lookupIpForHost(str);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public com.xunmeng.pinduoduo.arch.quickcall.f processResponse(ah ahVar, Type type, QuickCall quickCall) throws NeedReturnException, IOException {
        e c = com.android.efix.d.c(new Object[]{ahVar, type, quickCall}, this, f8352a, false, 21081);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.arch.quickcall.f) c.b;
        }
        a d = d();
        if (d != null) {
            return d.processResponse(ahVar, type, quickCall);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public void qcRequestEnd(String str, com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        a d;
        if (!com.android.efix.d.c(new Object[]{str, dVar}, this, f8352a, false, 21098).f1422a && (d = d()) != null) {
            d.qcRequestEnd(str, dVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public void tryAsynInitPnetOnlyOnce() {
        a d;
        if (!com.android.efix.d.c(new Object[0], this, f8352a, false, 21119).f1422a && (d = d()) != null) {
            d.tryAsynInitPnetOnlyOnce();
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public void wrapAntiToken(af.a aVar, af afVar, boolean z) {
        a d;
        if (!com.android.efix.d.c(new Object[]{aVar, afVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8352a, false, 21110).f1422a && (d = d()) != null) {
            d.wrapAntiToken(aVar, afVar, z);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.quickcall.b.a
    public void wrapSignature(af.a aVar, af afVar) {
        a d;
        if (!com.android.efix.d.c(new Object[]{aVar, afVar}, this, f8352a, false, 21118).f1422a && (d = d()) != null) {
            d.wrapSignature(aVar, afVar);
        }
    }

    private static void i() {
        g = CquickCallBizLogicDelegate.class;
    }

    public c() {
        j();
    }

    static {
        i();
    }

    private void j() {
    }
}
