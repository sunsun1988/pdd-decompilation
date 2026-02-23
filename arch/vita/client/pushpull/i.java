package com.xunmeng.pinduoduo.arch.vita.client.pushpull;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import cc.suitalk.ipcinvoker.IPCTask;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.client.FetchResp;
import com.xunmeng.pinduoduo.arch.vita.client.OfflineIndexComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.client.QueryResp;
import com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.client.VitaClient;
import com.xunmeng.pinduoduo.arch.vita.client.pushpull.a.c_2;
import com.xunmeng.pinduoduo.arch.vita.client.pushpull.a.d_2;
import com.xunmeng.pinduoduo.arch.vita.client.pushpull.a.e_2;
import com.xunmeng.pinduoduo.arch.vita.client.pushpull.a.f_2;
import com.xunmeng.pinduoduo.arch.vita.client.pushpull.cdn.a;
import com.xunmeng.pinduoduo.arch.vita.utils.V3CompUtils;
import com.xunmeng.pinduoduo.arch.vita.utils.v;
import com.xunmeng.pinduoduo.arch.vita.utils.w;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i implements VitaClient {
    public static com.android.efix.a c;
    private static final String l = PddActivityThread.currentPackageName() + ":titan";
    public final List<VitaClient.a<FetchResp>> d = new ArrayList();
    public final List<VitaClient.a<QueryResp>> e = new ArrayList();
    private boolean m = false;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.vita.client.pushpull.i$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072tS\u0005\u0007%s", "0", componentName);
        }

        AnonymousClass1() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072u9\u0005\u0007%s", "0", componentName);
            synchronized (i.this.d) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(i.this.d);
                while (V.hasNext()) {
                    ((VitaClient.a) V.next()).a(-2, null);
                    V.remove();
                }
            }
            synchronized (i.this.e) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(i.this.e);
                while (V2.hasNext()) {
                    ((VitaClient.a) V2.next()).a(-2, null);
                    V2.remove();
                }
            }
            if (w.h()) {
                HandlerBuilder.shareHandler(ThreadBiz.BS).post("PushPullVitaClient#refreshInSubThread", p.f8452a);
            } else {
                MetaInfoDataCenter.b().c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(List list, QueryResp queryResp, VitaClient.a aVar, int i, List list2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ut\u0005\u0007%s", "0", Integer.valueOf(i));
        QueryResp queryResp2 = new QueryResp();
        queryResp2.setIndices(list);
        queryResp2.setAbandonList(queryResp.getAbandonList());
        queryResp2.setLatestComponents(list2);
        queryResp2.setHelpMsg("update from local meta info");
        aVar.a(0, queryResp2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(VitaClient.a aVar, int i, List list) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ut\u0005\u0007%s", "0", Integer.valueOf(i));
        FetchResp fetchResp = new FetchResp();
        fetchResp.setLatestComponents(list);
        fetchResp.setDelayTime(1000);
        fetchResp.setHelpMsg("update from local meta info");
        aVar.a(0, fetchResp);
    }

    private synchronized void n() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 4343).f1422a) {
            return;
        }
        if (this.m) {
            return;
        }
        cc.suitalk.ipcinvoker.f.i(l, new AnonymousClass1());
        this.m = true;
    }

    private void o(com.xunmeng.pinduoduo.arch.vita.client.b bVar, FetchResp fetchResp, final VitaClient.a<FetchResp> aVar) {
        if (com.android.efix.d.c(new Object[]{bVar, fetchResp, aVar}, this, c, false, 4354).f1422a) {
            return;
        }
        if (fetchResp == null) {
            aVar.a(-2, null);
        } else if (fetchResp.isV3Fetch()) {
            fetchResp.setDelayTime(1000);
            fetchResp.setHelpMsg("update from v3 fetch");
            aVar.a(0, fetchResp);
        } else {
            List<RemoteComponentInfo> latestComponents = fetchResp.getLatestComponents();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(latestComponents);
            while (V.hasNext()) {
                ((RemoteComponentInfo) V.next()).assembleV3Info();
            }
            com.xunmeng.pinduoduo.arch.vita.client.pushpull.cdn.a.a(latestComponents, false, new a.InterfaceC0469a(aVar) { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.n
                private final VitaClient.a b;

                @Override // com.xunmeng.pinduoduo.arch.vita.client.pushpull.cdn.a.InterfaceC0469a
                public void a(int i, List list) {
                    i.g(this.b, i, list);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = aVar;
                }
            });
        }
    }

    private void p(com.xunmeng.pinduoduo.arch.vita.client.c cVar, final QueryResp queryResp, final VitaClient.a<QueryResp> aVar) {
        if (com.android.efix.d.c(new Object[]{cVar, queryResp, aVar}, this, c, false, 4357).f1422a) {
            return;
        }
        List<RemoteComponentInfo> latestComponents = queryResp.getLatestComponents();
        final ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(latestComponents);
        while (V.hasNext()) {
            RemoteComponentInfo remoteComponentInfo = (RemoteComponentInfo) V.next();
            if (!V3CompUtils.a(remoteComponentInfo.uniqueName)) {
                V.remove();
            } else {
                remoteComponentInfo.assembleV3Info();
                com.xunmeng.pinduoduo.arch.vita.fs.e.b b = com.xunmeng.pinduoduo.arch.vita.b.a.d().a().b(remoteComponentInfo.uniqueName);
                if (b != null) {
                    if (remoteComponentInfo.releaseStatus == 2 && v.d(remoteComponentInfo.version, b.e())) {
                        arrayList.add(OfflineIndexComponentInfo.fromV3RemoteComp(remoteComponentInfo));
                    }
                    V.remove();
                }
            }
        }
        com.xunmeng.pinduoduo.arch.vita.client.pushpull.cdn.a.a(latestComponents, true, new a.InterfaceC0469a(arrayList, queryResp, aVar) { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.o
            private final List b;
            private final QueryResp c;
            private final VitaClient.a d;

            @Override // com.xunmeng.pinduoduo.arch.vita.client.pushpull.cdn.a.InterfaceC0469a
            public void a(int i, List list) {
                i.f(this.b, this.c, this.d, i, list);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = arrayList;
                this.c = queryResp;
                this.d = aVar;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.client.VitaClient
    public void a(final com.xunmeng.pinduoduo.arch.vita.client.b bVar, final VitaClient.a<FetchResp> aVar) {
        if (com.android.efix.d.c(new Object[]{bVar, aVar}, this, c, false, 4347).f1422a) {
            return;
        }
        n();
        if (!com.xunmeng.pinduoduo.arch.vita.utils.t.b()) {
            Application application = PddActivityThread.getApplication();
            String str = l;
            if (com.aimi.android.common.util.n.d(application, str)) {
                synchronized (this.d) {
                    this.d.add(aVar);
                }
                IPCTask.h(str).i(500L).k(com.xunmeng.pinduoduo.arch.vita.client.pushpull.a.a.class).d(new d_2()).e(new c_2(bVar)).c(false, new cc.suitalk.ipcinvoker.c(this, aVar, bVar) { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.j

                    /* renamed from: a  reason: collision with root package name */
                    private final i f8450a;
                    private final VitaClient.a b;
                    private final com.xunmeng.pinduoduo.arch.vita.client.b c;

                    @Override // cc.suitalk.ipcinvoker.c
                    public void i(Object obj) {
                        this.f8450a.k(this.b, this.c, (d_2) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8450a = this;
                        this.b = aVar;
                        this.c = bVar;
                    }
                }).f();
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tT", "0");
        MetaInfoDataCenter.b().e(bVar, new com.xunmeng.pinduoduo.arch.vita.e.a(this, bVar, aVar) { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.k
            private final i b;
            private final com.xunmeng.pinduoduo.arch.vita.client.b c;
            private final VitaClient.a d;

            @Override // com.xunmeng.pinduoduo.arch.vita.e.a
            public void a(int i, Object obj) {
                this.b.j(this.c, this.d, i, (FetchResp) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = bVar;
                this.d = aVar;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.client.VitaClient
    public void b(final com.xunmeng.pinduoduo.arch.vita.client.c cVar, final VitaClient.a<QueryResp> aVar) {
        if (com.android.efix.d.c(new Object[]{cVar, aVar}, this, c, false, 4350).f1422a) {
            return;
        }
        n();
        if (!com.xunmeng.pinduoduo.arch.vita.utils.t.b()) {
            Application application = PddActivityThread.getApplication();
            String str = l;
            if (com.aimi.android.common.util.n.d(application, str)) {
                synchronized (this.e) {
                    this.e.add(aVar);
                }
                IPCTask.h(str).i(500L).k(com.xunmeng.pinduoduo.arch.vita.client.pushpull.a.c.class).e(new e_2(cVar)).d(new f_2()).c(false, new cc.suitalk.ipcinvoker.c(this, aVar, cVar) { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.l

                    /* renamed from: a  reason: collision with root package name */
                    private final i f8451a;
                    private final VitaClient.a b;
                    private final com.xunmeng.pinduoduo.arch.vita.client.c c;

                    @Override // cc.suitalk.ipcinvoker.c
                    public void i(Object obj) {
                        this.f8451a.i(this.b, this.c, (f_2) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8451a = this;
                        this.b = aVar;
                        this.c = cVar;
                    }
                }).f();
                return;
            }
        }
        if (com.xunmeng.pinduoduo.arch.vita.utils.t.b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072tT", "0");
            MetaInfoDataCenter.b().d(cVar, new com.xunmeng.pinduoduo.arch.vita.e.a(this, cVar, aVar) { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.m
                private final i b;
                private final com.xunmeng.pinduoduo.arch.vita.client.c c;
                private final VitaClient.a d;

                @Override // com.xunmeng.pinduoduo.arch.vita.e.a
                public void a(int i, Object obj) {
                    this.b.h(this.c, this.d, i, (QueryResp) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = cVar;
                    this.d = aVar;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(VitaClient.a aVar, com.xunmeng.pinduoduo.arch.vita.client.c cVar, f_2 f_2Var) {
        synchronized (this.e) {
            this.e.remove(aVar);
        }
        if (f_2Var == null) {
            f_2Var = new f_2();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072uF\u0005\u0007%s", "0", Integer.valueOf(f_2Var.b));
        p(cVar, f_2Var.d(), aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(VitaClient.a aVar, com.xunmeng.pinduoduo.arch.vita.client.b bVar, d_2 d_2Var) {
        synchronized (this.d) {
            this.d.remove(aVar);
        }
        if (d_2Var == null) {
            d_2Var = new d_2();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072v1\u0005\u0007%s", "0", Integer.valueOf(d_2Var.b));
        o(bVar, d_2Var.c(), aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(com.xunmeng.pinduoduo.arch.vita.client.c cVar, VitaClient.a aVar, int i, QueryResp queryResp) {
        p(cVar, queryResp, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(com.xunmeng.pinduoduo.arch.vita.client.b bVar, VitaClient.a aVar, int i, FetchResp fetchResp) {
        o(bVar, fetchResp, aVar);
    }
}
