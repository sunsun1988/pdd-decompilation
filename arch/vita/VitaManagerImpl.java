package com.xunmeng.pinduoduo.arch.vita;

import android.app.PddActivityThread;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;
import com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl;
import com.xunmeng.pinduoduo.arch.vita.ac;
import com.xunmeng.pinduoduo.arch.vita.constants.VitaConstants;
import com.xunmeng.pinduoduo.arch.vita.d;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.arch.vita.inner.VitaDownload;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.arch.vita.model.CompDailyUsageStatisticsInfo;
import com.xunmeng.pinduoduo.arch.vita.model.ComponentData;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.p.b;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class VitaManagerImpl extends k {
    public int T;
    public volatile boolean U;
    private final al aA;
    private final List<b> aB;
    private final List<k.b> aC;
    private final List<k.c> aD;
    private long aw;
    private final PddHandler ax;
    private long ay;
    private final Set<String> az;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a implements PddHandler.b {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<VitaManagerImpl> f8420a;

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            VitaManagerImpl vitaManagerImpl;
            boolean z;
            boolean z2 = true;
            if (message.what == 1 && (vitaManagerImpl = this.f8420a.get()) != null) {
                if (message.arg1 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (message.arg2 != 1) {
                    z2 = false;
                }
                vitaManagerImpl.ad(z, z2);
            }
        }

        private a(VitaManagerImpl vitaManagerImpl) {
            this.f8420a = new WeakReference<>(vitaManagerImpl);
        }
    }

    private boolean aM(String str, String str2) {
        if (str2 == null) {
            return false;
        }
        if (str2.startsWith("../") || str2.contains("/../")) {
            String str3 = com.pushsdk.a.d;
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072uX\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            if (str != null) {
                str3 = com.xunmeng.pinduoduo.arch.vita.utils.f.a(str);
            }
            com.xunmeng.pinduoduo.arch.vita.utils.m.c("invalidPath", com.xunmeng.pinduoduo.arch.vita.utils.q.a("compId", str3).c(), com.xunmeng.pinduoduo.arch.vita.utils.q.a("relativePath", str2).c(), null, null);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int am(Map.Entry entry, Map.Entry entry2) {
        if (entry == null && entry2 == null) {
            return 0;
        }
        if (entry == null) {
            return 1;
        }
        if (entry2 == null) {
            return -1;
        }
        if (entry.getValue() == null && entry2.getValue() == null) {
            return 0;
        }
        if (entry.getValue() == null) {
            return 1;
        }
        if (entry2.getValue() == null || ((CompDailyUsageStatisticsInfo) entry.getValue()).getDays() > ((CompDailyUsageStatisticsInfo) entry2.getValue()).getDays()) {
            return -1;
        }
        if (((CompDailyUsageStatisticsInfo) entry.getValue()).getDays() < ((CompDailyUsageStatisticsInfo) entry2.getValue()).getDays()) {
            return 1;
        }
        if (((CompDailyUsageStatisticsInfo) entry.getValue()).getColdCount() > ((CompDailyUsageStatisticsInfo) entry2.getValue()).getColdCount()) {
            return -1;
        }
        return ((CompDailyUsageStatisticsInfo) entry.getValue()).getColdCount() < ((CompDailyUsageStatisticsInfo) entry2.getValue()).getColdCount() ? 1 : 0;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public String L(final String str, String str2, boolean z) {
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072wL\u0005\u0007%s\u0005\u0007%s\u0005\u0007%b", "0", str, str2, Boolean.valueOf(z));
        if (TextUtils.isEmpty(str2)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072wM", "0");
            return null;
        }
        List<String> J = J(str2);
        if (TextUtils.equals(str, "com.xunmeng.pinduoduo.web")) {
            if (J != null && !J.isEmpty()) {
                str = aP(J);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072x8\u0005\u0007%s", "0", J);
                return ag(str, str2);
            }
        }
        if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072x9", "0");
            return null;
        }
        ComponentData H = H(str);
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072xa\u0005\u0007%s", "0", H);
        if (H == null || !H.isCompValid() || (H.isBackup() && H.getBackupType() == ComponentData.BackupType.TYPE_INVALID.getValue())) {
            return null;
        }
        if (!H.isBackup()) {
            return ag(str, str2);
        }
        if (H.getBackupType() == ComponentData.BackupType.TYPE_FLAT.getValue()) {
            return K(str, str2);
        }
        if (z) {
            I(str, "manual_sync");
            String ag = ag(str, str2);
            aR((com.xunmeng.pinduoduo.arch.vita.model.b) com.xunmeng.pinduoduo.aop_defensor.l.h(aF(), str), str, str2, ag);
            return ag;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaManagerImpl#decompressCompOnDemand2", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.arch.vita.y

            /* renamed from: a  reason: collision with root package name */
            private final VitaManagerImpl f8601a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f8601a.an(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8601a = this;
                this.b = str;
            }
        });
        String ag2 = ag(str, str2);
        aR((com.xunmeng.pinduoduo.arch.vita.model.b) com.xunmeng.pinduoduo.aop_defensor.l.h(aF(), str), str, str2, ag2);
        return ag2;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void S(final int i, final com.xunmeng.pinduoduo.arch.vita.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072xM\u0005\u0007%d", "0", Integer.valueOf(i));
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_vita_clean_comp_5890", true);
        if (i > 0 && isFlowControl) {
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaManagerImpl#cleanComponents2", new Runnable(aVar, i) { // from class: com.xunmeng.pinduoduo.arch.vita.z

                /* renamed from: a  reason: collision with root package name */
                private final a f8602a;
                private final int b;

                @Override // java.lang.Runnable
                public void run() {
                    VitaManagerImpl.al(this.f8602a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8602a = aVar;
                    this.b = i;
                }
            });
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072xX\u0005\u0007%d\u0005\u0007%b", "0", Integer.valueOf(i), Boolean.valueOf(isFlowControl));
        aVar.c(null);
    }

    public void Z(boolean z, IFetcherListener.b bVar, String... strArr) {
        if (strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sR\u0005\u0007%s\u0005\u0007%b\u0005\u0007%s", "0", strArr[i], Boolean.valueOf(z), bVar.b);
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aC);
        while (V.hasNext()) {
            k.b bVar2 = (k.b) V.next();
            if (bVar2 != null) {
                bVar2.h(Arrays.asList(strArr));
            }
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aD);
        while (V2.hasNext()) {
            k.c cVar = (k.c) V2.next();
            if (cVar != null) {
                cVar.a(Arrays.asList(strArr), z, bVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ai(final String str, final IFetcherListener.UpdateResult updateResult, String str2) {
        String str3;
        String str4;
        com.xunmeng.pinduoduo.arch.vita.utils.e.h(VitaConstants.ReportPatchCode.FILE_SEPA_CALLBACK_START, str, String.valueOf(updateResult), str2, 0L);
        final LocalComponentInfo d = this.aA.d(str);
        if (d != null) {
            if (updateResult == IFetcherListener.UpdateResult.SUCCESS && !d.isFileSeparatePatching) {
                d.isFileSeparatePatching = true;
                this.aA.u(new ArrayList(Arrays.asList(d)));
                com.xunmeng.pinduoduo.arch.vita.b.a.d().g().i(str, true, null);
            }
            str4 = d.version;
            str3 = this.aA.t(d.uniqueName, d.dirName);
        } else {
            str3 = null;
            str4 = "0.0.0";
        }
        d b2 = com.xunmeng.pinduoduo.arch.vita.b.a.j().b(str);
        if (b2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072yo\u0005\u0007%s", "0", str);
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        b2.c(new d.a(str, str4, str3, new d.b(this, currentTimeMillis, str, updateResult, d) { // from class: com.xunmeng.pinduoduo.arch.vita.q
            private final VitaManagerImpl b;
            private final long c;
            private final String d;
            private final IFetcherListener.UpdateResult e;
            private final LocalComponentInfo f;

            @Override // com.xunmeng.pinduoduo.arch.vita.d.b
            public void a(boolean z, String str5) {
                this.b.aj(this.c, this.d, this.e, this.f, z, str5);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = currentTimeMillis;
                this.d = str;
                this.e = updateResult;
                this.f = d;
            }
        }, updateResult, str2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aj(long j, final String str, IFetcherListener.UpdateResult updateResult, LocalComponentInfo localComponentInfo, boolean z, String str2) {
        VitaConstants.ReportPatchCode reportPatchCode;
        long currentTimeMillis = System.currentTimeMillis() - j;
        Logger.logD(com.pushsdk.a.d, "\u0005\u00072yp\u0005\u0007%d", "0", Long.valueOf(currentTimeMillis));
        if (z) {
            reportPatchCode = VitaConstants.ReportPatchCode.FILE_SEPA_CALLBACK_SUCCESS;
        } else {
            reportPatchCode = VitaConstants.ReportPatchCode.FILE_SEPA_CALLBACK_FAILURE;
        }
        com.xunmeng.pinduoduo.arch.vita.utils.e.h(reportPatchCode, str, String.valueOf(updateResult), str2, currentTimeMillis);
        if (updateResult != IFetcherListener.UpdateResult.SUCCESS) {
            if (updateResult == IFetcherListener.UpdateResult.FAIL) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072yz\u0005\u0007%s", "0", str);
            }
        } else if (!z) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072yA\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        } else {
            if (localComponentInfo != null) {
                localComponentInfo.isFileSeparatePatching = false;
                localComponentInfo.isUsedFileSeparatePatch = true;
                this.aA.u(new ArrayList(Arrays.asList(localComponentInfo)));
                com.xunmeng.pinduoduo.arch.vita.b.a.d().g().i(str, false, true);
                com.xunmeng.pinduoduo.arch.vita.fs.a.a.b().execute(new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.arch.vita.r

                    /* renamed from: a  reason: collision with root package name */
                    private final VitaManagerImpl f8585a;
                    private final String b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f8585a.ak(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8585a = this;
                        this.b = str;
                    }
                });
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072yR\u0005\u0007%s", "0", str);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void g(k.d dVar, boolean z) {
        aG(dVar, null, z);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void k(List<String> list) {
        l(list, null);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void l(List<String> list, IFetcherListener iFetcherListener) {
        m(list, iFetcherListener, false);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void m(List<String> list, IFetcherListener iFetcherListener, boolean z) {
        n(list, null, iFetcherListener, z);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void n(List<String> list, String str, IFetcherListener iFetcherListener, boolean z) {
        o(list, str, iFetcherListener, z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        k.d f8421a;
        Looper b;
        boolean c;

        b(k.d dVar, Looper looper, boolean z) {
            this.f8421a = dVar;
            this.b = looper;
            this.c = z;
        }
    }

    private void aG(k.d dVar, Looper looper, boolean z) {
        this.aB.add(new b(dVar, looper, z));
    }

    private void aH(long j, boolean z, boolean z2) {
        this.ax.removeMessages(1);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tb\u0005\u0007%d", "0", Long.valueOf(j));
        Message obtainMessage = this.ax.obtainMessage("VitaManagerImpl#fireCheckUpdateMsg", 1);
        obtainMessage.arg1 = z ? 1 : 0;
        obtainMessage.arg2 = z2 ? 1 : 0;
        this.ax.sendMessageDelayed("VitaManagerImpl#fireCheckUpdateMsg", obtainMessage, j);
    }

    private void aK(final int i, final String str) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aB);
        while (V.hasNext()) {
            final b bVar = (b) V.next();
            Runnable runnable = new Runnable(bVar, i, str) { // from class: com.xunmeng.pinduoduo.arch.vita.v

                /* renamed from: a  reason: collision with root package name */
                private final VitaManagerImpl.b f8598a;
                private final int b;
                private final String c;

                @Override // java.lang.Runnable
                public void run() {
                    VitaManagerImpl.aq(this.f8598a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8598a = bVar;
                    this.b = i;
                    this.c = str;
                }
            };
            if (bVar.b != null) {
                ThreadPool.getInstance().newHandler(ThreadBiz.BS, bVar.b).post("VitaManagerImpl#invokeInitListener", runnable);
            } else if (bVar.c) {
                this.ax.post("VitaManagerImpl#invokeInitListener", runnable);
            } else {
                runnable.run();
            }
        }
    }

    private String aQ(String str, String str2) {
        String str3 = "file:///android_asset/component" + File.separator + str + File.separator + aO(str2);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "componentName", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "relativePath", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "loadResource", "flat");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "fileUrl", str3);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "type", "getBuildinFlatComponentFile");
        com.xunmeng.pinduoduo.arch.vita.utils.m.a(hashMap2, hashMap);
        return str3;
    }

    private void aR(com.xunmeng.pinduoduo.arch.vita.model.b bVar, String str, String str2, String str3) {
        if (bVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "componentName", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "relativePath", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "fileUrl", str3);
        HashMap hashMap2 = new HashMap();
        if (bVar.j() == ComponentData.BackupType.TYPE_FLAT.getValue()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "type", "getBuildinFlatComponentFile");
        } else if (bVar.j() == ComponentData.BackupType.TYPE_COMPRESS.getValue()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "type", "getBuildinZipComponentFile");
        }
        com.xunmeng.pinduoduo.arch.vita.utils.m.a(hashMap2, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void al(com.xunmeng.pinduoduo.arch.vita.a aVar, int i) {
        boolean z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072yS", "0");
        b.a aVar2 = new b.a();
        al g = com.xunmeng.pinduoduo.arch.vita.b.a.g();
        if (g == null) {
            return;
        }
        g.l(aVar2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072z0\u0005\u0007%d", "0", Long.valueOf(aVar2.b));
        long j = 0;
        Map<String, CompDailyUsageStatisticsInfo> g2 = com.xunmeng.pinduoduo.arch.vita.inner.k.a().g();
        if (g2 != null && !g2.isEmpty()) {
            com.xunmeng.pinduoduo.arch.vita.b h = com.xunmeng.pinduoduo.arch.vita.b.a.h();
            String str = "{}";
            if (h != null) {
                str = h.b("component.auto_comp_clean_config", "{}");
            }
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray optJSONArray = new JSONObject(str).optJSONArray("cleanCompPrefixList");
                if (optJSONArray != null) {
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        arrayList.add(optJSONArray.getString(i2));
                    }
                }
            } catch (Exception e) {
                Logger.e("Vita.VitaManagerImpl", "parse config error", e);
            }
            Iterator<Map.Entry<String, CompDailyUsageStatisticsInfo>> it = g2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, CompDailyUsageStatisticsInfo> next = it.next();
                if (next != null && next.getKey() != null && next.getValue() != null) {
                    String key = next.getKey();
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
                    while (true) {
                        if (V.hasNext()) {
                            String str2 = (String) V.next();
                            if (!TextUtils.isEmpty(str2) && key.startsWith(str2)) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        it.remove();
                    }
                } else {
                    it.remove();
                }
            }
            if (g2.isEmpty()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072zl", "0");
                aVar.c(null);
                return;
            }
            ArrayList arrayList2 = new ArrayList(g2.entrySet());
            Collections.sort(arrayList2, s.f8586a);
            HashSet hashSet = new HashSet();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList2);
            while (V2.hasNext()) {
                Map.Entry entry = (Map.Entry) V2.next();
                if (entry != null) {
                    Pair<Boolean, Long> g3 = com.xunmeng.pinduoduo.arch.vita.inner.a.c().g((String) entry.getKey(), "manual");
                    if (g3 != null && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) g3.first)) {
                        hashSet.add((String) entry.getKey());
                        j += com.xunmeng.pinduoduo.aop_defensor.p.c((Long) g3.second);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072zm\u0005\u0007%s\u0005\u0007%d", "0", entry.getKey(), g3.second);
                    }
                    if (j >= i) {
                        break;
                    }
                }
            }
            if (hashSet.isEmpty()) {
                aVar.c(null);
                return;
            } else {
                g.v(hashSet, aVar, new Pair<>(Long.valueOf(j), Long.valueOf(aVar2.b - j)));
                return;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072zk", "0");
        aVar.c(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void au(boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.arch.vita.fs.a.a.b().e();
        } else {
            com.xunmeng.pinduoduo.arch.vita.fs.a.a.b().f();
        }
    }

    static /* synthetic */ int av(VitaManagerImpl vitaManagerImpl) {
        int i = vitaManagerImpl.T;
        vitaManagerImpl.T = i + 1;
        return i;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public ComponentData H(String str) {
        ComponentData componentData = new ComponentData();
        if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072vj", "0");
            return componentData;
        }
        componentData.setCompName(str);
        com.xunmeng.pinduoduo.arch.vita.model.b bVar = (com.xunmeng.pinduoduo.arch.vita.model.b) com.xunmeng.pinduoduo.aop_defensor.l.h(aF(), str);
        if (bVar != null) {
            componentData.setBackup(true);
            int j = bVar.j();
            if (j == 2) {
                componentData.setBackupType(ComponentData.BackupType.TYPE_FLAT.getValue());
            } else if (j != 0 && j != 1 && j != 3) {
                componentData.setBackupType(ComponentData.BackupType.TYPE_INVALID.getValue());
            } else {
                componentData.setBackupType(ComponentData.BackupType.TYPE_COMPRESS.getValue());
            }
        }
        com.xunmeng.pinduoduo.arch.vita.n.t k = com.xunmeng.pinduoduo.arch.vita.b.a.d().k();
        String aN = aN(str);
        if (aN != null && k.a(str, aN)) {
            componentData.setCompValid(true);
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "componentName", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "isValid", componentData.isCompValid() + com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "buildinType", componentData.getBackupType() + com.pushsdk.a.d);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "type", "queryProperty");
        com.xunmeng.pinduoduo.arch.vita.utils.m.a(hashMap2, hashMap);
        return componentData;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public List<String> J(String str) {
        if (aM(com.pushsdk.a.d, str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072vm", "0");
            return arrayList;
        }
        String aO = aO(str);
        for (Map.Entry<String, List<String>> entry : com.xunmeng.pinduoduo.arch.vita.b.a.o().g().entrySet()) {
            if (entry == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072vn", "0");
            } else {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (!TextUtils.isEmpty(key) && value != null && !value.isEmpty()) {
                    if (value.contains(aO)) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00072vp\u0005\u0007%s", "0", aO);
                        arrayList.add(key);
                    }
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072vo\u0005\u0007%s\u0005\u0007%s", "0", key, value);
                }
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public String R(String str) {
        LocalComponentInfo d = this.aA.d(str);
        if (d == null) {
            return null;
        }
        return d.type;
    }

    public void W(final String str) {
        this.ax.post("VitaManagerImpl#invokeCompUpdated", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.arch.vita.p

            /* renamed from: a  reason: collision with root package name */
            private final VitaManagerImpl f8582a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f8582a.at(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8582a = this;
                this.b = str;
            }
        });
    }

    public void X(String str, String str2, String str3) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aC);
        while (V.hasNext()) {
            k.b bVar = (k.b) V.next();
            if (bVar != null) {
                bVar.e(str, str2, str3);
            }
        }
    }

    public void Y(Set<String> set) {
        if (set != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sQ\u0005\u0007%s", "0", set);
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aC);
        while (V.hasNext()) {
            k.b bVar = (k.b) V.next();
            if (bVar != null) {
                bVar.g(set);
            }
        }
    }

    public void aa(boolean z) {
        boolean z2;
        long j = 0;
        if (System.currentTimeMillis() - this.aA.m().getLong("store_space_report_time", 0L) > 86400000) {
            z2 = true;
        } else {
            z2 = false;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072tl\u0005\u0007%b", "0", Boolean.valueOf(z2));
        if (z2) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.BS;
            Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.u

                /* renamed from: a  reason: collision with root package name */
                private final VitaManagerImpl f8588a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8588a.ar();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8588a = this;
                }
            };
            if (z) {
                j = 5000;
            }
            threadPool.delayTask(threadBiz, "VitaManagerImpl#checkShouldExec", runnable, j);
        }
    }

    public void ab(int i) {
        aK(i, com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ak(String str) {
        this.aA.n(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void an(String str) {
        I(str, "manual_async");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void at(String str) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aC);
        while (V.hasNext()) {
            k.b bVar = (k.b) V.next();
            if (bVar != null) {
                bVar.f(str);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void h(String... strArr) {
        if (strArr == null) {
            return;
        }
        this.az.addAll(Arrays.asList(strArr));
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void i(String... strArr) {
        if (strArr == null) {
            return;
        }
        this.az.removeAll(Arrays.asList(strArr));
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void o(List<String> list, String str, IFetcherListener iFetcherListener, boolean z, boolean z2) {
        int i;
        if (z) {
            i = 8;
        } else {
            i = 2;
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.d().v().d(new com.xunmeng.pinduoduo.arch.vita.model.d(iFetcherListener, Boolean.valueOf(z), System.currentTimeMillis(), i, list, z2, str));
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void q(k.b bVar) {
        if (bVar != null) {
            this.aC.add(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void r(k.c cVar) {
        if (cVar != null) {
            this.aD.add(cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void t(long j) {
        this.aw = j;
        aH(j, false, false);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void u() {
        t(VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        aa(false);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public List<LocalComponentInfo> v() {
        return this.aA.e();
    }

    public VitaManagerImpl(h hVar) {
        super(hVar);
        this.aw = VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT;
        this.T = 0;
        this.U = false;
        this.az = Collections.synchronizedSet(new HashSet());
        this.aB = new ArrayList();
        this.aC = new CopyOnWriteArrayList();
        this.aD = new CopyOnWriteArrayList();
        com.xunmeng.pinduoduo.arch.vita.b.a.c(new com.xunmeng.pinduoduo.arch.vita.n.l());
        com.xunmeng.pinduoduo.arch.vita.b.a.i(new com.xunmeng.pinduoduo.arch.vita.d.b());
        com.xunmeng.pinduoduo.arch.vita.inner.ac.A(hVar);
        this.aA = com.xunmeng.pinduoduo.arch.vita.b.a.g();
        this.ax = ThreadPool.getInstance().newMainHandler(ThreadBiz.BS, new a());
    }

    private void aE() {
        com.xunmeng.pinduoduo.arch.vita.n.a l = com.xunmeng.pinduoduo.arch.vita.b.a.d().l();
        if (l == null) {
            return;
        }
        l.b(o.f8581a);
        if (l.a()) {
            com.xunmeng.pinduoduo.arch.vita.fs.a.a.b().e();
        } else {
            com.xunmeng.pinduoduo.arch.vita.fs.a.a.b().f();
        }
    }

    private Map<String, com.xunmeng.pinduoduo.arch.vita.model.b> aF() {
        return com.xunmeng.pinduoduo.arch.vita.b.a.o().f();
    }

    private void aI() {
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaManagerImpl#decompressCompOnDemand", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.t

            /* renamed from: a  reason: collision with root package name */
            private final VitaManagerImpl f8587a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8587a.as();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8587a = this;
            }
        });
    }

    private void aJ() {
        ThreadPool.getInstance().computeTask(ThreadBiz.BS, "VitaManagerImpl#processBootBackup", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.1
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0091, code lost:
                if (r3 == false) goto L14;
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x0094, code lost:
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
                com.xunmeng.core.log.Logger.logI(com.pushsdk.a.d, "\u0005\u00072sT\u0005\u0007%d", "0", java.lang.Long.valueOf(android.os.SystemClock.elapsedRealtime() - r7));
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    r13 = this;
                    java.lang.String r0 = "0"
                    java.lang.String r1 = ""
                    r2 = 0
                    r3 = 0
                L6:
                    r4 = 30
                    r5 = 2
                    r6 = 1
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r7 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this     // Catch: java.lang.Throwable -> L72
                    int r7 = r7.T     // Catch: java.lang.Throwable -> L72
                    r8 = 5
                    if (r7 >= r8) goto L5b
                    java.lang.String r7 = "\u0005\u00072sA"
                    com.xunmeng.core.log.Logger.logI(r1, r7, r0)     // Catch: java.lang.Throwable -> L72
                    long r7 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L72
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r9 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this     // Catch: java.lang.Throwable -> L72
                    java.util.List r10 = r9.V()     // Catch: java.lang.Throwable -> L72
                    boolean r3 = r9.ae(r10)     // Catch: java.lang.Throwable -> L72
                    if (r3 == 0) goto L39
                    java.lang.String r9 = "\u0005\u00072sT\u0005\u0007%d"
                    java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L72
                    long r11 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L72
                    long r11 = r11 - r7
                    java.lang.Long r7 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Throwable -> L72
                    r10[r2] = r7     // Catch: java.lang.Throwable -> L72
                    com.xunmeng.core.log.Logger.logI(r1, r9, r0, r10)     // Catch: java.lang.Throwable -> L72
                    goto L5b
                L39:
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r7 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this     // Catch: java.lang.Throwable -> L72
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.av(r7)     // Catch: java.lang.Throwable -> L72
                    com.xunmeng.pinduoduo.arch.vita.n.q r7 = com.xunmeng.pinduoduo.arch.vita.b.a.d()     // Catch: java.lang.Throwable -> L72
                    com.xunmeng.pinduoduo.arch.vita.n.m r7 = r7.n()     // Catch: java.lang.Throwable -> L72
                    r7.b(r4)     // Catch: java.lang.Throwable -> L72
                    java.lang.String r7 = "\u0005\u00072t9\u0005\u0007%d"
                    java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L72
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r9 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this     // Catch: java.lang.Throwable -> L72
                    int r9 = r9.T     // Catch: java.lang.Throwable -> L72
                    java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L72
                    r8[r2] = r9     // Catch: java.lang.Throwable -> L72
                    com.xunmeng.core.log.Logger.logE(r1, r7, r0, r8)     // Catch: java.lang.Throwable -> L72
                    goto L6
                L5b:
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r0 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this
                    r0.U = r6
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r0 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this
                    if (r3 == 0) goto L64
                L63:
                    r5 = 1
                L64:
                    r0.ab(r5)
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r0 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this
                    r0.ac()
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r0 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this
                    r0.aa(r6)
                    goto L94
                L72:
                    r7 = move-exception
                    com.xunmeng.pinduoduo.arch.vita.n.q r8 = com.xunmeng.pinduoduo.arch.vita.b.a.d()     // Catch: java.lang.Throwable -> L95
                    com.xunmeng.pinduoduo.arch.vita.n.m r8 = r8.n()     // Catch: java.lang.Throwable -> L95
                    r8.b(r4)     // Catch: java.lang.Throwable -> L95
                    java.lang.String r4 = "\u0005\u00072tn"
                    java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L95
                    java.lang.String r7 = com.xunmeng.pinduoduo.aop_defensor.l.r(r7)     // Catch: java.lang.Throwable -> L95
                    r8[r2] = r7     // Catch: java.lang.Throwable -> L95
                    com.xunmeng.core.log.Logger.logE(r1, r4, r0, r8)     // Catch: java.lang.Throwable -> L95
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r0 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this
                    r0.U = r6
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r0 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this
                    if (r3 == 0) goto L64
                    goto L63
                L94:
                    return
                L95:
                    r0 = move-exception
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r1 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this
                    r1.U = r6
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r1 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this
                    if (r3 == 0) goto L9f
                    r5 = 1
                L9f:
                    r1.ab(r5)
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r1 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this
                    r1.ac()
                    com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl r1 = com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.this
                    r1.aa(r6)
                    goto Lae
                Lad:
                    throw r0
                Lae:
                    goto Lad
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl.AnonymousClass1.run():void");
            }
        });
    }

    private boolean aL() {
        if (System.currentTimeMillis() - this.ay > this.aw) {
            return true;
        }
        return false;
    }

    private String aN(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072vk", "0");
            return null;
        }
        com.xunmeng.pinduoduo.arch.vita.model.b bVar = (com.xunmeng.pinduoduo.arch.vita.model.b) com.xunmeng.pinduoduo.aop_defensor.l.h(aF(), str);
        if (bVar == null) {
            return null;
        }
        return bVar.l();
    }

    private String aO(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.startsWith("/") && com.xunmeng.pinduoduo.aop_defensor.l.m(str) > 1) {
            return com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
        }
        return str;
    }

    private String aP(List<String> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (TextUtils.isEmpty(str)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072xk", "0");
            } else {
                return str;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void aq(b bVar, int i, String str) {
        long uptimeMillis = SystemClock.uptimeMillis();
        bVar.f8421a.a(i, str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072zA\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    /* renamed from: E */
    public void ao(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.arch.vita.b.a.d().w().b(str, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public String F(String str) {
        String f = e().f(str);
        if (!TextUtils.isEmpty(f)) {
            return f;
        }
        return ag(str, null);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public String[] G(String str) throws IOException {
        Set<String> q;
        if (TextUtils.isEmpty(str) || (q = this.aA.q(str)) == null || q.size() == 0) {
            return null;
        }
        return (String[]) q.toArray(new String[q.size()]);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public boolean I(String str, String str2) {
        com.xunmeng.pinduoduo.arch.vita.model.b a2 = com.xunmeng.pinduoduo.arch.vita.b.a.o().a(str);
        if (a2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072vl\u0005\u0007%s", "0", str);
            return true;
        }
        boolean e = com.xunmeng.pinduoduo.arch.vita.b.a.o().e(a2, new com.xunmeng.pinduoduo.arch.vita.c.e(str, str2));
        if (e) {
            af.a().f(a2.m(), str, a2.l());
        }
        return e;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public String K(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ComponentData H = H(str);
            if (!H.isCompValid()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072vC\u0005\u0007%s", "0", H);
                return null;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072w0\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            if (com.xunmeng.pinduoduo.arch.vita.b.a.o().g().containsKey(str)) {
                LocalComponentInfo d = this.aA.d(str);
                com.xunmeng.pinduoduo.arch.vita.model.b bVar = (com.xunmeng.pinduoduo.arch.vita.model.b) com.xunmeng.pinduoduo.aop_defensor.l.h(aF(), str);
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072w1\u0005\u0007%s\u0005\u0007%s", "0", d, bVar);
                if (d == null && bVar == null) {
                    return null;
                }
                if (d != null && bVar != null && (bVar.j() != 2 || com.xunmeng.pinduoduo.arch.vita.utils.z.i(d.version, bVar.l()))) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072wg\u0005\u0007%s", "0", str);
                    return ag(str, str2);
                } else if (d == null && !com.xunmeng.pinduoduo.arch.vita.inner.i.a(str) && bVar.j() == 2) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072wh\u0005\u0007%s", "0", str);
                    return aQ(str, str2);
                } else if (d == null || bVar == null || !com.xunmeng.pinduoduo.arch.vita.utils.z.h(d.version, bVar.l()) || bVar.j() != 2) {
                    return null;
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072wC\u0005\u0007%s", "0", str);
                    return aQ(str, str2);
                }
            }
            return ag(str, str2);
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072vB\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public boolean M(String str, String str2) {
        return com.xunmeng.pinduoduo.arch.vita.l.a.a().d(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public boolean N(String str) {
        return com.xunmeng.pinduoduo.arch.vita.l.a.a().e(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public boolean O(String str) {
        return com.xunmeng.pinduoduo.arch.vita.l.a.a().c(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public boolean P(String str, String str2) {
        return com.xunmeng.pinduoduo.arch.vita.l.a.a().h(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public String Q(String str) {
        return com.xunmeng.pinduoduo.arch.vita.l.a.a().g(str);
    }

    @Deprecated
    public List<com.xunmeng.pinduoduo.arch.vita.model.b> V() {
        return new CopyOnWriteArrayList(com.xunmeng.pinduoduo.arch.vita.b.a.o().f().values());
    }

    public void ac() {
        int parseInt;
        long currentTimeMillis;
        if (!com.xunmeng.pinduoduo.arch.vita.b.a.b().s()) {
            try {
                if (Integer.parseInt(com.xunmeng.pinduoduo.arch.vita.b.a.h().c("vita_auto_update_scatter", "0")) > 0) {
                    this.aw += new Random().nextInt(parseInt);
                }
            } catch (Exception e) {
                Logger.e("Vita.VitaManagerImpl", "checkUpdateWhenInit, fail to obtain scatter bound!", e);
            }
        }
        ad(false, true);
        if (Build.VERSION.SDK_INT >= 23) {
            this.ax.getLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler(this) { // from class: com.xunmeng.pinduoduo.arch.vita.w

                /* renamed from: a  reason: collision with root package name */
                private final VitaManagerImpl f8599a;

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    return this.f8599a.ap();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8599a = this;
                }
            });
            return;
        }
        if (aL()) {
            currentTimeMillis = 0;
        } else {
            currentTimeMillis = (this.ay + this.aw) - System.currentTimeMillis();
        }
        aH(currentTimeMillis, false, false);
    }

    public void ad(boolean z, boolean z2) {
        if (!com.xunmeng.pinduoduo.arch.vita.b.a.d().m().a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072tF", "0");
            com.xunmeng.pinduoduo.arch.vita.b.a.d().m().b();
            return;
        }
        if (z) {
            com.xunmeng.pinduoduo.arch.vita.b.a.d().n().b(17);
        }
        if (!z && !this.U) {
            aH(30000L, true, z2);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072tQ", "0");
            return;
        }
        this.U = true;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tR", "0");
        if (!z2) {
            com.xunmeng.pinduoduo.arch.vita.b.a.d().u().u();
        }
    }

    public boolean ae(List<com.xunmeng.pinduoduo.arch.vita.model.b> list) {
        boolean z = true;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) <= 0) {
            return true;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.arch.vita.model.b bVar = (com.xunmeng.pinduoduo.arch.vita.model.b) V.next();
            if (!com.xunmeng.pinduoduo.arch.vita.b.a.o().e(bVar, new com.xunmeng.pinduoduo.arch.vita.c.e(bVar.k(), "auto"))) {
                z = false;
            }
        }
        return z;
    }

    public String af(String str, String str2) {
        String absFilesDir;
        String str3;
        String e = e().e(str, str2);
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        LocalComponentInfo b2 = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(str);
        if (b2 == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072ua\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            return null;
        }
        if (TextUtils.isEmpty(b2.getAbsFilesDir())) {
            absFilesDir = this.aA.j(str);
        } else {
            absFilesDir = b2.getAbsFilesDir();
        }
        if (TextUtils.isEmpty(absFilesDir)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072un\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            return null;
        }
        File file = new File(absFilesDir + File.separator + str2);
        if (!TextUtils.isEmpty(str2)) {
            str3 = com.xunmeng.pinduoduo.arch.vita.utils.z.g(file, new File(absFilesDir));
        } else {
            str3 = com.pushsdk.a.d;
        }
        if (!com.xunmeng.pinduoduo.arch.vita.b.a.d().k().a(b2.getCompId(), b2.getCompVersion())) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072uo", "0");
            return null;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072up\u0005\u0007%s\u0005\u0007%s", "0", str, absFilesDir);
        if (TextUtils.isEmpty(str3)) {
            if (TextUtils.isEmpty(str2)) {
                af.a().b(str, str2);
                com.xunmeng.pinduoduo.arch.vita.inner.k.a().d(str, str2);
            }
            return absFilesDir;
        }
        if (file.isFile() || TextUtils.isEmpty(str2)) {
            af.a().b(str, str2);
            com.xunmeng.pinduoduo.arch.vita.inner.k.a().d(str, str2);
            if (file.isFile()) {
                return file.getAbsolutePath();
            }
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072uK\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return null;
    }

    public String ag(final String str, final String str2) {
        if (aM(str, str2)) {
            return null;
        }
        final String af = af(str, str2);
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaManagerImpl#loadResourcePath:compFirstHitProcess", new Runnable(this, str, af, str2) { // from class: com.xunmeng.pinduoduo.arch.vita.x

            /* renamed from: a  reason: collision with root package name */
            private final VitaManagerImpl f8600a;
            private final String b;
            private final String c;
            private final String d;

            @Override // java.lang.Runnable
            public void run() {
                this.f8600a.ao(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8600a = this;
                this.b = str;
                this.c = af;
                this.d = str2;
            }
        });
        com.xunmeng.pinduoduo.arch.vita.m.a.a(str, str2, af);
        return af;
    }

    public void ah(final String str, final IFetcherListener.UpdateResult updateResult, final String str2) {
        if (!com.xunmeng.pinduoduo.arch.vita.b.a.j().c(str)) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaManagerImpl#fileSeparatePatchCompUpdated", new Runnable(this, str, updateResult, str2) { // from class: com.xunmeng.pinduoduo.arch.vita.aa

            /* renamed from: a  reason: collision with root package name */
            private final VitaManagerImpl f8423a;
            private final String b;
            private final IFetcherListener.UpdateResult c;
            private final String d;

            @Override // java.lang.Runnable
            public void run() {
                this.f8423a.ai(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8423a = this;
                this.b = str;
                this.c = updateResult;
                this.d = str2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ap() {
        if (!aL()) {
            return true;
        }
        ad(false, false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ar() {
        try {
        } catch (Throwable th) {
            Logger.e("Vita.VitaManagerImpl", "report disk usage error", th);
        }
        if (com.xunmeng.pinduoduo.arch.vita.b.a.d().j().b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072zB", "0");
            return;
        }
        this.aA.w();
        this.aA.m().putLong("store_space_report_time", System.currentTimeMillis()).commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void as() {
        List<com.xunmeng.pinduoduo.arch.vita.model.b> V = V();
        if (V == null) {
            return;
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(V);
        while (V2.hasNext()) {
            com.xunmeng.pinduoduo.arch.vita.model.b bVar = (com.xunmeng.pinduoduo.arch.vita.model.b) V2.next();
            if (bVar == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072zZ", "0");
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072A0\u0005\u0007%s", "0", bVar.k());
                I(bVar.k(), "auto");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void b() {
        if (!com.xunmeng.pinduoduo.arch.vita.utils.z.a(PddActivityThread.currentApplication().getApplicationContext())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sC", "0");
            if (com.xunmeng.pinduoduo.arch.vita.utils.t.b()) {
                aI();
            }
            if (com.xunmeng.pinduoduo.arch.vita.b.a.h().a("ab_vita_titan_apply_low_power", false)) {
                aE();
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sD", "0");
            this.ay = System.currentTimeMillis();
            aJ();
            aE();
        }
        new com.xunmeng.pinduoduo.arch.vita.p.b().a();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public com.xunmeng.pinduoduo.arch.vita.inner.h p() {
        return VitaDownload.c();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public ac.a w() {
        return com.xunmeng.pinduoduo.arch.vita.b.a.d().c().a();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public com.xunmeng.pinduoduo.arch.vita.fs.d.a x(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        g e = e();
        String f = e.f(str);
        if (!TextUtils.isEmpty(f)) {
            return new com.xunmeng.pinduoduo.arch.vita.fs.d.i(str, e.h(str), e.g(str), new File(f));
        }
        com.xunmeng.pinduoduo.arch.vita.fs.d.j c = com.xunmeng.pinduoduo.arch.vita.b.a.w().a(str).c(new com.xunmeng.pinduoduo.arch.vita.fs.d.h(91126L), 0, true, true);
        if (c == null) {
            return null;
        }
        if (com.xunmeng.pinduoduo.arch.vita.utils.w.b()) {
            com.xunmeng.pinduoduo.arch.vita.b.a.d().r().f(com.xunmeng.pinduoduo.arch.vita.h.a.a.a(c.c(), c.a()));
        }
        return new com.xunmeng.pinduoduo.arch.vita.fs.d.e(c);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public int z(String str, String str2, String str3) {
        return com.xunmeng.pinduoduo.arch.vita.b.a.d().p().a(str).e(str3, str2);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public Set<String> j() {
        return this.az;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k
    public void f(List<com.xunmeng.pinduoduo.arch.vita.model.a> list) {
        com.xunmeng.pinduoduo.arch.vita.inner.o.a(list);
    }
}
