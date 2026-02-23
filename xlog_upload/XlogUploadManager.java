package com.xunmeng.pinduoduo.xlog_upload;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.common.upload.entity.d;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.CRC32;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class XlogUploadManager {
    private static final Random e = new Random();
    private static final CopyOnWriteArrayList<b> f = new CopyOnWriteArrayList<>();

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f26250a = com.pushsdk.a.d;
        public String b = com.pushsdk.a.d;
        public String c = com.pushsdk.a.d;
        public String d = com.pushsdk.a.d;
    }

    private static void h() {
        CopyOnWriteArrayList<b> copyOnWriteArrayList = f;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076eR\u0005\u0007%s", "0", Integer.valueOf(l.x(copyOnWriteArrayList)));
        LinkedList linkedList = new LinkedList();
        Iterator<b> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f26251a != 1 || SystemClock.elapsedRealtime() - next.c > Consts.UPLOAD_TIME_OUT) {
                linkedList.add(next);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076eS\u0005\u0007%s\u0005\u0007%s", "0", next.b.aC(), Integer.valueOf(l.x(f)));
            }
        }
        f.removeAll(linkedList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class ReportData {
        String addr;
        int appId;
        String appVersion;
        long checkSum;
        int code;
        String mallId;
        String message;
        String pddId;
        String processName;
        int random;
        String taskId;
        int taskType = 0;
        long timestamp;
        String uid;
        String uuid;

        ReportData() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f26251a = 0;
        public com.xunmeng.pinduoduo.common.upload.entity.d b;
        public final long c;

        public b(long j) {
            this.c = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(i iVar) {
        String str;
        j jVar = new j(iVar);
        jVar.a();
        if (XlogUpload.d && XlogUpload.c != null) {
            if (iVar.u() > XlogUpload.h) {
                e.b().e(iVar.i());
                return;
            } else if (!XlogUpload.f26246a.h(iVar.j())) {
                String str2 = "scenes:" + iVar.j() + " is not allow to upload.";
                jVar.h("check-scene", str2);
                a aVar = new a();
                aVar.f26250a = "all";
                b(iVar, com.pushsdk.a.d, aVar, false, str2);
                PLog.logI("XlogUploadManager", str2, "0");
                return;
            } else if (iVar.l() && !XlogUpload.f26246a.b()) {
                jVar.h("check-wifi", "current NetworkType not wifi ,ignore this upload!");
                a aVar2 = new a();
                aVar2.f26250a = "all";
                b(iVar, com.pushsdk.a.d, aVar2, false, "current NetworkType not wifi ,ignore this upload!");
                PLog.logI("XlogUploadManager", "current NetworkType not wifi ,ignore this upload!", "0");
                return;
            } else {
                HashMap<String, String> hashMap = new HashMap<>();
                if (!iVar.k() && !g.e().g(hashMap)) {
                    Pair<String, String> d = XlogUpload.f26246a.d();
                    if (d != null) {
                        if (!TextUtils.isEmpty((CharSequence) d.second)) {
                            str = "true";
                        } else {
                            str = "false";
                        }
                        l.K(hashMap, "hasLogin", str);
                    } else {
                        l.K(hashMap, "hasLogin", "unknown");
                    }
                    l.K(hashMap, "logProc", iVar.g().toString());
                    l.K(hashMap, "dateStr", iVar.h() + com.pushsdk.a.d);
                    l.K(hashMap, "uuid", iVar.i() + com.pushsdk.a.d);
                    l.K(hashMap, "scenes", String.valueOf(iVar.j()));
                    l.K(hashMap, "desc", iVar.r().toString());
                    XlogUpload.b.b(hashMap);
                    jVar.h("check-netflow", "Xlog Upload Limited! upload cancel!");
                    a aVar3 = new a();
                    aVar3.f26250a = "all";
                    b(iVar, com.pushsdk.a.d, aVar3, false, "Xlog Upload Limited! upload cancel!");
                    PLog.logI("XlogUploadManager", "Xlog Upload Limited! upload cancel!", "0");
                    return;
                }
                Pair<Boolean, Integer> c = k.c();
                iVar.n(p.g((Boolean) c.first));
                if (p.g((Boolean) c.first)) {
                    iVar.p(p.b((Integer) c.second));
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00076dw\u0005\u0007%d", "0", c.second);
                }
                List<a> g = g(iVar.g(), iVar.h());
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076dy\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", g.toString(), iVar.h() + com.pushsdk.a.d, Boolean.valueOf(iVar.k()));
                h();
                long j = 0;
                ArrayList arrayList = new ArrayList();
                jVar.d(l.u(g) - l.u(iVar.t()));
                Iterator V = l.V(g);
                while (V.hasNext()) {
                    a aVar4 = (a) V.next();
                    if (!iVar.t().contains(aVar4.f26250a)) {
                        File file = new File(aVar4.b);
                        if (!l.G(file)) {
                            b(iVar, com.pushsdk.a.d, aVar4, false, "LogFile_not_exist_in_mobile");
                            jVar.g(file.getName(), false, file.getName() + "_LogFile_not_exists", false);
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00076e9\u0005\u0007%s", "0", aVar4);
                        } else {
                            arrayList.add(aVar4);
                            j += file.length();
                        }
                    }
                }
                jVar.e(j);
                HashMap hashMap2 = new HashMap();
                l.I(hashMap2, "total_upload_size", String.valueOf(j));
                l.I(hashMap2, "ignore_upload_limit", String.valueOf(iVar.k()));
                l.I(hashMap2, "need_wifi", String.valueOf(iVar.l()));
                l.I(hashMap2, "uuid", iVar.i());
                Logger.logI("XlogUploadManager", "report_type:" + iVar.j(), "0");
                XlogUpload.b.c(iVar.j(), iVar, hashMap2);
                XlogUpload.f26246a.k();
                Iterator V2 = l.V(arrayList);
                while (V2.hasNext()) {
                    a aVar5 = (a) V2.next();
                    if (!i(aVar5, iVar, jVar)) {
                        b(iVar, com.pushsdk.a.d, aVar5, false, "LogFile_not_exist_in_mobile");
                        jVar.g(aVar5.f26250a, false, "LogFile_not_exist_in_mobile", false);
                    }
                }
                return;
            }
        }
        jVar.h("check-scene", "xlog upload domain helper may not init.");
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076cU", "0");
    }

    public static void c(i iVar, String str, a aVar, String str2) {
        int i;
        String e2;
        ReportData reportData = new ReportData();
        reportData.addr = str;
        reportData.appId = XlogUpload.f;
        if (TextUtils.isEmpty(str2)) {
            i = 0;
        } else {
            i = -1;
        }
        reportData.code = i;
        reportData.uuid = UUID.randomUUID().toString();
        reportData.appVersion = XlogUpload.g;
        reportData.taskType = iVar.f();
        if (!TextUtils.isEmpty(iVar.d())) {
            e2 = iVar.d();
        } else {
            e2 = iVar.e();
        }
        reportData.taskId = e2;
        reportData.processName = aVar.c;
        String f2 = XlogUpload.f26246a.f();
        String e3 = XlogUpload.f26246a.e();
        String g = XlogUpload.f26246a.g();
        if (TextUtils.isEmpty(f2)) {
            f2 = com.pushsdk.a.d;
        }
        reportData.uid = f2;
        if (TextUtils.isEmpty(g)) {
            g = com.pushsdk.a.d;
        }
        reportData.mallId = g;
        if (TextUtils.isEmpty(e3)) {
            e3 = com.pushsdk.a.d;
        }
        reportData.pddId = e3;
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str2)) {
            sb.append("[Success]");
            sb.append("date=");
            sb.append(aVar.d);
            sb.append("|");
            sb.append("scene=");
            sb.append(iVar.j().name());
            sb.append("|");
            sb.append("timezone=");
            sb.append(k.g());
        } else {
            sb.append("[Failed]");
            sb.append("error_msg=");
            sb.append(str2);
        }
        if (iVar.o() != 0) {
            sb.append("|");
            sb.append("diff_days=");
            sb.append(iVar.o());
        }
        String str3 = (String) l.h(iVar.r(), "description");
        if (!TextUtils.isEmpty(str3)) {
            sb.append("|");
            sb.append("description=");
            sb.append(str3);
        }
        reportData.message = sb.toString();
        int nextInt = e.nextInt(999999999);
        long j = XlogUpload.f26246a.j();
        long j2 = j(j, nextInt);
        reportData.random = nextInt;
        reportData.timestamp = j;
        reportData.checkSum = j2;
        String json = k.b().toJson(reportData);
        Logger.logI("XlogUploadManager", "report address body:" + json, "0");
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = new HashMap();
        l.K(hashMap, TitanApiRequest.CONTENT_TYPE, "application/json;charset=UTF-8");
        QuickCall.n(d()).r(json).p(hashMap).L().w(new QuickCall.b<String>() { // from class: com.xunmeng.pinduoduo.xlog_upload.XlogUploadManager.2
            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(IOException iOException) {
                Logger.logE("XlogUploadManager", com.xunmeng.pinduoduo.aop_defensor.h.h("reportAddress onFailure cost:%d, err:%s", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime), iOException), "0");
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(com.xunmeng.pinduoduo.arch.quickcall.f<String> fVar) {
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                if (fVar != null) {
                    int b2 = fVar.b();
                    if (fVar.c()) {
                        Logger.logI("XlogUploadManager", com.xunmeng.pinduoduo.aop_defensor.h.h("reportAddress onResponseSuccess cost:%d, response:%s", Long.valueOf(elapsedRealtime2), fVar.h()), "0");
                        return;
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00076dk\u0005\u0007%d", "0", Integer.valueOf(b2));
                        return;
                    }
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00076dG", "0");
            }
        });
    }

    public static String d() {
        return "https://" + XlogUpload.c.getReportXlogHost() + "/api/pmm/log";
    }

    private static List<a> g(Set<String> set, Set<String> set2) {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = new File(XlogUpload.k).listFiles();
        if (listFiles != null && listFiles.length != 0) {
            if (!set.contains("all")) {
                for (String str : set) {
                    for (String str2 : set2) {
                        a aVar = new a();
                        aVar.f26250a = XlogUpload.f26246a.c(str) + "_" + str2 + ".xlog";
                        StringBuilder sb = new StringBuilder();
                        sb.append(XlogUpload.k);
                        sb.append(File.separator);
                        sb.append(aVar.f26250a);
                        aVar.b = sb.toString();
                        aVar.c = str;
                        aVar.d = str2;
                        arrayList.add(aVar);
                    }
                }
            } else {
                for (File file : listFiles) {
                    if (l.G(file)) {
                        String name = file.getName();
                        if (name.endsWith(".xlog")) {
                            for (String str3 : set2) {
                                if (name.contains(str3)) {
                                    a aVar2 = new a();
                                    aVar2.f26250a = name;
                                    aVar2.b = XlogUpload.k + File.separator + aVar2.f26250a;
                                    aVar2.c = name.replace("_" + str3 + ".xlog", com.pushsdk.a.d);
                                    aVar2.d = str3;
                                    arrayList.add(aVar2);
                                }
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00076eb", "0");
        return arrayList;
    }

    private static boolean i(final a aVar, final i iVar, final j jVar) {
        Object obj;
        com.xunmeng.pinduoduo.common.upload.entity.d dVar;
        File file = new File(aVar.b);
        if (!l.G(file)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076eT\u0005\u0007%s", "0", aVar.b);
            return false;
        }
        g.e().f(file.length());
        Iterator<b> it = f.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next != null && (dVar = next.b) != null && l.R(aVar.b, dVar.aC())) {
                String str = "the task is uploading, fileName:" + aVar.b;
                PLog.logI("XlogUploadManager", str, "0");
                b(iVar, com.pushsdk.a.d, aVar, false, str);
                jVar.g(aVar.f26250a, false, str, false);
                return true;
            }
        }
        final b bVar = new b(SystemClock.elapsedRealtime());
        com.xunmeng.pinduoduo.common.upload.b.e eVar = new com.xunmeng.pinduoduo.common.upload.b.e() { // from class: com.xunmeng.pinduoduo.xlog_upload.XlogUploadManager.1
            @Override // com.xunmeng.pinduoduo.common.upload.b.e
            public void b(com.xunmeng.pinduoduo.common.upload.entity.d dVar2) {
                PLog.logI("XlogUploadManager", XlogUpload.j, "0");
                b.this.f26251a = 1;
            }

            @Override // com.xunmeng.pinduoduo.common.upload.b.e
            public void c(long j, long j2, com.xunmeng.pinduoduo.common.upload.entity.d dVar2) {
                PLog.logD("XlogUploadManager", "current:" + j + " total:" + j2, "0");
                jVar.f(aVar.f26250a, j);
            }

            @Override // com.xunmeng.pinduoduo.common.upload.b.e
            public void d(int i, String str2, com.xunmeng.pinduoduo.common.upload.entity.d dVar2, String str3) {
                boolean z;
                b.this.f26251a = 2;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076dr\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), str2);
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    XlogUploadManager.b(iVar, str3, aVar, true, com.pushsdk.a.d);
                    j jVar2 = jVar;
                    String str4 = aVar.f26250a;
                    jVar2.g(str4, true, str3 + com.pushsdk.a.d, false);
                    return;
                }
                XlogUploadManager.b(iVar, com.pushsdk.a.d, aVar, false, str2);
                jVar.g(aVar.f26250a, false, str2, true);
            }
        };
        HashMap hashMap = new HashMap();
        Pair<String, String> d = XlogUpload.f26246a.d();
        Object[] objArr = new Object[3];
        objArr[0] = aVar.b;
        String str2 = "null";
        if (d == null) {
            obj = "null";
        } else {
            obj = d.first;
        }
        objArr[1] = obj;
        if (d != null) {
            str2 = com.xunmeng.pinduoduo.net_base.hera.a.b.a((String) d.second);
        }
        objArr[2] = str2;
        PLog.logI("XlogUploadManager", "start upload, fileName:%s , tokenKey:%s , tokenValue:%s", "0", objArr);
        if (d != null && !TextUtils.isEmpty((CharSequence) d.first) && !TextUtils.isEmpty((CharSequence) d.second)) {
            l.I(hashMap, (String) d.first, (String) d.second);
        }
        l.I(hashMap, "Content-Disposition", "attachment");
        String str3 = aVar.f26250a;
        String i = XlogUpload.f26246a.i();
        if (!TextUtils.isEmpty(i)) {
            str3 = i + aVar.f26250a;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076eV\u0005\u0007%s", "0", str3);
        }
        com.xunmeng.pinduoduo.common.upload.entity.d N = d.a.M().P(GalerieService.APPID_C).Q(1).W(XlogUpload.l).V(aVar.b).ah(str3).Z(XlogUpload.c.getLogHost()).X(TitanApiRequest.OCTET_STREAM).at(hashMap).ag(eVar).N();
        bVar.b = N;
        bVar.f26251a = 1;
        GalerieService.getInstance().asyncUpload(N);
        f.add(bVar);
        return true;
    }

    private static long j(long j, int i) {
        try {
            byte[] bytes = (j + "-" + i).getBytes();
            CRC32 crc32 = new CRC32();
            crc32.update(bytes);
            return crc32.getValue();
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00076fs\u0005\u0007%s", "0", l.r(th));
            return 0L;
        }
    }

    public static void b(i iVar, String str, a aVar, boolean z, String str2) {
        c(iVar, str, aVar, str2);
    }
}
