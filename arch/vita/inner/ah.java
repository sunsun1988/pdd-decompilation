package com.xunmeng.pinduoduo.arch.vita.inner;

import android.app.PddActivityThread;
import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;
import com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl;
import com.xunmeng.pinduoduo.arch.vita.al;
import com.xunmeng.pinduoduo.arch.vita.client.FetchResp;
import com.xunmeng.pinduoduo.arch.vita.client.OfflineIndexComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.client.QueryResp;
import com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.client.UpdateComp;
import com.xunmeng.pinduoduo.arch.vita.client.VitaClient;
import com.xunmeng.pinduoduo.arch.vita.model.CompDownloadInfo;
import com.xunmeng.pinduoduo.arch.vita.model.FetchCompInfo;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ah implements com.xunmeng.pinduoduo.arch.vita.n.v {
    protected final al o;
    protected final com.xunmeng.pinduoduo.arch.vita.i.a p;
    protected final com.xunmeng.pinduoduo.arch.vita.e q;
    protected final com.xunmeng.pinduoduo.arch.vita.fs.e.a r;
    protected final com.xunmeng.pinduoduo.arch.vita.n.a s;
    protected final com.xunmeng.pinduoduo.arch.vita.b t;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(com.xunmeng.pinduoduo.arch.vita.client.c cVar, int i, QueryResp queryResp) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072DN\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), queryResp);
        if (i == 0 && queryResp != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072DX\u0005\u0007%s", "0", queryResp.getHelpMsg());
            a(queryResp.getLatestComponents(), "/api/app/v1/component/query");
            d(cVar, queryResp);
            if (com.xunmeng.pinduoduo.util.ac.a(queryResp.getLatestComponents())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ep", "0");
                this.o.g();
            }
            if (!com.xunmeng.pinduoduo.util.ac.a(queryResp.getAbandonList()) && com.xunmeng.pinduoduo.arch.vita.utils.a.e()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(queryResp.getAbandonList());
                while (V.hasNext()) {
                    final String str = (String) V.next();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ex\u0005\u0007%s", "0", str);
                    com.xunmeng.pinduoduo.arch.vita.fs.a.a.b().execute(new Runnable(str) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.ak

                        /* renamed from: a  reason: collision with root package name */
                        private final String f8520a;

                        @Override // java.lang.Runnable
                        public void run() {
                            com.xunmeng.pinduoduo.arch.vita.k.a().B(this.f8520a, "deleteCompByServer");
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f8520a = str;
                        }
                    });
                }
            }
            if (!com.xunmeng.pinduoduo.util.ac.a(queryResp.getIndices()) && com.xunmeng.pinduoduo.arch.vita.utils.a.d()) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(queryResp.getIndices());
                while (V2.hasNext()) {
                    OfflineIndexComponentInfo offlineIndexComponentInfo = (OfflineIndexComponentInfo) V2.next();
                    if (offlineIndexComponentInfo != null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072EV\u0005\u0007%s\u0005\u0007%s", "0", offlineIndexComponentInfo.getUniqueName(), offlineIndexComponentInfo.getVersion());
                        a.c().e(offlineIndexComponentInfo);
                    }
                }
                return;
            }
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072DW", "0");
    }

    private void a(List<RemoteComponentInfo> list, String str) {
        if (!TextUtils.equals(str, "/api/app/v1/component/query")) {
            return;
        }
        if (!com.xunmeng.pinduoduo.arch.vita.utils.a.q()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Aj", "0");
        } else if (list != null && !list.isEmpty()) {
            String b = this.t.b("component.auto_update_comp_ab", com.pushsdk.a.d);
            if (TextUtils.isEmpty(b)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Av", "0");
                return;
            }
            Map map = (Map) com.xunmeng.pinduoduo.arch.vita.utils.o.c(b, new TypeToken<Map<String, String>>() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.k_2$1
            }.getType());
            if (map != null && !map.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    RemoteComponentInfo remoteComponentInfo = (RemoteComponentInfo) V.next();
                    if (remoteComponentInfo != null) {
                        if (com.aimi.android.common.build.a.m && com.xunmeng.pinduoduo.aop_defensor.l.R("dex.pinduoduo", remoteComponentInfo.type)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072AP\u0005\u0007%s", "0", remoteComponentInfo.uniqueName);
                            V.remove();
                        }
                        if (remoteComponentInfo != null && map.containsKey(remoteComponentInfo.uniqueName) && this.t.a((String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, remoteComponentInfo.uniqueName), false)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072B4\u0005\u0007%s", "0", remoteComponentInfo.uniqueName);
                            V.remove();
                        }
                    }
                }
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072AO", "0");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ak", "0");
        }
    }

    private boolean b(boolean z, int i) {
        boolean z2;
        com.xunmeng.pinduoduo.arch.vita.n.a aVar;
        if (this.q.a()) {
            return true;
        }
        if (i == 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || (aVar = this.s) == null) {
            return false;
        }
        return !aVar.a();
    }

    private void c(IFetcherListener.b bVar, Map<String, FetchCompInfo> map) {
        HashMap hashMap = new HashMap(map);
        ArrayList arrayList = new ArrayList();
        for (String str : hashMap.keySet()) {
            FetchCompInfo fetchCompInfo = (FetchCompInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
            if (fetchCompInfo != null && !fetchCompInfo.isAllowBackgroundDownload()) {
                map.remove(str);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Cb\u0005\u0007%s", "0", str);
                arrayList.add(str);
            }
        }
        ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).Z(false, bVar, (String[]) arrayList.toArray(new String[com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList)]));
    }

    private List<CompDownloadInfo> e(List<UpdateComp> list, List<RemoteComponentInfo> list2, Map<String, FetchCompInfo> map) {
        boolean z;
        boolean z2;
        int i = 1;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ck\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", list, list2, map);
        if (list2 == null) {
            ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).Y(null);
            return null;
        }
        ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(list2));
        HashSet hashSet = new HashSet();
        Map<String, String> b = this.p.b();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
        while (V.hasNext()) {
            RemoteComponentInfo remoteComponentInfo = (RemoteComponentInfo) V.next();
            if (com.xunmeng.pinduoduo.arch.vita.b.a.m().j().contains(remoteComponentInfo.uniqueName)) {
                Object[] objArr = new Object[i];
                objArr[0] = remoteComponentInfo.uniqueName;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072CF\u0005\u0007%s", "0", objArr);
            } else if (remoteComponentInfo.offlineFlag) {
                Object[] objArr2 = new Object[i];
                objArr2[0] = remoteComponentInfo.uniqueName;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072CQ\u0005\u0007%s", "0", objArr2);
                this.o.i(remoteComponentInfo.uniqueName, remoteComponentInfo.dirName, remoteComponentInfo.version, "deleteCompOffline");
            } else {
                if (com.xunmeng.pinduoduo.arch.vita.utils.a.r() && b.containsKey(remoteComponentInfo.uniqueName)) {
                    String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(b, remoteComponentInfo.uniqueName);
                    String a2 = com.xunmeng.pinduoduo.arch.vita.utils.r.a(remoteComponentInfo.privateProperties);
                    if (!TextUtils.isEmpty(a2) && !TextUtils.equals(str, a2)) {
                        Logger.logI("Vita.SoDiff", "remote vVersion is not equals local skip update, " + remoteComponentInfo.uniqueName + " rVVersion:" + a2, "0");
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                String c = o.c(list, remoteComponentInfo.uniqueName);
                if (TextUtils.isEmpty(c)) {
                    c = "0.0.0";
                }
                if (com.xunmeng.pinduoduo.arch.vita.utils.z.h(c, remoteComponentInfo.version)) {
                    Object[] objArr3 = new Object[i];
                    objArr3[0] = remoteComponentInfo.toString();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Dg\u0005\u0007%s", "0", objArr3);
                    hashSet.add(remoteComponentInfo.uniqueName);
                    CompDownloadInfo compDownloadInfo = new CompDownloadInfo(remoteComponentInfo, c);
                    if (map == null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Dh", "0");
                        compDownloadInfo.downloadImmediately = false;
                        compDownloadInfo.downloadPriority = 2;
                    } else {
                        FetchCompInfo fetchCompInfo = (FetchCompInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, remoteComponentInfo.uniqueName);
                        if (fetchCompInfo != null) {
                            compDownloadInfo.downloadImmediately = fetchCompInfo.isDownloadImmediately();
                            compDownloadInfo.downloadPriority = fetchCompInfo.getDownloadPriority();
                        } else {
                            compDownloadInfo.downloadImmediately = false;
                            compDownloadInfo.downloadPriority = 2;
                        }
                    }
                    if (z) {
                        UpdateComp d = o.d(list, remoteComponentInfo.uniqueName);
                        if (d != null && d.flatSoDiff) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Object[] objArr4 = new Object[4];
                        objArr4[0] = remoteComponentInfo.uniqueName;
                        objArr4[i] = Boolean.valueOf(z2);
                        objArr4[2] = Boolean.valueOf(remoteComponentInfo.flatSo);
                        objArr4[3] = Boolean.valueOf(remoteComponentInfo.supportDiff);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Dp\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr4);
                    }
                    arrayList.add(compDownloadInfo);
                } else {
                    com.xunmeng.pinduoduo.arch.vita.b.a.d().n().f(remoteComponentInfo.uniqueName, 35, com.xunmeng.pinduoduo.aop_defensor.h.h("local component version: %s, remote component version: %s", c, remoteComponentInfo.version));
                }
                i = 1;
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 0) {
            ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).Y(hashSet);
            com.xunmeng.pinduoduo.arch.vita.utils.e.c(arrayList);
            VitaDownload.b(arrayList);
            return arrayList;
        }
        ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).Y(null);
        return null;
    }

    private List<UpdateComp> f() {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r.a());
        while (V.hasNext()) {
            arrayList.add(UpdateComp.fromIndexComp((com.xunmeng.pinduoduo.arch.vita.fs.e.b) V.next()));
        }
        return arrayList;
    }

    public ah(al alVar, com.xunmeng.pinduoduo.arch.vita.i.a aVar, com.xunmeng.pinduoduo.arch.vita.e eVar, com.xunmeng.pinduoduo.arch.vita.fs.e.a aVar2, com.xunmeng.pinduoduo.arch.vita.n.a aVar3, com.xunmeng.pinduoduo.arch.vita.b bVar) {
        this.o = alVar;
        this.p = aVar;
        this.q = eVar;
        this.r = aVar2;
        this.s = aVar3;
        this.t = bVar;
    }

    private List<CompDownloadInfo> d(com.xunmeng.pinduoduo.arch.vita.client.c cVar, QueryResp queryResp) {
        if (!com.xunmeng.pinduoduo.util.ac.a(queryResp.getLatestComponents())) {
            return e(cVar.b(), queryResp.getLatestComponents(), null);
        }
        ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).Y(null);
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.v
    public void u() {
        if (com.xunmeng.pinduoduo.arch.vita.utils.z.c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072B5", "0");
            HandlerBuilder.shareHandler(ThreadBiz.BS).post("VitaUpdaterImpl#execute", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.ai

                /* renamed from: a  reason: collision with root package name */
                private final ah f8519a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8519a.u();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8519a = this;
                }
            });
        } else if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) v(null, false, 2).first)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072BB", "0");
        } else {
            final com.xunmeng.pinduoduo.arch.vita.client.c cVar = new com.xunmeng.pinduoduo.arch.vita.client.c();
            List<UpdateComp> f = this.o.f();
            com.xunmeng.pinduoduo.arch.vita.utils.r.b(f, this.p);
            cVar.a(f);
            cVar.c(this.p.b());
            cVar.e(f());
            com.xunmeng.pinduoduo.arch.vita.b.a.q().b(cVar, new VitaClient.a(this, cVar) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.aj
                private final ah b;
                private final com.xunmeng.pinduoduo.arch.vita.client.c c;

                @Override // com.xunmeng.pinduoduo.arch.vita.client.VitaClient.a
                public void a(int i, Object obj) {
                    this.b.x(this.c, i, (QueryResp) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = cVar;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Pair<Boolean, IFetcherListener.b> v(Map<String, FetchCompInfo> map, boolean z, int i) {
        if (!b(z, i)) {
            IFetcherListener.b bVar = new IFetcherListener.b(IFetcherListener.ResultType.APP_BACKGROUND, "AppBackground");
            if (map != null) {
                c(bVar, map);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072BL", "0");
                return Pair.create(true, new IFetcherListener.b(IFetcherListener.ResultType.APP_BACKGROUND, "AppBackground"));
            }
        }
        if (!com.aimi.android.common.util.j.l(PddActivityThread.currentApplication().getApplicationContext())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072BM", "0");
            return Pair.create(true, new IFetcherListener.b(IFetcherListener.ResultType.NO_NETWORK, "NoNetwork"));
        }
        return Pair.create(false, new IFetcherListener.b(IFetcherListener.ResultType.OTHER_EXCEPTION, com.pushsdk.a.d));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<CompDownloadInfo> w(com.xunmeng.pinduoduo.arch.vita.client.b bVar, FetchResp fetchResp, Map<String, FetchCompInfo> map) {
        if (!com.xunmeng.pinduoduo.util.ac.a(fetchResp.getLatestComponents())) {
            return e(bVar.a(), fetchResp.getLatestComponents(), map);
        }
        ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).Y(null);
        return null;
    }
}
