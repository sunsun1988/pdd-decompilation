package com.xunmeng.pinduoduo.vita.adapter.b;

import android.app.Application;
import android.app.PddActivityThread;
import android.os.SystemClock;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.arch.vita.ab;
import com.xunmeng.pinduoduo.arch.vita.client.VitaClient;
import com.xunmeng.pinduoduo.arch.vita.e;
import com.xunmeng.pinduoduo.arch.vita.j;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.arch.vita.utils.y;
import com.xunmeng.pinduoduo.vita.adapter.c.d;
import com.xunmeng.pinduoduo.vita.adapter.c.f;
import com.xunmeng.pinduoduo.vita.adapter.c.g;
import com.xunmeng.pinduoduo.vita.adapter.e.b;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends ab {
    public static com.android.efix.a w;
    private final e x = new d();
    private final b y = new b();

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public Map<String, String> a() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18128);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return c.e(true);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public com.xunmeng.pinduoduo.arch.vita.p.a b(String str, boolean z, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), str2}, this, w, false, 18131);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.arch.vita.p.a) c.b;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.xunmeng.pinduoduo.vita.adapter.d.a aVar = new com.xunmeng.pinduoduo.vita.adapter.d.a(com.xunmeng.pinduoduo.ag.a.d(str, z, "BS"));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075xb\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        return aVar;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public VitaClient.Env e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18109);
        if (c.f1422a) {
            return (VitaClient.Env) c.b;
        }
        boolean e = com.xunmeng.pinduoduo.bridge.a.e();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075wA\u0005\u0007%s", "0", Boolean.valueOf(e));
        if (e) {
            String v = com.xunmeng.pinduoduo.bridge.a.v();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075x9\u0005\u0007%s", "0", v);
            if (com.xunmeng.pinduoduo.vita.patch.b.d.a(v, VitaClient.Env.ONLINE_PROD.value())) {
                return VitaClient.Env.ONLINE_PROD;
            }
            if (com.xunmeng.pinduoduo.vita.patch.b.d.a(v, VitaClient.Env.ONLINE_TEST.value())) {
                return VitaClient.Env.ONLINE_TEST;
            }
            if (com.xunmeng.pinduoduo.vita.patch.b.d.a(v, VitaClient.Env.HTJ_PROD.value())) {
                return VitaClient.Env.HTJ_PROD;
            }
            if (com.xunmeng.pinduoduo.vita.patch.b.d.a(v, VitaClient.Env.HTJ_TEST.value())) {
                return VitaClient.Env.HTJ_TEST;
            }
        }
        return VitaClient.Env.ONLINE_PROD;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public Application f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18113);
        if (c.f1422a) {
            return (Application) c.b;
        }
        return PddActivityThread.currentApplication();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public com.xunmeng.pinduoduo.arch.vita.b h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18116);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.arch.vita.b) c.b;
        }
        return new com.xunmeng.pinduoduo.vita.adapter.c.c();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public k.a i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18118);
        if (c.f1422a) {
            return (k.a) c.b;
        }
        return new com.xunmeng.pinduoduo.vita.adapter.a.b();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public com.xunmeng.pinduoduo.arch.vita.n.a j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18119);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.arch.vita.n.a) c.b;
        }
        if (!com.xunmeng.pinduoduo.vita.patch.b.d.a("true", com.xunmeng.pinduoduo.apollo.a.l().I().e("vita_use_background_low_power_6130", "true")) && !com.aimi.android.common.build.a.f883a) {
            return new g();
        }
        return new com.xunmeng.pinduoduo.vita.adapter.c.a(this.x);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public com.xunmeng.pinduoduo.arch.vita.n.b k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18121);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.arch.vita.n.b) c.b;
        }
        return new f(31457280L);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public j l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18124);
        if (c.f1422a) {
            return (j) c.b;
        }
        return new j() { // from class: com.xunmeng.pinduoduo.vita.adapter.b.a.1
            public static com.android.efix.a c;

            @Override // com.xunmeng.pinduoduo.arch.vita.j
            public int a() {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 18101);
                if (c2.f1422a) {
                    return ((Integer) c2.b).intValue();
                }
                return com.xunmeng.pinduoduo.secure_interface.d.a().q();
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.j
            public byte[] b(byte[] bArr) {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{bArr}, this, c, false, 18105);
                if (c2.f1422a) {
                    return (byte[]) c2.b;
                }
                return com.xunmeng.pinduoduo.secure_interface.d.a().p(bArr);
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public com.xunmeng.pinduoduo.arch.vita.o.a m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18126);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.arch.vita.o.a) c.b;
        }
        return new com.xunmeng.pinduoduo.vita.adapter.a.a();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public String o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18134);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (com.aimi.android.common.build.b.k()) {
            return "/api/app/v1/component/manual/query/titan";
        }
        return "/api/app/v1/component/manual/query";
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public String q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18137);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (y.c()) {
            return "https://cdl.moremorepin.com";
        }
        String b = com.xunmeng.pinduoduo.arch.vita.b.a.h().b("component.vita_cdn_download_host", "https://cdl.pddpic.com");
        if (com.xunmeng.pinduoduo.vita.patch.b.d.b(b)) {
            return "https://cdl.pddpic.com";
        }
        return b;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public void r(k kVar) {
        if (com.android.efix.d.c(new Object[]{kVar}, this, w, false, 18140).f1422a) {
            return;
        }
        this.y.j(kVar);
        new com.xunmeng.pinduoduo.vita.adapter.e.e().a();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18146);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.aimi.android.common.build.b.v();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18149);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("vita_open_change_comp_root_dir", true);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public boolean v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 18150);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("vita_open_gc_in_new_root_dir", true);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public boolean d() {
        return com.aimi.android.common.build.a.f883a;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ab, com.xunmeng.pinduoduo.arch.vita.h
    public e g() {
        return this.x;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public long n() {
        return com.aimi.android.common.build.b.b;
    }
}
