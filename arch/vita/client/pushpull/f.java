package com.xunmeng.pinduoduo.arch.vita.client.pushpull;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.vita.client.FetchResp;
import com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.client.UpdateComp;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.v;
import com.xunmeng.pinduoduo.arch.vita.utils.y;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.util.ac;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;
import xmg.mobilebase.a.a.c.a;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8447a;

    public static void b(final com.xunmeng.pinduoduo.arch.vita.client.b bVar, final com.xunmeng.pinduoduo.arch.vita.e.a<FetchResp> aVar) {
        if (com.android.efix.d.c(new Object[]{bVar, aVar}, null, f8447a, true, 4321).f1422a) {
            return;
        }
        String b = y.b();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072th\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(bVar)), bVar, b);
        final FetchResp fetchResp = new FetchResp();
        fetchResp.setV3Fetch(true);
        if (ac.a(bVar.a())) {
            aVar.a(-4, fetchResp);
            return;
        }
        HttpUrl y = HttpUrl.y(com.xunmeng.pinduoduo.arch.vita.b.a.b().p() + "/api/one-gateway-client/zone/v1/component/fetch");
        if (y == null) {
            aVar.a(-1, fetchResp);
        } else {
            QuickCall.n(y.toString()).p(com.xunmeng.pinduoduo.arch.vita.b.a.b().a()).E(false).u(a.C0968a.a().b("components", d(bVar.a())).b("env", b).b("security_level", Integer.valueOf(com.xunmeng.pinduoduo.arch.vita.b.a.s().b())).c()).L().w(new QuickCall.b<V3FetchResp>() { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.f.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8448a;

                @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
                public void onFailure(IOException iOException) {
                    if (com.android.efix.d.c(new Object[]{iOException}, this, f8448a, false, 4318).f1422a) {
                        return;
                    }
                    Logger.e("Vita.CompV3Fetcher", "fetch, req hash: " + com.xunmeng.pinduoduo.aop_defensor.l.q(com.xunmeng.pinduoduo.arch.vita.client.b.this) + " error!", iOException);
                    aVar.a(-3, fetchResp);
                }

                @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
                public void onResponse(com.xunmeng.pinduoduo.arch.quickcall.f<V3FetchResp> fVar) {
                    if (com.android.efix.d.c(new Object[]{fVar}, this, f8448a, false, 4309).f1422a) {
                        return;
                    }
                    if (fVar != null && fVar.c()) {
                        V3FetchResp h = fVar.h();
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tE\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(com.xunmeng.pinduoduo.arch.vita.client.b.this)), h);
                        if (h == null) {
                            aVar.a(-2, fetchResp);
                            return;
                        }
                        fetchResp.setLatestComponents(f.c(com.xunmeng.pinduoduo.arch.vita.client.b.this, h));
                        aVar.a(0, fetchResp);
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072tD\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(com.xunmeng.pinduoduo.arch.vita.client.b.this)));
                    aVar.a(-3, fetchResp);
                }
            });
        }
    }

    public static List<RemoteComponentInfo> c(com.xunmeng.pinduoduo.arch.vita.client.b bVar, V3FetchResp v3FetchResp) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, v3FetchResp}, null, f8447a, true, 4334);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<V3RemoteComponentInfo> latest = v3FetchResp.getLatest();
        if (latest != null && !latest.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(latest);
            while (V.hasNext()) {
                V3RemoteComponentInfo v3RemoteComponentInfo = (V3RemoteComponentInfo) V.next();
                if (v3RemoteComponentInfo != null) {
                    v3RemoteComponentInfo.isV3Comp = true;
                    if (v3RemoteComponentInfo.isNeedAssembleUrl()) {
                        v3RemoteComponentInfo.assembleV3Info();
                    }
                    if (e(bVar, v3RemoteComponentInfo)) {
                        arrayList2.add(RemoteComponentInfo.toLocalComponentInfo(v3RemoteComponentInfo));
                    } else {
                        arrayList.add(v3RemoteComponentInfo);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072tJ\u0005\u0007%s", "0", JSONFormatUtils.toJson(arrayList2));
                com.xunmeng.pinduoduo.arch.vita.b.a.d().g().h(arrayList2);
            }
        }
        return arrayList;
    }

    private static List<V3FetchRequestComp> d(List<UpdateComp> list) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f8447a, true, 4328);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        if (ac.a(list)) {
            return arrayList;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            UpdateComp updateComp = (UpdateComp) V.next();
            if (updateComp != null) {
                LocalComponentInfo b = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(updateComp.name);
                if (b != null) {
                    str = b.basicInfoMd5;
                } else {
                    str = null;
                }
                arrayList.add(new V3FetchRequestComp(updateComp.name, str, updateComp.buildNumber, updateComp.currentVersion));
            }
        }
        return arrayList;
    }

    private static boolean e(com.xunmeng.pinduoduo.arch.vita.client.b bVar, V3RemoteComponentInfo v3RemoteComponentInfo) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, v3RemoteComponentInfo}, null, f8447a, true, 4339);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<UpdateComp> a2 = bVar.a();
        if (ac.a(a2)) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a2);
        while (V.hasNext()) {
            UpdateComp updateComp = (UpdateComp) V.next();
            if (com.xunmeng.pinduoduo.vita.patch.b.d.a(updateComp.name, v3RemoteComponentInfo.uniqueName) && v.c(updateComp.currentVersion, v3RemoteComponentInfo.version)) {
                return true;
            }
        }
        return false;
    }
}
