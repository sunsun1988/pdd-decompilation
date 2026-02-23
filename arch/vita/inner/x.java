package com.xunmeng.pinduoduo.arch.vita.inner;

import android.app.PddActivityThread;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;
import com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl;
import com.xunmeng.pinduoduo.arch.vita.al;
import com.xunmeng.pinduoduo.arch.vita.client.FetchResp;
import com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.client.UpdateComp;
import com.xunmeng.pinduoduo.arch.vita.client.VitaClient;
import com.xunmeng.pinduoduo.arch.vita.constants.VitaConstants;
import com.xunmeng.pinduoduo.arch.vita.d;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.arch.vita.model.CompDownloadInfo;
import com.xunmeng.pinduoduo.arch.vita.model.FetchCompInfo;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.NewDirCompUtils;
import com.xunmeng.pinduoduo.arch.vita.utils.V3CompUtils;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.SmartExecutor;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.vita.patch.inner.Md5Checker;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class x extends ah implements k.c, com.xunmeng.pinduoduo.arch.vita.n.u {
    private static final AtomicInteger A = new AtomicInteger(1);
    public static com.android.efix.a b;
    private final PddHandler B;
    private final com.xunmeng.pinduoduo.arch.vita.fs.b.a C;
    private final SmartExecutor D;
    private final Map<Collection<String>, FetchCompInfo> E;
    private final Map<String, Integer> F;
    private final com.xunmeng.pinduoduo.arch.vita.n.p G;
    private final com.xunmeng.pinduoduo.arch.vita.g H;
    private final com.xunmeng.pinduoduo.arch.vita.ak I;
    private final Map<String, List<com.xunmeng.pinduoduo.arch.vita.model.d>> J;
    private Map<String, Integer> K;
    public int c;
    private long z;

    private void L(String str, com.xunmeng.pinduoduo.arch.vita.model.d dVar, String str2, JSONObject jSONObject, boolean z) {
        String str3;
        if (com.android.efix.d.c(new Object[]{str, dVar, str2, jSONObject, new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 21197).f1422a || !com.xunmeng.pinduoduo.arch.vita.utils.a.m()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String c = this.o.c(str);
        String optString = jSONObject.optString(str, null);
        com.xunmeng.pinduoduo.arch.vita.utils.q b2 = com.xunmeng.pinduoduo.arch.vita.utils.q.a("eventType", "config_check_update").b("compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str));
        if (dVar.b) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        Map c2 = b2.b("isHighPriority", str3).b("taskPriority", String.valueOf(VitaConstants.a.a(dVar.c))).b("processName", AppUtils.d(PddActivityThread.currentApplication().getApplicationContext())).b("isBackgroud", String.valueOf(this.q.b())).b("isFirst", String.valueOf(dVar.r(str))).b("useNewDir", String.valueOf(NewDirCompUtils.a(str))).c();
        if (c == null) {
            c = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.arch.vita.utils.q a2 = com.xunmeng.pinduoduo.arch.vita.utils.q.a("oldVersion", c);
        if (optString == null) {
            optString = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.arch.vita.utils.q b3 = a2.b("newVersion", optString).b("isVersionSame", String.valueOf(z));
        if (str2 == null) {
            str2 = "default";
        }
        com.xunmeng.pinduoduo.arch.vita.utils.m.c("manual_update", c2, b3.b("bizType", str2).c(), null, com.xunmeng.pinduoduo.arch.vita.utils.q.a("costTime", Long.valueOf(currentTimeMillis - dVar.d)).c());
        dVar.f = currentTimeMillis;
        dVar.o = "config_check_update";
    }

    private void O(List<String> list, String str, com.xunmeng.pinduoduo.arch.vita.model.d dVar) {
        String str2;
        String str3;
        if (com.android.efix.d.c(new Object[]{list, str, dVar}, this, b, false, 21201).f1422a || !com.xunmeng.pinduoduo.arch.vita.utils.a.m()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str4 = (String) V.next();
            String c = this.o.c(str4);
            com.xunmeng.pinduoduo.arch.vita.utils.q b2 = com.xunmeng.pinduoduo.arch.vita.utils.q.a("eventType", "biz_check_sub_update").b("compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str4));
            if (dVar.b) {
                str2 = "1";
            } else {
                str2 = "0";
            }
            Map c2 = b2.b("isHighPriority", str2).b("taskPriority", String.valueOf(VitaConstants.a.a(dVar.c))).b("processName", AppUtils.d(PddActivityThread.currentApplication().getApplicationContext())).b("isBackgroud", String.valueOf(this.q.b())).b("isFirst", String.valueOf(dVar.r(str4))).b("useNewDir", String.valueOf(NewDirCompUtils.a(str4))).c();
            if (c == null) {
                c = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.arch.vita.utils.q a2 = com.xunmeng.pinduoduo.arch.vita.utils.q.a("oldVersion", c);
            if (str != null) {
                str3 = str;
            } else {
                str3 = "default";
            }
            com.xunmeng.pinduoduo.arch.vita.utils.m.c("manual_update", c2, a2.b("bizType", str3).c(), null, com.xunmeng.pinduoduo.arch.vita.utils.q.a("fromAppStartTime", Long.valueOf(currentTimeMillis - com.xunmeng.pinduoduo.arch.vita.b.a.b().n())).b("costTime", Long.valueOf(currentTimeMillis - dVar.d)).b("sum", Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list))).c());
        }
        dVar.e = currentTimeMillis;
        dVar.o = "biz_check_sub_update";
    }

    private Set<String> P(Map<Collection<String>, FetchCompInfo> map) {
        Set<Collection<String>> keySet;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, this, b, false, 21202);
        if (c.f1422a) {
            return (Set) c.b;
        }
        HashSet hashSet = new HashSet();
        if (map != null && !map.isEmpty() && (keySet = map.keySet()) != null && !keySet.isEmpty()) {
            for (Collection<String> collection : keySet) {
                if (collection != null && !collection.isEmpty()) {
                    hashSet.addAll(collection);
                }
            }
        }
        return hashSet;
    }

    private Map<Collection<String>, FetchCompInfo> Q() {
        HashMap hashMap;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 21203);
        if (c.f1422a) {
            return (Map) c.b;
        }
        synchronized (this.E) {
            hashMap = new HashMap(this.E);
            this.E.clear();
        }
        return hashMap;
    }

    private synchronized void R(String str, com.xunmeng.pinduoduo.arch.vita.model.d dVar) {
        if (com.android.efix.d.c(new Object[]{str, dVar}, this, b, false, 21204).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072At\u0005\u0007%s", "0", str);
        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.J, str);
        if (list == null) {
            list = Collections.synchronizedList(new ArrayList());
            dVar.p = true;
        }
        list.add(dVar);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.J, str, list);
    }

    private void S(String str, IFetcherListener.UpdateResult updateResult, IFetcherListener.b bVar, com.xunmeng.pinduoduo.arch.vita.model.d dVar) {
        String str2;
        if (com.android.efix.d.c(new Object[]{str, updateResult, bVar, dVar}, this, b, false, 21205).f1422a || !com.xunmeng.pinduoduo.arch.vita.utils.a.m()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String c = this.o.c(str);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "eventType", "biz_callback_result");
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str));
        if (dVar.b) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "isHighPriority", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "taskPriority", String.valueOf(VitaConstants.a.a(dVar.c)));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "result", String.valueOf(updateResult));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "downloaderJump", String.valueOf(true));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "isFirst", String.valueOf(dVar.r(str)));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "useNewDir", String.valueOf(NewDirCompUtils.a(str)));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "isV3Update", String.valueOf(V3CompUtils.a(str)));
        if (updateResult == IFetcherListener.UpdateResult.SUCCESS && !dVar.p) {
            bVar.f8418a = IFetcherListener.ResultType.SUCCESS_ADV;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "resultType", String.valueOf(bVar.f8418a));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "processName", AppUtils.d(PddActivityThread.currentApplication().getApplicationContext()));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "isBackgroud", String.valueOf(this.q.b()));
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "errorMsg", bVar.b);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "new_version", c);
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "costTime", Long.valueOf(currentTimeMillis - dVar.d));
        if (dVar.e != 0 && dVar.f != 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "configCheckTime", Long.valueOf(dVar.f - dVar.e));
            if (dVar.g != 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "startCheckTime", Long.valueOf(dVar.g - dVar.f));
                if (dVar.h != 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "checkUpdateTime", Long.valueOf(dVar.h - dVar.g));
                    if (dVar.i != 0) {
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "downloadTime", Long.valueOf(dVar.i - dVar.h));
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "downloadWaitTime", Long.valueOf(dVar.j));
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "downloadNetTime", Long.valueOf(dVar.k));
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "downloadIsJumpSuspend", String.valueOf(dVar.l));
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "downloadIsBgSuspend", String.valueOf(dVar.m));
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "isDowngrade", String.valueOf(dVar.n));
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "patchTime", Long.valueOf(currentTimeMillis - dVar.i));
                    }
                }
            }
        }
        com.xunmeng.pinduoduo.arch.vita.utils.m.c("manual_update", hashMap, hashMap2, null, hashMap3);
    }

    private void T(String str, long j, long j2, boolean z, int i, boolean z2) {
        String str2;
        if (com.android.efix.d.c(new Object[]{str, new Long(j), new Long(j2), new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, b, false, 21206).f1422a || !com.xunmeng.pinduoduo.arch.vita.utils.a.m()) {
            return;
        }
        String c = this.o.c(str);
        com.xunmeng.pinduoduo.arch.vita.utils.q b2 = com.xunmeng.pinduoduo.arch.vita.utils.q.a("eventType", "finish_biz_callback").b("compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str));
        if (z) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        Map c2 = b2.b("isHighPriority", str2).b("taskPriority", String.valueOf(VitaConstants.a.a(i))).b("processName", AppUtils.d(PddActivityThread.currentApplication().getApplicationContext())).b("isBackgroud", String.valueOf(this.q.b())).b("isFirst", String.valueOf(z2)).b("useNewDir", String.valueOf(NewDirCompUtils.a(str))).c();
        if (c == null) {
            c = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.arch.vita.utils.m.c("manual_update", c2, com.xunmeng.pinduoduo.arch.vita.utils.q.a("new_version", c).c(), null, com.xunmeng.pinduoduo.arch.vita.utils.q.a("costTime", Long.valueOf(j)).b("callbackTime", Long.valueOf(j2)).c());
    }

    private void U(String str, IFetcherListener.UpdateResult updateResult, IFetcherListener.b bVar) {
        if (com.android.efix.d.c(new Object[]{str, updateResult, bVar}, this, b, false, 21207).f1422a || !this.I.c(str)) {
            return;
        }
        if (AbTest.isTrue("vita_fix_separate_comp_copy_fail_7010", false)) {
            LocalComponentInfo b2 = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(str);
            if (b2 != null) {
                File file = new File(com.xunmeng.pinduoduo.arch.vita.b.a.x(str), b2.dirName);
                Md5Checker a2 = com.xunmeng.pinduoduo.arch.vita.utils.s.a(new File(file, str + ".md5checker").getAbsolutePath());
                if (a2 != null && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) a2.validateMd5(new File(com.xunmeng.pinduoduo.arch.vita.b.a.x(str), b2.dirName)).first)) {
                    updateResult = IFetcherListener.UpdateResult.SUCCESS;
                    bVar.f8418a = IFetcherListener.ResultType.SUCCESS;
                    bVar.b = null;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000734d\u0005\u0007%s", "0", str);
                }
            }
        } else {
            LocalComponentInfo d = this.o.d(str);
            if (d != null && d.isFileSeparatePatching) {
                updateResult = IFetcherListener.UpdateResult.SUCCESS;
                bVar.f8418a = IFetcherListener.ResultType.SUCCESS;
                bVar.b = null;
                Logger.logI(com.pushsdk.a.d, "\u0005\u000735i\u0005\u0007%s", "0", str);
            }
        }
        ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).ah(str, updateResult, bVar.b);
    }

    private void V(String str, IFetcherListener.UpdateResult updateResult, IFetcherListener.b bVar, com.xunmeng.pinduoduo.arch.vita.model.d dVar) {
        if (com.android.efix.d.c(new Object[]{str, updateResult, bVar, dVar}, this, b, false, 21208).f1422a) {
            return;
        }
        U(str, updateResult, bVar);
        k(str, updateResult, bVar, dVar);
    }

    private CompDownloadInfo aa(UpdateComp updateComp, List<CompDownloadInfo> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{updateComp, list}, this, b, false, 21216);
        if (c.f1422a) {
            return (CompDownloadInfo) c.b;
        }
        if (list == null) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            CompDownloadInfo compDownloadInfo = (CompDownloadInfo) V.next();
            if (TextUtils.equals(compDownloadInfo.remoteInfo.uniqueName, updateComp.name)) {
                return compDownloadInfo;
            }
        }
        return null;
    }

    private void ab(boolean z, IFetcherListener.b bVar, Set<String> set, List<CompDownloadInfo> list) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), bVar, set, list}, this, b, false, 21217).f1422a) {
            return;
        }
        for (String str : set) {
            if (str != null) {
                if (!z) {
                    Logger.logW("Vita.VitaFetcherImpl", "failed:%s", "0", bVar.b);
                    X(str, IFetcherListener.UpdateResult.FAIL, bVar);
                } else if (ac(str, list) == null) {
                    if (TextUtils.equals(this.o.c(str), "0.0.0") && com.xunmeng.pinduoduo.arch.vita.utils.a.o()) {
                        X(str, IFetcherListener.UpdateResult.FAIL, new IFetcherListener.b(IFetcherListener.ResultType.NO_UPDATE_LOCAL_NULL, "local no version, remote no version"));
                    } else {
                        X(str, IFetcherListener.UpdateResult.NO_UPDATE, new IFetcherListener.b(IFetcherListener.ResultType.NO_UPDATE_API, bVar.b));
                    }
                }
            }
        }
    }

    private CompDownloadInfo ac(String str, List<CompDownloadInfo> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, list}, this, b, false, 21218);
        if (c.f1422a) {
            return (CompDownloadInfo) c.b;
        }
        if (list == null) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            CompDownloadInfo compDownloadInfo = (CompDownloadInfo) V.next();
            if (compDownloadInfo != null && com.xunmeng.pinduoduo.basekit.util.q.a(str, compDownloadInfo.remoteInfo.uniqueName)) {
                return compDownloadInfo;
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k.c
    public void a(List<String> list, boolean z, IFetcherListener.b bVar) {
        IFetcherListener.UpdateResult updateResult;
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), bVar}, this, b, false, 21219).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (z) {
                updateResult = IFetcherListener.UpdateResult.SUCCESS;
            } else {
                updateResult = IFetcherListener.UpdateResult.FAIL;
            }
            X(str, updateResult, bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.u
    public void d(final com.xunmeng.pinduoduo.arch.vita.model.d dVar) {
        if (com.android.efix.d.c(new Object[]{dVar}, this, b, false, 21198).f1422a) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.BS, "VitaFetcherImpl#fetch", new Runnable(this, dVar) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.z

            /* renamed from: a  reason: collision with root package name */
            private final x f8551a;
            private final com.xunmeng.pinduoduo.arch.vita.model.d b;

            @Override // java.lang.Runnable
            public void run() {
                this.f8551a.m(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8551a = this;
                this.b = dVar;
            }
        });
    }

    public void f(com.xunmeng.pinduoduo.arch.vita.client.b bVar, List<CompDownloadInfo> list) {
        if (com.android.efix.d.c(new Object[]{bVar, list}, this, b, false, 21214).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(bVar.a());
        while (V.hasNext()) {
            UpdateComp updateComp = (UpdateComp) V.next();
            if (aa(updateComp, list) == null) {
                if (TextUtils.equals(this.o.c(updateComp.name), "0.0.0") && com.xunmeng.pinduoduo.arch.vita.utils.a.o()) {
                    X(updateComp.name, IFetcherListener.UpdateResult.FAIL, new IFetcherListener.b(IFetcherListener.ResultType.NO_UPDATE_LOCAL_NULL, "local no version, remote no version"));
                } else {
                    X(updateComp.name, IFetcherListener.UpdateResult.NO_UPDATE, new IFetcherListener.b(IFetcherListener.ResultType.NO_UPDATE_API, com.pushsdk.a.d));
                }
            }
        }
    }

    public void g(com.xunmeng.pinduoduo.arch.vita.client.b bVar, int i) {
        if (com.android.efix.d.c(new Object[]{bVar, new Integer(i)}, this, b, false, 21215).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(bVar.a());
        while (V.hasNext()) {
            String str = ((UpdateComp) V.next()).name;
            IFetcherListener.UpdateResult updateResult = IFetcherListener.UpdateResult.FAIL;
            IFetcherListener.ResultType resultType = IFetcherListener.ResultType.API_RESULT_ERROR;
            X(str, updateResult, new IFetcherListener.b(resultType, "error code: " + i));
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.u
    public synchronized boolean i(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, b, false, 21221);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.J, str);
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.arch.vita.model.d dVar = (com.xunmeng.pinduoduo.arch.vita.model.d) V.next();
                if (dVar != null && dVar.b) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.u
    public synchronized int j(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, b, false, 21223);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.J, str);
        int i = 2;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.arch.vita.model.d dVar = (com.xunmeng.pinduoduo.arch.vita.model.d) V.next();
                if (dVar != null && dVar.c == 8) {
                    return 8;
                }
                if (dVar != null) {
                    i = Math.max(dVar.c, i);
                }
            }
            return i;
        }
        return 2;
    }

    private synchronized void M(List<String> list, String str, com.xunmeng.pinduoduo.arch.vita.model.d dVar) {
        String str2;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        com.xunmeng.pinduoduo.arch.vita.model.d dVar2;
        if (com.android.efix.d.c(new Object[]{list, str, dVar}, this, b, false, 21199).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = "default";
        } else {
            str2 = str;
        }
        ArrayList<String> arrayList3 = new ArrayList(list);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList3);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.arch.vita.b.a.m().O((String) V.next());
        }
        if (com.xunmeng.pinduoduo.arch.vita.utils.a.f()) {
            try {
                JSONObject jSONObject = new JSONObject(this.t.b("component.manual_component_latest_version", "{}"));
                ArrayList<String> arrayList4 = new ArrayList();
                for (String str3 : arrayList3) {
                    if (!TextUtils.isEmpty(str3)) {
                        String optString = jSONObject.optString(str3, null);
                        if (optString == null) {
                            Logger.logD(com.pushsdk.a.d, "\u0005\u00072zI\u0005\u0007%s", "0", str3);
                        } else {
                            String c = this.o.c(str3);
                            if (c != null && !TextUtils.equals(c, "0.0.0")) {
                                if (TextUtils.equals(c, optString)) {
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072zK\u0005\u0007%s", "0", str3);
                                    arrayList4.add(str3);
                                    L(str3, dVar, str2, jSONObject, true);
                                }
                            }
                            Logger.logD(com.pushsdk.a.d, "\u0005\u00072zJ\u0005\u0007%s", "0", str3);
                        }
                    }
                }
                arrayList3.removeAll(arrayList4);
                for (String str4 : arrayList4) {
                    if (dVar.f8575a != null) {
                        V(str4, IFetcherListener.UpdateResult.NO_UPDATE, new IFetcherListener.b(IFetcherListener.ResultType.NO_UPDATE_QPS, "no need to update"), dVar);
                    }
                }
                for (String str5 : arrayList3) {
                    L(str5, dVar, str2, jSONObject, false);
                }
            } catch (Exception e) {
                Logger.i("Vita.VitaFetcherImpl", "process manual version error", e);
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList3) != 0) {
            ArrayList arrayList5 = new ArrayList();
            boolean equals = TextUtils.equals("true", this.t.c("vita_fetch_filter_repeat_comp", "false"));
            if (equals) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList3);
                while (V2.hasNext()) {
                    String str6 = (String) V2.next();
                    List list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.J, str6);
                    if (list2 == null || list2.isEmpty() || (dVar2 = (com.xunmeng.pinduoduo.arch.vita.model.d) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 0)) == null) {
                        arrayList2 = arrayList3;
                    } else {
                        arrayList2 = arrayList3;
                        if (System.currentTimeMillis() - dVar2.d < 15000) {
                            arrayList3 = arrayList2;
                        }
                    }
                    arrayList5.add(str6);
                    arrayList3 = arrayList2;
                }
            }
            ArrayList arrayList6 = arrayList3;
            Map<Collection<String>, FetchCompInfo> map = this.E;
            if (!equals) {
                arrayList5 = arrayList6;
            }
            arrayList = arrayList6;
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, arrayList5, new FetchCompInfo(str2, dVar.b, dVar.d, dVar.q, dVar.c));
            if (dVar.f8575a != null) {
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
                while (V3.hasNext()) {
                    R((String) V3.next(), dVar);
                }
            }
        } else {
            arrayList = arrayList3;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.z;
        if (dVar.c != 8) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.z > 0) {
            int i = this.c;
            if (currentTimeMillis < i) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072zO\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(i - currentTimeMillis), arrayList);
                this.B.removeMessages(-1000);
                this.B.sendEmptyMessageDelayed("VitaFetch#fetchTargetComponent", -1000, this.c - currentTimeMillis);
                return;
            }
        }
        Map<Collection<String>, FetchCompInfo> Q = Q();
        Pair<Boolean, IFetcherListener.b> Z = Z(Q, dVar.b, dVar.c);
        if (!com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) Z.first)) {
            ab(false, (IFetcherListener.b) Z.second, P(Q), null);
        }
    }

    private void N(List<String> list, List<String> list2) {
        char c = 0;
        if (com.android.efix.d.c(new Object[]{list, list2}, this, b, false, 21200).f1422a) {
            return;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0 && list2 != null) {
            list2.addAll(list);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                final String str = (String) V.next();
                if (str != null && this.I.c(str) && !TextUtils.isEmpty(this.H.f(str))) {
                    com.xunmeng.pinduoduo.arch.vita.d b2 = this.I.b(str);
                    if (b2 == null) {
                        Object[] objArr = new Object[1];
                        objArr[c] = str;
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072An\u0005\u0007%s", "0", objArr);
                    } else {
                        b2.c(new d.a(str, "0.0.0", this.H.f(str), new d.b(str) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.aa
                            private final String b;

                            @Override // com.xunmeng.pinduoduo.arch.vita.d.b
                            public void a(boolean z, String str2) {
                                x.l(this.b, z, str2);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.b = str;
                            }
                        }, IFetcherListener.UpdateResult.SUCCESS, null));
                        list2.remove(str);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ao\u0005\u0007%s", "0", str);
                        c = 0;
                    }
                }
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Am", "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public void k(String str, IFetcherListener.UpdateResult updateResult, IFetcherListener.b bVar, com.xunmeng.pinduoduo.arch.vita.model.d dVar) {
        if (!com.android.efix.d.c(new Object[]{str, updateResult, bVar, dVar}, this, b, false, 21209).f1422a && dVar.f8575a != null) {
            S(str, updateResult, bVar, dVar);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            dVar.f8575a.e(new IFetcherListener.a(str, updateResult, bVar.b, bVar.f8418a, Math.max(0L, dVar.h - dVar.d), Math.max(0L, dVar.i - dVar.h)));
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072AR\u0005\u0007%s\u0005\u0007%d", "0", str, Long.valueOf(elapsedRealtime2));
            T(str, System.currentTimeMillis() - dVar.d, elapsedRealtime2, dVar.b, dVar.c, dVar.r(str));
        }
    }

    private synchronized void X(final String str, final IFetcherListener.UpdateResult updateResult, final IFetcherListener.b bVar) {
        if (com.android.efix.d.c(new Object[]{str, updateResult, bVar}, this, b, false, 21210).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        U(str, updateResult, bVar);
        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.J, str);
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                final com.xunmeng.pinduoduo.arch.vita.model.d dVar = (com.xunmeng.pinduoduo.arch.vita.model.d) V.next();
                if (dVar != null) {
                    this.D.execute("VitaFetcherImpl#onCompFetched", new Runnable(this, str, updateResult, bVar, dVar) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.ab

                        /* renamed from: a  reason: collision with root package name */
                        private final x f8514a;
                        private final String b;
                        private final IFetcherListener.UpdateResult c;
                        private final IFetcherListener.b d;
                        private final com.xunmeng.pinduoduo.arch.vita.model.d e;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f8514a.k(this.b, this.c, this.d, this.e);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f8514a = this;
                            this.b = str;
                            this.c = updateResult;
                            this.d = bVar;
                            this.e = dVar;
                        }
                    });
                }
            }
            this.J.remove(str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072AS\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", str, updateResult, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list)));
        }
    }

    private Map<String, FetchCompInfo> Y(Map<Collection<String>, FetchCompInfo> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, this, b, false, 21211);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        if (map != null && !map.isEmpty()) {
            Set<Collection<String>> keySet = map.keySet();
            if (keySet != null && !keySet.isEmpty()) {
                for (Collection<String> collection : keySet) {
                    if (collection != null && !collection.isEmpty()) {
                        FetchCompInfo fetchCompInfo = (FetchCompInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, collection);
                        if (fetchCompInfo == null) {
                            fetchCompInfo = new FetchCompInfo("default", false, System.currentTimeMillis(), false, 2);
                        }
                        for (String str : collection) {
                            if (TextUtils.isEmpty(str)) {
                                Logger.logW(com.pushsdk.a.d, "\u0005\u00072AW\u0005\u0007%s", "0", str);
                            } else {
                                FetchCompInfo fetchCompInfo2 = (FetchCompInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, str);
                                if (fetchCompInfo2 == null) {
                                    fetchCompInfo2 = new FetchCompInfo(fetchCompInfo.getBizType(), fetchCompInfo.isDownloadImmediately(), fetchCompInfo.getStartTime(), fetchCompInfo.isAllowBackgroundDownload(), fetchCompInfo.getDownloadPriority());
                                } else {
                                    if (fetchCompInfo2.getDownloadPriority() != 8 && fetchCompInfo.getDownloadPriority() == 8) {
                                        fetchCompInfo2.setDownloadPriority(8);
                                    }
                                    if (!fetchCompInfo2.isAllowBackgroundDownload() && fetchCompInfo.isAllowBackgroundDownload()) {
                                        fetchCompInfo2.setAllowBackgroundDownload(true);
                                    }
                                }
                                fetchCompInfo2.addBizType(fetchCompInfo2.getBizType());
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, str, fetchCompInfo2);
                            }
                        }
                    } else {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00072AV\u0005\u0007%s", "0", collection);
                    }
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072AX\u0005\u0007%s", "0", hashMap);
                return hashMap;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072AU\u0005\u0007%s", "0", keySet);
            return hashMap;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072AT\u0005\u0007%s", "0", map);
        return hashMap;
    }

    private Pair<Boolean, IFetcherListener.b> Z(Map<Collection<String>, FetchCompInfo> map, boolean z, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i)}, this, b, false, 21213);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        if (map != null && com.xunmeng.pinduoduo.aop_defensor.l.M(map) > 0) {
            final com.xunmeng.pinduoduo.arch.vita.client.b bVar = new com.xunmeng.pinduoduo.arch.vita.client.b();
            final Map<String, FetchCompInfo> Y = Y(map);
            Pair<Boolean, IFetcherListener.b> v = v(Y, z, i);
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) v.first)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072B2", "0");
                return Pair.create(false, (IFetcherListener.b) v.second);
            } else if (Y.isEmpty()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072BF", "0");
                return Pair.create(false, new IFetcherListener.b(IFetcherListener.ResultType.APP_BACKGROUND, "AppBackground"));
            } else {
                final int andIncrement = A.getAndIncrement();
                for (String str : Y.keySet()) {
                    if (!TextUtils.isEmpty(str)) {
                        FetchCompInfo fetchCompInfo = (FetchCompInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(Y, str);
                        if (fetchCompInfo == null) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072BG", "0");
                            fetchCompInfo = new FetchCompInfo("default", false, System.currentTimeMillis(), false, 2);
                            com.xunmeng.pinduoduo.aop_defensor.l.I(Y, str, fetchCompInfo);
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072BH\u0005\u0007%s", "0", fetchCompInfo);
                        UpdateComp d = o.d(this.o.f(), str);
                        if (d != null) {
                            com.xunmeng.pinduoduo.arch.vita.utils.r.b(Arrays.asList(d), this.p);
                        }
                        ArrayList arrayList = new ArrayList(fetchCompInfo.getBizTypes());
                        if (d != null) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072BI\u0005\u0007%s\u0005\u0007%s", "0", d.name, d.currentVersion);
                            d.bizTypes = arrayList;
                            bVar.a().add(d);
                        } else {
                            bVar.a().add(new UpdateComp(str, null, null, null, arrayList, false));
                        }
                    }
                }
                bVar.c(this.p.c(bVar.e()));
                HashMap hashMap = new HashMap();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(bVar.a());
                while (V.hasNext()) {
                    UpdateComp updateComp = (UpdateComp) V.next();
                    if (updateComp != null) {
                        FetchCompInfo fetchCompInfo2 = (FetchCompInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(Y, updateComp.name);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, updateComp.name, com.xunmeng.pinduoduo.arch.vita.utils.j.a(fetchCompInfo2.getBizTypes(), "default"));
                        e(updateComp.name, "start_check_update", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, updateComp.name), updateComp.currentVersion, com.pushsdk.a.d, andIncrement, fetchCompInfo2.isDownloadImmediately(), fetchCompInfo2.getDownloadPriority(), fetchCompInfo2.getStartTime());
                        hashMap = hashMap;
                    }
                }
                final HashMap hashMap2 = hashMap;
                com.xunmeng.pinduoduo.arch.vita.b.a.q().a(bVar, new VitaClient.a<FetchResp>() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.x.1
                    public static com.android.efix.a b;

                    @Override // com.xunmeng.pinduoduo.arch.vita.client.VitaClient.a
                    /* renamed from: h */
                    public void a(int i2, FetchResp fetchResp) {
                        boolean isDownloadImmediately;
                        int downloadPriority;
                        long startTime;
                        if (com.android.efix.d.c(new Object[]{new Integer(i2), fetchResp}, this, b, false, 21191).f1422a) {
                            return;
                        }
                        if (i2 == 0) {
                            if (fetchResp == null) {
                                com.xunmeng.pinduoduo.arch.vita.b.a.e().a(new Throwable("success code but null fetchResp"));
                                return;
                            }
                            x.this.c = fetchResp.getDelayTime();
                            if (com.xunmeng.pinduoduo.util.ac.a(fetchResp.getLatestComponents())) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072zH", "0");
                                x.this.o.g();
                            }
                            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(fetchResp.getLatestComponents());
                            while (V2.hasNext()) {
                                RemoteComponentInfo remoteComponentInfo = (RemoteComponentInfo) V2.next();
                                if (remoteComponentInfo != null) {
                                    FetchCompInfo fetchCompInfo3 = (FetchCompInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(Y, remoteComponentInfo.uniqueName);
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072zP\u0005\u0007%s", "0", fetchCompInfo3);
                                    if (fetchCompInfo3 == null) {
                                        startTime = System.currentTimeMillis();
                                        isDownloadImmediately = false;
                                        downloadPriority = 2;
                                    } else {
                                        isDownloadImmediately = fetchCompInfo3.isDownloadImmediately();
                                        downloadPriority = fetchCompInfo3.getDownloadPriority();
                                        startTime = fetchCompInfo3.getStartTime();
                                    }
                                    x.this.e(remoteComponentInfo.uniqueName, "check_update_result", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap2, remoteComponentInfo.uniqueName), x.this.o.c(remoteComponentInfo.uniqueName), remoteComponentInfo.version, andIncrement, isDownloadImmediately, downloadPriority, startTime);
                                }
                            }
                            x.this.f(bVar, x.this.w(bVar, fetchResp, Y));
                            return;
                        }
                        x.this.g(bVar, i2);
                    }
                });
                this.z = System.currentTimeMillis();
                com.xunmeng.pinduoduo.arch.vita.utils.m.b(bVar.e());
                return Pair.create(true, new IFetcherListener.b(IFetcherListener.ResultType.SUCCESS, "Sent Success"));
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072B2", "0");
        return Pair.create(false, new IFetcherListener.b(IFetcherListener.ResultType.EXCEPTION_PROTECTION, "RequestComp size is 0"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(String str, boolean z, String str2) {
        if (!z) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072CL\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072CM\u0005\u0007%s", "0", str);
        }
    }

    public synchronized void e(String str, String str2, String str3, String str4, String str5, int i, boolean z, int i2, long j) {
        String str6;
        String str7;
        String str8;
        if (com.android.efix.d.c(new Object[]{str, str2, str3, str4, str5, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), new Integer(i2), new Long(j)}, this, b, false, 21212).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.arch.vita.utils.a.m()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (str4 != null) {
                str6 = str4;
            } else {
                str6 = com.pushsdk.a.d;
            }
            if (str5 != null) {
                str7 = str5;
            } else {
                str7 = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.arch.vita.utils.q b2 = com.xunmeng.pinduoduo.arch.vita.utils.q.a("eventType", str2).b("compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str)).b("processName", AppUtils.d(PddActivityThread.currentApplication().getApplicationContext()));
            if (z) {
                str8 = "1";
            } else {
                str8 = "0";
            }
            com.xunmeng.pinduoduo.arch.vita.utils.m.c("manual_update", b2.b("isHighPriority", str8).b("taskPriority", String.valueOf(VitaConstants.a.a(i2))).b("downloaderJump", String.valueOf(true)).b("isBackgroud", String.valueOf(this.q.b())).b("isFirst", String.valueOf(com.xunmeng.pinduoduo.arch.vita.utils.z.p(str))).b("useNewDir", String.valueOf(NewDirCompUtils.a(str))).c(), com.xunmeng.pinduoduo.arch.vita.utils.q.a("oldVersion", str6).b("newVersion", str7).b("isSameVersion", String.valueOf(TextUtils.equals(str6, str7))).b("bizType", str3 != null ? str3 : "default").c(), null, com.xunmeng.pinduoduo.arch.vita.utils.q.a("index", Long.valueOf(i)).b("costTime", Long.valueOf(currentTimeMillis - j)).c());
            List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.J, str);
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.arch.vita.model.d dVar = (com.xunmeng.pinduoduo.arch.vita.model.d) V.next();
                    if (dVar.d == j) {
                        if (TextUtils.equals(str2, "start_check_update") && TextUtils.equals(dVar.o, "config_check_update")) {
                            dVar.g = currentTimeMillis;
                        } else if (TextUtils.equals(dVar.o, "start_check_update")) {
                            dVar.h = currentTimeMillis;
                        }
                        dVar.o = str2;
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.u
    public synchronized void h(CompDownloadInfo compDownloadInfo, boolean z, boolean z2, String str) {
        String str2;
        String str3;
        String str4;
        if (com.android.efix.d.c(new Object[]{compDownloadInfo, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str}, this, b, false, 21220).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(compDownloadInfo.remoteInfo.uniqueName)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Cg", "0");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.J, compDownloadInfo.remoteInfo.uniqueName);
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.arch.vita.model.d dVar = (com.xunmeng.pinduoduo.arch.vita.model.d) V.next();
                if (dVar != null) {
                    com.xunmeng.pinduoduo.arch.vita.utils.q b2 = com.xunmeng.pinduoduo.arch.vita.utils.q.a("eventType", "download_callback_result").b("compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(compDownloadInfo.remoteInfo.uniqueName));
                    if (dVar.b) {
                        str2 = "1";
                    } else {
                        str2 = "0";
                    }
                    Map c = b2.b("isHighPriority", str2).b("taskPriority", String.valueOf(VitaConstants.a.a(dVar.c))).b("isDowngrade", String.valueOf(z)).b("isDiff", String.valueOf(z2)).b("compressType", str).b("downloaderJump", String.valueOf(true)).b("processName", AppUtils.d(PddActivityThread.currentApplication().getApplicationContext())).b("isBackgroud", String.valueOf(this.q.b())).b("isFirst", String.valueOf(dVar.r(compDownloadInfo.remoteInfo.uniqueName))).b("isV3Update", String.valueOf(compDownloadInfo.remoteInfo.isV3Comp)).c();
                    if (compDownloadInfo.localVersion != null) {
                        str3 = compDownloadInfo.localVersion;
                    } else {
                        str3 = com.pushsdk.a.d;
                    }
                    com.xunmeng.pinduoduo.arch.vita.utils.q a2 = com.xunmeng.pinduoduo.arch.vita.utils.q.a("oldVersion", str3);
                    if (compDownloadInfo.remoteInfo.version != null) {
                        str4 = compDownloadInfo.remoteInfo.version;
                    } else {
                        str4 = com.pushsdk.a.d;
                    }
                    com.xunmeng.pinduoduo.arch.vita.utils.m.c("manual_update", c, a2.b("newVersion", str4).c(), null, com.xunmeng.pinduoduo.arch.vita.utils.q.a("costTime", Long.valueOf(currentTimeMillis - dVar.d)).c());
                    dVar.i = currentTimeMillis;
                    dVar.j = Math.max(0L, compDownloadInfo.downloadTime - compDownloadInfo.downloadNetTime);
                    dVar.k = compDownloadInfo.downloadNetTime;
                    dVar.l = compDownloadInfo.downloadIsJumpSuspend;
                    dVar.m = compDownloadInfo.downloadIsBgSuspend;
                    dVar.n = z;
                    dVar.o = "download_callback_result";
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean n(Message message) {
        if (message.what != -1000) {
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Dl\u0005\u0007%d", "0", Integer.valueOf(message.what));
        try {
            Z(Q(), false, 2);
        } catch (Exception e) {
            Logger.e("Vita.VitaFetcherImpl", com.xunmeng.pinduoduo.aop_defensor.h.h("fetch components error: %s", com.xunmeng.pinduoduo.aop_defensor.l.s(e)), e);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(com.xunmeng.pinduoduo.arch.vita.model.d dVar) {
        com.xunmeng.pinduoduo.arch.vita.a.b.a(dVar);
        ArrayList arrayList = new ArrayList();
        N(dVar.s(), arrayList);
        O(arrayList, dVar.t(), dVar);
        this.G.a(arrayList);
        try {
            ArrayList arrayList2 = new ArrayList(arrayList);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Dk\u0005\u0007%s", "0", arrayList2);
            M(arrayList2, dVar.t(), dVar);
        } catch (Exception e) {
            Logger.e("Vita.VitaFetcherImpl", "fetch latest comps exception", e);
        }
    }

    public x(al alVar, com.xunmeng.pinduoduo.arch.vita.i.a aVar, com.xunmeng.pinduoduo.arch.vita.e eVar, com.xunmeng.pinduoduo.arch.vita.fs.e.a aVar2, com.xunmeng.pinduoduo.arch.vita.n.a aVar3, com.xunmeng.pinduoduo.arch.vita.b bVar, com.xunmeng.pinduoduo.arch.vita.fs.b.a aVar4, com.xunmeng.pinduoduo.arch.vita.n.p pVar, com.xunmeng.pinduoduo.arch.vita.g gVar, com.xunmeng.pinduoduo.arch.vita.ak akVar) {
        super(alVar, aVar, eVar, aVar2, aVar3, bVar);
        this.c = 1000;
        this.z = -1L;
        this.E = new ConcurrentHashMap();
        this.F = new ConcurrentHashMap();
        this.J = new ConcurrentHashMap();
        this.C = aVar4;
        this.G = pVar;
        this.H = gVar;
        this.I = akVar;
        this.B = HandlerBuilder.generateShare(ThreadBiz.BS).callback(new Handler.Callback(this) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.y

            /* renamed from: a  reason: collision with root package name */
            private final x f8550a;

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                return this.f8550a.n(message);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8550a = this;
            }
        }).build();
        String b2 = bVar.b("vita.sub_component_request_delay_1090", String.valueOf(1000));
        try {
            if (!TextUtils.isEmpty(b2)) {
                this.c = Integer.parseInt(b2);
            }
        } catch (Exception e) {
            Logger.e("Vita.VitaFetcherImpl", com.xunmeng.pinduoduo.aop_defensor.h.h("VitaFetcherImpl parse requestDelayTime error. delayTimeStr: %s", b2), e);
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.m().r(this);
        this.K = (Map) com.xunmeng.pinduoduo.arch.vita.utils.u.b(new Gson(), bVar.b("component.component_recovery_max_count", "{}"), new TypeToken<Map<String, Integer>>() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.i_2$1
        }.getType());
        this.D = ThreadPool.getInstance().getSmartExecutor(SubThreadBiz.VitaFetcher);
    }
}
