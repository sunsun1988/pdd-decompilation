package com.xunmeng.pinduoduo.arch.vita.client.pushpull;

import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.vita.client.FetchResp;
import com.xunmeng.pinduoduo.arch.vita.client.QueryResp;
import com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.client.UpdateComp;
import com.xunmeng.pinduoduo.arch.vita.utils.v;
import com.xunmeng.pinduoduo.arch.vita.utils.w;
import com.xunmeng.pinduoduo.arch.vita.utils.y;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.titan_annotations.TitanHandler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;
import xmg.mobilebase.a.a.c.a;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class MetaInfoDataCenter {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8433a;
    private static volatile MetaInfoDataCenter p;
    private volatile boolean m = false;
    private final List<android.support.v4.util.c<Integer>> o = Collections.synchronizedList(new ArrayList());
    private e n = new e();
    private final com.xunmeng.pinduoduo.arch.vita.i.a q = com.xunmeng.pinduoduo.arch.vita.b.a.d().i();

    /* compiled from: Pdd */
    @TitanHandler(biztypes = {10125}, pushMsgReceiveProc = {}, pushProcBackUp = true)
    /* loaded from: classes.dex */
    public static class VitaPullPushTitanPushHandler implements com.xunmeng.basiccomponent.titan.push.b {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8435a;

        @Override // com.xunmeng.basiccomponent.titan.push.b
        public boolean handleMessage(TitanPushMessage titanPushMessage) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{titanPushMessage}, this, f8435a, false, 4257);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if (titanPushMessage == null || titanPushMessage.bizType != 10125) {
                return false;
            }
            if (w.j() || w.i()) {
                com.xunmeng.pinduoduo.arch.vita.k.a();
                PushResp pushResp = (PushResp) JSONFormatUtils.fromJson(titanPushMessage.msgBody, PushResp.class);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072ta", "0");
                if (pushResp != null && com.xunmeng.pinduoduo.vita.patch.b.d.a(pushResp.getEnv(), y.a())) {
                    MetaInfoDataCenter.b().h(pushResp);
                }
            }
            return true;
        }
    }

    public static MetaInfoDataCenter b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8433a, true, 4284);
        if (c.f1422a) {
            return (MetaInfoDataCenter) c.b;
        }
        if (p == null) {
            synchronized (MetaInfoDataCenter.class) {
                if (p == null) {
                    p = new MetaInfoDataCenter();
                }
            }
        }
        return p;
    }

    private List<RemoteComponentInfo> r(List<UpdateComp> list, List<RemoteComponentInfo> list2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, list2}, this, f8433a, false, 4307);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
        while (V.hasNext()) {
            RemoteComponentInfo remoteComponentInfo = (RemoteComponentInfo) V.next();
            if (!com.xunmeng.pinduoduo.vita.patch.b.d.a(remoteComponentInfo.version, "0.0.0") && !com.xunmeng.pinduoduo.vita.patch.b.d.a(remoteComponentInfo.buildNumber, "0")) {
                arrayList.add(remoteComponentInfo);
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (true) {
                    if (V2.hasNext()) {
                        UpdateComp updateComp = (UpdateComp) V2.next();
                        if (com.xunmeng.pinduoduo.vita.patch.b.d.a(updateComp.name, remoteComponentInfo.uniqueName) && v.c(updateComp.currentVersion, remoteComponentInfo.version)) {
                            arrayList.remove(remoteComponentInfo);
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private List<String> s(List<UpdateComp> list, List<String> list2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, list2}, this, f8433a, false, 4315);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
        while (V.hasNext()) {
            String str = (String) V.next();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (true) {
                if (!V2.hasNext()) {
                    break;
                } else if (com.xunmeng.pinduoduo.vita.patch.b.d.a(((UpdateComp) V2.next()).name, str)) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return arrayList;
    }

    private List<RemoteComponentInfo> t(List<V3RespCompInfo> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f8433a, false, 4319);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            V3RespCompInfo v3RespCompInfo = (V3RespCompInfo) V.next();
            V3RemoteComponentInfo buildGrayCompInfo = v3RespCompInfo.buildGrayCompInfo();
            V3RemoteComponentInfo buildReleaseCompInfo = v3RespCompInfo.buildReleaseCompInfo();
            if (buildGrayCompInfo != null) {
                arrayList.add(buildGrayCompInfo);
            }
            if (buildReleaseCompInfo != null) {
                arrayList.add(buildReleaseCompInfo);
            }
        }
        return arrayList;
    }

    private boolean u(h hVar) {
        boolean z;
        boolean z2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{hVar}, this, f8433a, false, 4323);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (hVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072tI", "0");
            return false;
        }
        long f = hVar.f();
        if (System.currentTimeMillis() - hVar.e() <= 86400000) {
            z = true;
        } else {
            z = false;
        }
        if (f != 0 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072tN\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(f), Boolean.valueOf(z));
        }
        return z2;
    }

    private synchronized void v(android.support.v4.util.c<Integer> cVar) {
        if (com.android.efix.d.c(new Object[]{cVar}, this, f8433a, false, 4341).f1422a) {
            return;
        }
        this.o.add(cVar);
        if (this.m) {
            return;
        }
        this.m = true;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072uP", "0");
        HttpUrl w = w();
        if (w == null) {
            g(-1, null);
        } else {
            QuickCall.n(w.toString()).p(com.xunmeng.pinduoduo.arch.vita.b.a.b().a()).E(false).u(a.C0968a.a().b("security_level", Integer.valueOf(com.xunmeng.pinduoduo.arch.vita.b.a.s().b())).b("security_version", com.xunmeng.pinduoduo.arch.vita.b.a.s().a()).b("virtual_versions", this.q.b()).b("flat_so", false).b("components", b().f()).b("env", y.b()).b("accept_diff_types", com.xunmeng.pinduoduo.vita.patch.b.c.f()).c()).L().w(new QuickCall.b<PullResp>() { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.MetaInfoDataCenter.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8434a;

                @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
                public void onFailure(IOException iOException) {
                    if (com.android.efix.d.c(new Object[]{iOException}, this, f8434a, false, 4264).f1422a) {
                        return;
                    }
                    MetaInfoDataCenter.this.g(-3, null);
                }

                @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
                public void onResponse(com.xunmeng.pinduoduo.arch.quickcall.f<PullResp> fVar) {
                    if (com.android.efix.d.c(new Object[]{fVar}, this, f8434a, false, 4258).f1422a) {
                        return;
                    }
                    if (fVar != null && fVar.c()) {
                        PullResp h = fVar.h();
                        if (h == null) {
                            MetaInfoDataCenter.this.g(-2, null);
                            return;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tc\u0005\u0007%s", "0", h.getHelpMsg());
                        MetaInfoDataCenter.this.g(0, h);
                        return;
                    }
                    MetaInfoDataCenter.this.g(-3, null);
                }
            });
        }
    }

    private HttpUrl w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8433a, false, 4345);
        if (c.f1422a) {
            return (HttpUrl) c.b;
        }
        return HttpUrl.y(com.xunmeng.pinduoduo.arch.vita.b.a.b().p() + "/api/one-gateway-client/zone/v1/component/pull");
    }

    public synchronized void c() {
        if (com.android.efix.d.c(new Object[0], this, f8433a, false, 4287).f1422a) {
            return;
        }
        this.n = new e();
    }

    public synchronized void d(final com.xunmeng.pinduoduo.arch.vita.client.c cVar, final com.xunmeng.pinduoduo.arch.vita.e.a<QueryResp> aVar) {
        if (com.android.efix.d.c(new Object[]{cVar, aVar}, this, f8433a, false, 4290).f1422a) {
            return;
        }
        h e = this.n.e();
        if (u(e)) {
            com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.b.a(cVar.b(), true, e.b());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sM", "0");
            QueryResp queryResp = new QueryResp();
            queryResp.setLatestComponents(r(cVar.b(), t(e.b())));
            queryResp.setAbandonList(s(cVar.b(), e.a()));
            aVar.a(0, queryResp);
            return;
        }
        com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.c.a();
        v(new android.support.v4.util.c(this, cVar, aVar) { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.a

            /* renamed from: a  reason: collision with root package name */
            private final MetaInfoDataCenter f8437a;
            private final com.xunmeng.pinduoduo.arch.vita.client.c b;
            private final com.xunmeng.pinduoduo.arch.vita.e.a c;

            @Override // android.support.v4.util.c
            public void accept(Object obj) {
                this.f8437a.l(this.b, this.c, (Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8437a = this;
                this.b = cVar;
                this.c = aVar;
            }
        });
    }

    public synchronized void e(final com.xunmeng.pinduoduo.arch.vita.client.b bVar, final com.xunmeng.pinduoduo.arch.vita.e.a<FetchResp> aVar) {
        if (com.android.efix.d.c(new Object[]{bVar, aVar}, this, f8433a, false, 4294).f1422a) {
            return;
        }
        h e = this.n.e();
        final List<UpdateComp> a2 = bVar.a();
        if (u(e)) {
            List<V3RespCompInfo> c = e.c(a2);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(c) == com.xunmeng.pinduoduo.aop_defensor.l.u(a2)) {
                com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.b.a(a2, false, c);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072sM", "0");
                FetchResp fetchResp = new FetchResp();
                fetchResp.setLatestComponents(r(bVar.a(), t(c)));
                aVar.a(0, fetchResp);
                return;
            }
            com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.c.c();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072te", "0");
        } else {
            com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.c.a();
        }
        if (AbTest.isTrue("vita_v3_fetch_enable_6980", false)) {
            f.b(bVar, aVar);
        } else {
            v(new android.support.v4.util.c(this, bVar, a2, aVar) { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.b

                /* renamed from: a  reason: collision with root package name */
                private final MetaInfoDataCenter f8440a;
                private final com.xunmeng.pinduoduo.arch.vita.client.b b;
                private final List c;
                private final com.xunmeng.pinduoduo.arch.vita.e.a d;

                @Override // android.support.v4.util.c
                public void accept(Object obj) {
                    this.f8440a.k(this.b, this.c, this.d, (Integer) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8440a = this;
                    this.b = bVar;
                    this.c = a2;
                    this.d = aVar;
                }
            });
        }
    }

    public synchronized List<V3RequestCompInfo> f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8433a, false, 4298);
        if (c.f1422a) {
            return (List) c.b;
        }
        List<V3RequestCompInfo> arrayList = new ArrayList<>();
        h e = this.n.e();
        if (e != null) {
            arrayList = V3RequestCompInfo.fromV3CompInfo(e.d());
        }
        return arrayList;
    }

    public synchronized void g(int i, PullResp pullResp) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), pullResp}, this, f8433a, false, 4302).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ti\u0005\u0007%s", "0", Integer.valueOf(i));
        if (pullResp != null) {
            this.n.c(pullResp);
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.o);
        while (V.hasNext()) {
            ((android.support.v4.util.c) V.next()).accept(Integer.valueOf(i));
        }
        this.o.clear();
        this.m = false;
    }

    public synchronized void h(PushResp pushResp) {
        if (com.android.efix.d.c(new Object[]{pushResp}, this, f8433a, false, 4336).f1422a) {
            return;
        }
        h e = this.n.e();
        if (e == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ue", "0");
            v(c.f8443a);
            return;
        }
        long f = e.f();
        long userSeq = pushResp.getUserSeq();
        long j = 1 + f;
        if (j == userSeq) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ui", "0");
            this.n.d(pushResp);
        } else if (j < userSeq) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072uj\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(f), Long.valueOf(userSeq));
            com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.c.b();
            com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.e.c(f, userSeq);
            v(d.f8445a);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072uO\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(f), Long.valueOf(userSeq));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(com.xunmeng.pinduoduo.arch.vita.client.b bVar, List list, com.xunmeng.pinduoduo.arch.vita.e.a aVar, Integer num) {
        FetchResp fetchResp = new FetchResp();
        h e = this.n.e();
        if (e != null) {
            com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.b.a(bVar.a(), false, e.c(list));
            fetchResp.setLatestComponents(r(bVar.a(), t(e.c(list))));
            aVar.a(0, fetchResp);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072vs", "0");
        aVar.a(-3, fetchResp);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(com.xunmeng.pinduoduo.arch.vita.client.c cVar, com.xunmeng.pinduoduo.arch.vita.e.a aVar, Integer num) {
        QueryResp queryResp = new QueryResp();
        h e = this.n.e();
        if (e != null) {
            com.xunmeng.pinduoduo.arch.vita.client.pushpull.b.b.a(cVar.b(), true, e.b());
            queryResp.setLatestComponents(r(cVar.b(), t(e.b())));
            r(cVar.b(), queryResp.getLatestComponents());
            queryResp.setAbandonList(s(cVar.b(), e.a()));
            aVar.a(0, queryResp);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072vx", "0");
        aVar.a(-3, queryResp);
    }

    private MetaInfoDataCenter() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(Integer num) {
    }
}
