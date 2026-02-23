package com.xunmeng.pinduoduo.arch.vita.client;

import android.app.PddActivityThread;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.quickcall.f;
import com.xunmeng.pinduoduo.arch.vita.client.VitaClient;
import com.xunmeng.pinduoduo.util.ac;
import java.io.IOException;
import java.util.List;
import okhttp3.HttpUrl;
import xmg.mobilebase.a.a.c.a;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements VitaClient {
    private final String c = String.valueOf((int) PddActivityThread.currentApplication().getApplicationContext().getResources().getDisplayMetrics().density);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.vita.client.a$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8432a;

        static {
            int[] iArr = new int[VitaClient.Env.values().length];
            f8432a = iArr;
            try {
                iArr[VitaClient.Env.ONLINE_TEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8432a[VitaClient.Env.HTJ_TEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private boolean d() {
        String c = com.xunmeng.pinduoduo.arch.vita.b.a.h().c("ab_dynamic_so_enable_flat_so_6760", "true");
        Logger.logI("Pdd.DynamicSOTask", "enableFlatSo=" + c, "0");
        return l.S("true", c);
    }

    private HttpUrl e(String str) {
        String p = com.xunmeng.pinduoduo.arch.vita.b.a.b().p();
        return HttpUrl.y(p + str);
    }

    private boolean f() {
        int b = l.b(AnonymousClass3.f8432a, com.xunmeng.pinduoduo.arch.vita.b.a.b().e().ordinal());
        if (b == 1 || b == 2) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.client.VitaClient
    public void a(final b bVar, final VitaClient.a<FetchResp> aVar) {
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072sZ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(l.q(bVar)), bVar, com.xunmeng.pinduoduo.arch.vita.b.a.b().e().value());
        if (ac.a(bVar.a())) {
            aVar.a(-4, null);
            return;
        }
        HttpUrl e = e(com.xunmeng.pinduoduo.arch.vita.b.a.b().o());
        if (e == null) {
            aVar.a(-1, null);
            return;
        }
        a.b b = a.C0968a.a().b("components", bVar.a()).b("virtual_versions", bVar.d()).b("support_formats", com.xunmeng.pinduoduo.arch.vita.b.a.v().a()).b("density", this.c);
        if (f()) {
            str = "test";
        } else {
            str = "prod";
        }
        a.b b2 = b.b("env", str).b("support_security_level", Integer.valueOf(com.xunmeng.pinduoduo.arch.vita.b.a.s().b())).b("flat_so", Boolean.valueOf(d())).b("security_version", com.xunmeng.pinduoduo.arch.vita.b.a.s().a());
        if (com.xunmeng.pinduoduo.arch.vita.b.a.h().a("support_zip_diff_switch", false)) {
            b2.b("accept_diff_types", com.xunmeng.pinduoduo.vita.patch.b.c.f());
        }
        QuickCall.n(e.toString()).p(com.xunmeng.pinduoduo.arch.vita.b.a.b().a()).E(false).u(b2.c()).L().w(new QuickCall.b<FetchResp>() { // from class: com.xunmeng.pinduoduo.arch.vita.client.a.1
            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(f<FetchResp> fVar) {
                if (fVar != null && fVar.c()) {
                    FetchResp h = fVar.h();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072sS\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(l.q(bVar)), h);
                    if (h == null) {
                        aVar.a(-2, null);
                        return;
                    } else {
                        aVar.a(0, h);
                        return;
                    }
                }
                aVar.a(-3, null);
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(IOException iOException) {
                aVar.a(-3, null);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.client.VitaClient
    public void b(final c cVar, final VitaClient.a<QueryResp> aVar) {
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072t5\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(l.q(cVar)), cVar, com.xunmeng.pinduoduo.arch.vita.b.a.b().e().value());
        HttpUrl e = e("/api/app/v1/component/query");
        List<UpdateComp> list = null;
        if (e == null) {
            aVar.a(-1, null);
            return;
        }
        a.b b = a.C0968a.a().b("components", cVar.b()).b("virtual_versions", cVar.d());
        if (!ac.a(cVar.f())) {
            list = cVar.f();
        }
        a.b b2 = b.b("indices", list).b("support_formats", com.xunmeng.pinduoduo.arch.vita.b.a.v().a()).b("density", this.c);
        if (f()) {
            str = "test";
        } else {
            str = "prod";
        }
        a.b b3 = b2.b("env", str).b("support_security_level", Integer.valueOf(com.xunmeng.pinduoduo.arch.vita.b.a.s().b())).b("flat_so", Boolean.valueOf(d())).b("security_version", com.xunmeng.pinduoduo.arch.vita.b.a.s().a());
        if (com.xunmeng.pinduoduo.arch.vita.b.a.h().a("support_zip_diff_switch", false)) {
            b3.b("accept_diff_types", com.xunmeng.pinduoduo.vita.patch.b.c.f());
        }
        QuickCall.n(e.toString()).p(com.xunmeng.pinduoduo.arch.vita.b.a.b().a()).E(false).u(b3.c()).L().w(new QuickCall.b<QueryResp>() { // from class: com.xunmeng.pinduoduo.arch.vita.client.a.2
            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(f<QueryResp> fVar) {
                if (fVar != null && fVar.c()) {
                    QueryResp h = fVar.h();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072sP\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(l.q(cVar)), h);
                    if (h == null) {
                        aVar.a(-2, null);
                        return;
                    } else {
                        aVar.a(0, h);
                        return;
                    }
                }
                aVar.a(-3, null);
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(IOException iOException) {
                aVar.a(-3, null);
            }
        });
    }
}
