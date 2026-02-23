package com.xunmeng.pinduoduo.dynamic_so;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.aimi.android.common.build.SoBuildInfo;
import com.aimi.android.common.util.k;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static volatile boolean G;
    private static volatile List<SoBuildInfo> H;
    private static com.xunmeng.pinduoduo.mmkv.a J;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14352a;
    private static final Object I = new Object();
    private static final Object K = new Object();
    private static final Set<String> L = new CopyOnWriteArraySet();
    private static final Object M = new Object();

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        void onFailed(String str, String str2);

        void onLocalSoCheckEnd(boolean z, List<String> list);

        void onReady(String str);
    }

    private static List<SoBuildInfo> N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f14352a, true, 5994);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (H == null) {
            synchronized (I) {
                if (H == null) {
                    H = com.aimi.android.common.util.so.f.d(4);
                }
            }
        }
        return H;
    }

    private static void Q() {
        String c;
        File[] listFiles;
        if (com.android.efix.d.c(new Object[0], null, f14352a, true, 5999).f1422a || (c = com.aimi.android.common.util.k.c()) == null) {
            return;
        }
        File file = new File(c);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file) || (listFiles = file.listFiles()) == null) {
            return;
        }
        String i = com.aimi.android.common.util.so.a.i();
        for (File file2 : listFiles) {
            if (file2.isFile() && ((!file2.getName().endsWith(".tmp") || System.currentTimeMillis() - file2.lastModified() >= 36001000) && !file2.getName().endsWith(i) && !file2.getName().endsWith(".config"))) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073kX\u0005\u0007%s\u0005\u0007%s", "0", file2.getAbsolutePath(), Boolean.valueOf(com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file2, "com.xunmeng.pinduoduo.dynamic_so.DynamicSOTask")));
            }
        }
    }

    private static void T(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, null, f14352a, true, 6004).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mmkv.a e = e();
        e.remove("unpacking_assetsso_time_" + str).apply();
        com.xunmeng.pinduoduo.sensitive_api.storage.l.d(new File(str2), "com.xunmeng.pinduoduo.dynamic_so.DynamicSOTask");
    }

    private static void U(String str, String str2, long j, long j2, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, str2, new Long(j), new Long(j2), new Byte(z ? (byte) 1 : (byte) 0)}, null, f14352a, true, 6005).f1422a) {
            return;
        }
        L.remove(str);
        T(str, str2);
        Object obj = K;
        synchronized (obj) {
            obj.notifyAll();
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "so_name", str);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "delt_copy_7z", Long.valueOf(j));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "delt_copy_all", Long.valueOf(j2));
        ITracker.PMMReport().customReport(new c.a().q(90609L).l(hashMap).o(hashMap2).v());
        ak.f(str, true, z, j2, null);
    }

    private static void V(String str, String str2, boolean z, StringBuilder sb) {
        if (com.android.efix.d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0), sb}, null, f14352a, true, 6006).f1422a) {
            return;
        }
        L.remove(str);
        T(str, str2);
        W(sb, z);
        ak.f(str, false, z, 0L, sb.toString());
    }

    private static void W(StringBuilder sb, boolean z) {
        if (com.android.efix.d.c(new Object[]{sb, new Byte(z ? (byte) 1 : (byte) 0)}, null, f14352a, true, 6007).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "errTime", com.pushsdk.a.d + System.currentTimeMillis());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "errDetail", sb.toString());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "commit_id", com.aimi.android.common.build.a.o);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "from_init", com.pushsdk.a.d + z);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_titan_ready", com.pushsdk.a.d + com.aimi.android.common.util.k.r(NewBaseApplication.getContext(), "titan"));
        long[] g = com.xunmeng.pinduoduo.sensitive_api.storage.l.g();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mem_info", com.xunmeng.pinduoduo.aop_defensor.l.c(g, 0) + "," + com.xunmeng.pinduoduo.aop_defensor.l.c(g, 1));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "andoridId", com.xunmeng.pinduoduo.sensitive_api.k.c.e(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.dynamic_so.DynamicSOTask"));
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30117).o(1005).B(hashMap).F());
    }

    private static void Y(String str, String str2, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0)}, null, f14352a, true, 6009).f1422a) {
            return;
        }
        if (z) {
            Logger.logI("Pdd.DynamicSOTask", "skip del soName:" + str, "0");
            return;
        }
        com.aimi.android.common.util.m.c(str, com.aimi.android.common.util.m.b);
        com.aimi.android.common.util.k.C(new File(str2));
        com.aimi.android.common.util.m.d(str);
    }

    private static void Z(String str, String[] strArr, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{str, strArr, str2, str3, str4}, null, f14352a, true, 6010).f1422a) {
            return;
        }
        for (String str5 : strArr) {
            String o = o(str5);
            if (o != null && com.xunmeng.pinduoduo.aop_defensor.l.R(o, str2) && !TextUtils.equals(str4, str5)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073qO\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str5, str4, str3);
                Y(str2, str + "/" + str5, false);
            }
        }
    }

    private static void ab(int i, String str, String str2, String str3, String str4, Pair<String, String>[] pairArr) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, str2, str3, str4, pairArr}, null, f14352a, true, 6012).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "libName", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "nameMd5", str3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "prefix", str4);
        for (Pair<String, String> pair : pairArr) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, (String) pair.first, (String) pair.second);
        }
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30117).o(i).p(str).B(hashMap).F());
    }

    private static void ae(SoBuildInfo soBuildInfo, com.xunmeng.pinduoduo.arch.vita.fs.d.a aVar) {
        if (com.android.efix.d.c(new Object[]{soBuildInfo, aVar}, null, f14352a, true, 6015).f1422a) {
            return;
        }
        String a2 = aVar.a();
        if (!TextUtils.isEmpty(a2) && !com.xunmeng.pinduoduo.aop_defensor.l.R("0.0.0", a2)) {
            com.xunmeng.pinduoduo.arch.vita.k.a().M(soBuildInfo.uniqueName, a2);
            aVar.k();
            com.xunmeng.pinduoduo.arch.vita.k.a().y(soBuildInfo.uniqueName);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073z5\u0005\u0007%s\u0005\u0007%s", "0", soBuildInfo.uniqueName, a2);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073z4\u0005\u0007%s", "0", a2);
    }

    private static void af(SoBuildInfo soBuildInfo) {
        if (com.android.efix.d.c(new Object[]{soBuildInfo}, null, f14352a, true, 6016).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.vita.k.a().N(soBuildInfo.uniqueName);
        Logger.logD(com.pushsdk.a.d, "\u0005\u00073z9\u0005\u0007%s\u0005\u0007%s", "0", soBuildInfo.uniqueName, soBuildInfo.version);
    }

    private static void ag(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, null, f14352a, true, 6019).f1422a) {
            return;
        }
        try {
            File file = new File(str, "version_" + str2);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073zz\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(StorageApi.a(file, "com.xunmeng.pinduoduo.dynamic_so.DynamicSOTask")), file.getAbsolutePath());
        } catch (IOException unused) {
        }
    }

    private static long aj(String str, StringBuilder sb) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, sb}, null, f14352a, true, 6024);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        long R = R(str, false, new StringBuilder());
        if (R == -2) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073Ad", "0");
        } else if (R < 0) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073Ae", "0");
            R = R(str, false, sb);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073AN\u0005\u0007%s", "0", Long.valueOf(R));
        return R;
    }

    private static long ak(String str, StringBuilder sb, long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, sb, new Long(j)}, null, f14352a, true, 6025);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        long aj = aj(str, sb);
        if (aj > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            am(str, j - aj);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073AO\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(aj), Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            if (!com.aimi.android.common.util.k.r(NewBaseApplication.getContext(), str)) {
                return aj(str, sb);
            }
            return aj;
        }
        return aj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void al(final String str, final a aVar) {
        if (com.android.efix.d.c(new Object[]{str, aVar}, null, f14352a, true, 6030).f1422a) {
            return;
        }
        if (com.aimi.android.common.util.k.r(NewBaseApplication.getContext(), str)) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Tool, "DynamicSOTask#loopCheck.onReady", new Runnable(aVar, str) { // from class: com.xunmeng.pinduoduo.dynamic_so.l

                /* renamed from: a  reason: collision with root package name */
                private final d.a f14360a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14360a.onReady(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14360a = aVar;
                    this.b = str;
                }
            });
        } else {
            HandlerBuilder.shareHandler(ThreadBiz.Tool).postDelayed("DynamicSOTask#loopCheck", new Runnable(str, aVar) { // from class: com.xunmeng.pinduoduo.dynamic_so.m

                /* renamed from: a  reason: collision with root package name */
                private final String f14361a;
                private final d.a b;

                @Override // java.lang.Runnable
                public void run() {
                    d.al(this.f14361a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14361a = str;
                    this.b = aVar;
                }
            }, 20000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void am(java.lang.String r9, long r10) {
        /*
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r9
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r10)
            r2 = 1
            r0[r2] = r1
            com.android.efix.a r1 = com.xunmeng.pinduoduo.dynamic_so.d.f14352a
            r3 = 0
            r4 = 6031(0x178f, float:8.451E-42)
            com.android.efix.e r0 = com.android.efix.d.c(r0, r3, r1, r2, r4)
            boolean r0 = r0.f1422a
            if (r0 == 0) goto L1c
            return
        L1c:
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 <= 0) goto L50
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.Object r4 = com.xunmeng.pinduoduo.dynamic_so.d.K
            monitor-enter(r4)
            r5 = 500(0x1f4, double:2.47E-321)
            r4.wait(r5)     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L31
            goto L31
        L2f:
            r9 = move-exception
            goto L4e
        L31:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2f
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r2
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 >= 0) goto L3c
            goto L3d
        L3c:
            r5 = r7
        L3d:
            long r10 = r10 - r5
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 > 0) goto L43
            goto L50
        L43:
            android.content.Context r0 = com.xunmeng.pinduoduo.putils.NewBaseApplication.getContext()
            boolean r0 = com.aimi.android.common.util.k.r(r0, r9)
            if (r0 == 0) goto L1c
            goto L50
        L4e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2f
            throw r9
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.dynamic_so.d.am(java.lang.String, long):void");
    }

    private static boolean an(InputStream inputStream, String str, boolean z, StringBuilder sb) {
        FileOutputStream fileOutputStream = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{inputStream, str, new Byte(z ? (byte) 1 : (byte) 0), sb}, null, f14352a, true, 6032);
        try {
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read <= 0) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, read);
                    }
                    if (z) {
                        inputStream.close();
                    }
                    fileOutputStream2.close();
                    if (z) {
                        com.aimi.android.common.util.g.d(inputStream);
                    }
                    com.aimi.android.common.util.g.d(fileOutputStream2);
                    return true;
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    String str2 = "copyAndClose err:" + e;
                    Logger.logE("Pdd.DynamicSOTask", str2, "0");
                    if (sb != null) {
                        sb.append(str2);
                    }
                    if (z) {
                        com.aimi.android.common.util.g.d(inputStream);
                    }
                    com.aimi.android.common.util.g.d(fileOutputStream);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (z) {
                        com.aimi.android.common.util.g.d(inputStream);
                    }
                    com.aimi.android.common.util.g.d(fileOutputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String ao() {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f14352a, true, 6034);
        if (c.f1422a) {
            return (String) c.b;
        }
        String a2 = com.xunmeng.pinduoduo.util.s.a(NewBaseApplication.getContext());
        if (a2.contains(":")) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.a(a2, a2.indexOf(":") + 1);
        } else {
            str = "main";
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) > 10) {
            return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, 10);
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f14352a, true, 5995);
        if (c.f1422a) {
            return (String[]) c.b;
        }
        String c2 = com.aimi.android.common.util.k.c();
        if (c2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073jf", "0");
            return new String[0];
        }
        File file = new File(c2);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.dynamic_so.DynamicSOTask#getSoDirs");
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                arrayList.add(file2.getName());
            }
        }
        return (String[]) arrayList.toArray(new String[com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList)]);
    }

    public static void c() {
        boolean z;
        boolean z2;
        if (com.android.efix.d.c(new Object[0], null, f14352a, true, 5996).f1422a) {
            return;
        }
        String c = com.aimi.android.common.util.k.c();
        if (c == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073jh", "0");
            return;
        }
        HashMap hashMap = new HashMap(com.aimi.android.common.util.so.f.b());
        if (hashMap.isEmpty()) {
            return;
        }
        String[] b = b();
        Q();
        O(c, b, hashMap);
        P(hashMap);
        List<SoBuildInfo> N = N();
        if (!N.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(N);
            while (V.hasNext()) {
                final SoBuildInfo soBuildInfo = (SoBuildInfo) V.next();
                ThreadPool.getInstance().computeTask(ThreadBiz.Tool, "DynamicSOTask#checkUnpackAssetsSo", new Runnable(soBuildInfo) { // from class: com.xunmeng.pinduoduo.dynamic_so.e

                    /* renamed from: a  reason: collision with root package name */
                    private final SoBuildInfo f14353a;

                    @Override // java.lang.Runnable
                    public void run() {
                        d.F(this.f14353a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14353a = soBuildInfo;
                    }
                });
            }
        }
        String[] b2 = b();
        for (SoBuildInfo soBuildInfo2 : hashMap.values()) {
            if (soBuildInfo2.soBuildType == 2) {
                z = true;
            } else {
                z = false;
            }
            if (soBuildInfo2.soBuildType == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            aa(c, b2, soBuildInfo2, z, z2);
        }
    }

    public static void d(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, null, f14352a, true, 6000).f1422a) {
            return;
        }
        SoBuildInfo soBuildInfo = (SoBuildInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(com.aimi.android.common.util.so.f.b(), str);
        if (soBuildInfo == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073kZ\u0005\u0007%s", "0", str);
            return;
        }
        String c = com.aimi.android.common.util.k.c();
        if (c == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073l0", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073l1\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", soBuildInfo.uniqueName, soBuildInfo.virtualVersion, str2);
        if (aa(c, b(), soBuildInfo, false, false)) {
            com.aimi.android.common.util.so.a.j(soBuildInfo.soName, "CompUpdate");
        }
    }

    public static com.xunmeng.pinduoduo.mmkv.a e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f14352a, true, 6001);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.mmkv.a) c.b;
        }
        if (J == null) {
            J = new MMKVCompat.a(MMKVModuleSource.HX, "dynamic_so").a(MMKVCompat.ProcessMode.multiProcess).f();
        }
        return J;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String f(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f14352a, true, 6017);
        if (c.f1422a) {
            return (String) c.b;
        }
        File[] listFiles = new File(str).listFiles();
        if (listFiles == null) {
            return null;
        }
        for (File file : listFiles) {
            String name = file.getName();
            if (!TextUtils.isEmpty(name) && name.startsWith("version_")) {
                String a2 = com.xunmeng.pinduoduo.aop_defensor.i.a(name, com.xunmeng.pinduoduo.aop_defensor.l.m("version_"));
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R("0.0.0", a2)) {
                    return a2;
                }
            }
        }
        return null;
    }

    static boolean g(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, null, f14352a, true, 6018);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad.f(f(str), str2);
    }

    public static void h(List<String> list, a aVar) {
        if (com.android.efix.d.c(new Object[]{list, aVar}, null, f14352a, true, 6022).f1422a) {
            return;
        }
        i(list, aVar, false);
    }

    public static void i(List<String> list, a aVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, aVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f14352a, true, 6023).f1422a) {
            return;
        }
        j(list, aVar, null, z);
    }

    public static void j(List<String> list, a aVar, String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, aVar, str, new Byte(z ? (byte) 1 : (byte) 0)}, null, f14352a, true, 6026).f1422a) {
            return;
        }
        k(list, aVar, str, z, false);
    }

    public static void k(List<String> list, a aVar, String str, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{list, aVar, str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f14352a, true, 6027).f1422a) {
            return;
        }
        l(list, aVar, str, z, z2, 20000L);
    }

    public static void l(List<String> list, a aVar, String str, boolean z, boolean z2, long j) {
        if (com.android.efix.d.c(new Object[]{list, aVar, str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j)}, null, f14352a, true, 6028).f1422a) {
            return;
        }
        m(list, aVar, str, z, z2, j, false);
    }

    public static String n(String str) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f14352a, true, 6033);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            fileInputStream = new FileInputStream(str);
        } catch (IOException unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            String digest = MD5Utils.digest(fileInputStream);
            com.aimi.android.common.util.g.d(fileInputStream);
            return digest;
        } catch (IOException unused2) {
            fileInputStream2 = fileInputStream;
            com.aimi.android.common.util.g.d(fileInputStream2);
            return com.pushsdk.a.d;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            com.aimi.android.common.util.g.d(fileInputStream2);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String o(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f14352a, true, 6035);
        if (c.f1422a) {
            return (String) c.b;
        }
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "_");
        if (k != null && k.length >= 3 && str.startsWith("lib")) {
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(k[k.length - 2]) + 32 + 2;
            if (com.aimi.android.common.util.k.b) {
                m -= 24;
            }
            return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 3, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - m);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Bn\u0005\u0007%s", "0", str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void r(Map map, List list, a aVar, k.b bVar, String str, IFetcherListener.UpdateResult updateResult, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073BM\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, updateResult, str2);
        if (updateResult == IFetcherListener.UpdateResult.FAIL) {
            if (map.containsKey(str)) {
                String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
                list.remove(str3);
                if (TextUtils.equals("version block", str2) && AbTest.isTrue("dynamic_so_enable_check_ready_when_version_block_6830", true) && com.aimi.android.common.util.k.r(NewBaseApplication.getContext(), str3)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073BN\u0005\u0007%s", "0");
                    aVar.onReady(str3);
                    ak.c(str3, str);
                } else {
                    aVar.onFailed(str3, str2);
                }
            }
            if (list.isEmpty()) {
                com.aimi.android.common.util.k.k(bVar);
            }
        }
    }

    private static void O(String str, String[] strArr, Map<String, SoBuildInfo> map) {
        boolean z;
        boolean z2;
        int i = 1;
        if (com.android.efix.d.c(new Object[]{str, strArr, map}, null, f14352a, true, 5997).f1422a) {
            return;
        }
        int length = strArr.length;
        int i2 = 0;
        while (i2 < length) {
            String str2 = strArr[i2];
            String o = o(str2);
            String str3 = str + "/" + str2;
            File file = new File(str3);
            File[] listFiles = file.listFiles();
            if (o != null && com.xunmeng.pinduoduo.aop_defensor.l.G(file) && listFiles != null && listFiles.length != 0) {
                Iterator<SoBuildInfo> it = map.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (TextUtils.equals(it.next().soName, o)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    Object[] objArr = new Object[i];
                    objArr[0] = str3;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073jJ\u0005\u0007%s", "0", objArr);
                    com.aimi.android.common.util.k.C(new File(str3));
                }
                int length2 = listFiles.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length2) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R("lib" + o + ".so", listFiles[i3].getName())) {
                            z2 = true;
                            break;
                        }
                        i3++;
                    } else {
                        z2 = false;
                        break;
                    }
                }
                if (!z2) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073jL\u0005\u0007%s\u0005\u0007%s", "0", str3, Integer.valueOf(listFiles.length));
                    com.aimi.android.common.util.k.C(new File(str3));
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073jI\u0005\u0007%s", "0", str3);
                com.aimi.android.common.util.k.C(new File(str3));
            }
            i2++;
            i = 1;
        }
    }

    private static void P(Map<String, SoBuildInfo> map) {
        if (com.android.efix.d.c(new Object[]{map}, null, f14352a, true, 5998).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (map.isEmpty()) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(com.xunmeng.pinduoduo.arch.vita.k.a().v());
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            if (!TextUtils.isEmpty(localComponentInfo.privateProperties) && !map.containsKey(localComponentInfo.uniqueName) && (localComponentInfo.uniqueName.startsWith("com.xunmeng.pinduoduo.lib") || localComponentInfo.uniqueName.startsWith("com.xunmeng.pinduoduo.v7alib") || localComponentInfo.uniqueName.startsWith("com.xunmeng.pinduoduo.v64lib"))) {
                try {
                    if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.aop_defensor.k.a(localComponentInfo.privateProperties).optString("virtualVersion"))) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073kn\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo.uniqueName, localComponentInfo.privateProperties);
                        arrayList.add(localComponentInfo.uniqueName);
                    }
                } catch (JSONException e) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073kp\u0005\u0007%s", "0", Log.getStackTraceString(e));
                }
            }
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V2.hasNext()) {
            com.xunmeng.pinduoduo.arch.vita.k.a().y((String) V2.next());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long R(java.lang.String r23, boolean r24, java.lang.StringBuilder r25) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.dynamic_so.d.R(java.lang.String, boolean, java.lang.StringBuilder):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x03f8, code lost:
        r1 = new java.io.File(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0401, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.G(r1) != false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0403, code lost:
        com.xunmeng.pinduoduo.sensitive_api.storage.l.d(r1, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x042e, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x042f, code lost:
        r15 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0144, code lost:
        r2 = r7[r7.length - 2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0166, code lost:
        if (r32.equals(r1.substring(3, (((r1.length() - r7[r7.length - 3].length()) - 2) - 32) - 3)) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0168, code lost:
        r34.append("err entryName " + r1);
        com.xunmeng.core.log.Logger.logI(com.pushsdk.a.d, "\u0005\u00073o7\u0005\u0007%s", "0", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0187, code lost:
        xmg.mobilebase.sevenfaith.b.a.a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x018a, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x018b, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x018c, code lost:
        r20 = r15;
        r14 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0192, code lost:
        r2 = r1.substring(0, r1.length() - 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x019f, code lost:
        if (com.aimi.android.common.util.k.b == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01a1, code lost:
        r2 = r2.substring(0, r2.length() - 24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01ab, code lost:
        r11 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01ac, code lost:
        r2 = r0 + "/" + r11 + "/lib" + r32 + ".so";
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01d2, code lost:
        if (new java.io.File(r2).exists() == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01d4, code lost:
        com.xunmeng.core.log.Logger.logI(com.pushsdk.a.d, "\u0005\u00073o8\u0005\u0007%s", "0", r2);
        U(r32, r37, r25, java.lang.System.currentTimeMillis() - r13, r33);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f0, code lost:
        xmg.mobilebase.sevenfaith.b.a.a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01f3, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01f4, code lost:
        r4 = new java.lang.StringBuilder();
        r4.append(r0);
        r4.append("/");
        r4.append(r1.substring(0, r1.length() - 27));
        r4.append("_");
        r4.append(ao());
        r4.append("_");
        r30 = r13;
        r4.append(java.lang.System.currentTimeMillis());
        r4.append(".tmp");
        r13 = r4.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x022c, code lost:
        com.xunmeng.core.log.Logger.logI(com.pushsdk.a.d, "\u0005\u00073oP\u0005\u0007%s\u0005\u0007%s", "0", r32, r13);
        r3 = an(r15, r13, false, r34);
        r14 = new java.lang.Object[]{java.lang.Boolean.valueOf(r3), r1, r13};
        com.xunmeng.core.log.Logger.logI(com.pushsdk.a.d, "\u0005\u00073oQ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0252, code lost:
        if (r3 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0254, code lost:
        r34.append("copy err:");
        r34.append(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0263, code lost:
        com.xunmeng.pinduoduo.sensitive_api.storage.l.d(new java.io.File(r13), r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0266, code lost:
        xmg.mobilebase.sevenfaith.b.a.a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0269, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x026a, code lost:
        r14 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x026c, code lost:
        r3 = n(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0276, code lost:
        if (r3.equalsIgnoreCase(r2) != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0278, code lost:
        r0 = "fileMd5(" + r3 + ") != nameMd5(" + r2 + ")  entryName:" + r1;
        com.xunmeng.core.log.Logger.logE(com.pushsdk.a.d, "\u0005\u00073oR\u0005\u0007%s\u0005\u0007%s", "0", r0, r32);
        r34.append("md5 check failed err:");
        r34.append(r0);
        com.xunmeng.pinduoduo.sensitive_api.storage.l.d(new java.io.File(r13), r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x02b7, code lost:
        xmg.mobilebase.sevenfaith.b.a.a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x02ba, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x02bb, code lost:
        com.xunmeng.pinduoduo.app_storage.monitor.a.a(new java.io.File(r0 + "/" + r11), r23);
        com.xunmeng.core.log.Logger.logI(com.pushsdk.a.d, "\u0005\u00073oS\u0005\u0007%s", "0", r1);
        r3 = com.xunmeng.pinduoduo.sensitive_api.StorageApi.b(new java.io.File(r13), new java.io.File(r2), r14);
        r23 = java.lang.System.currentTimeMillis() - r30;
        com.xunmeng.core.log.Logger.logI(com.pushsdk.a.d, "\u0005\u00073oU\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", java.lang.Boolean.valueOf(r3), java.lang.Long.valueOf(r23), r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0316, code lost:
        if (r3 == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x031c, code lost:
        if (android.text.TextUtils.isEmpty(r36) != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0324, code lost:
        if (r11.equals(r36) != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0326, code lost:
        com.xunmeng.core.log.Logger.logI(com.pushsdk.a.d, "\u0005\u00073oV\u0005\u0007%s", "0", r36);
        Y(r32, r0 + "/" + r36, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0347, code lost:
        U(r32, r37, r25, r23, r33);
        ag(r0 + "/" + r11, r35.version);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x036d, code lost:
        xmg.mobilebase.sevenfaith.b.a.a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0370, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0371, code lost:
        com.xunmeng.pinduoduo.sensitive_api.storage.l.d(new java.io.File(r13), r14);
        r34.append("rename failed err:");
        r34.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0381, code lost:
        xmg.mobilebase.sevenfaith.b.a.a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0384, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0385, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0387, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0388, code lost:
        r14 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x038a, code lost:
        r20 = r15;
        r15 = r13;
        r14 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long S(java.lang.String r32, boolean r33, java.lang.StringBuilder r34, com.aimi.android.common.build.SoBuildInfo r35, java.lang.String r36, java.lang.String r37) {
        /*
            Method dump skipped, instructions count: 1079
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.dynamic_so.d.S(java.lang.String, boolean, java.lang.StringBuilder, com.aimi.android.common.build.SoBuildInfo, java.lang.String, java.lang.String):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x02aa, code lost:
        if (android.text.TextUtils.isEmpty(r15) != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String X(java.lang.String r21, java.lang.String[] r22, com.aimi.android.common.build.SoBuildInfo r23, boolean r24, java.lang.String r25, java.lang.String r26, boolean r27, java.util.List<android.util.Pair<java.lang.String, java.lang.String>> r28) {
        /*
            Method dump skipped, instructions count: 841
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.dynamic_so.d.X(java.lang.String, java.lang.String[], com.aimi.android.common.build.SoBuildInfo, boolean, java.lang.String, java.lang.String, boolean, java.util.List):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x075e A[Catch: all -> 0x07ad, TRY_ENTER, TryCatch #35 {all -> 0x07b1, blocks: (B:353:0x074a, B:354:0x075d, B:355:0x075e, B:356:0x076e), top: B:442:0x074a }] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x07b5 A[Catch: all -> 0x07f0, TRY_ENTER, TryCatch #40 {, blocks: (B:5:0x000c, B:7:0x0036, B:10:0x0040, B:12:0x0054, B:14:0x005a, B:16:0x0066, B:21:0x0099, B:22:0x009c, B:27:0x00c0, B:29:0x00c5, B:56:0x014a, B:58:0x014f, B:89:0x0215, B:91:0x021a, B:120:0x02ca, B:122:0x02cf, B:179:0x0446, B:181:0x044b, B:358:0x0771, B:360:0x0776, B:381:0x07b5, B:383:0x07ba, B:395:0x07ef, B:231:0x0562, B:233:0x0567, B:263:0x061a, B:265:0x061f, B:295:0x06b4, B:297:0x06b9, B:363:0x077e, B:364:0x0785, B:365:0x0789, B:367:0x078f, B:300:0x06c1, B:301:0x06c8, B:302:0x06cc, B:304:0x06d2, B:386:0x07c2, B:387:0x07c9, B:388:0x07cd, B:390:0x07d3, B:32:0x00cd, B:33:0x00d4, B:34:0x00d8, B:36:0x00de, B:184:0x0453, B:185:0x045a, B:186:0x045e, B:188:0x0464, B:61:0x0157, B:62:0x015e, B:63:0x0162, B:65:0x0168, B:125:0x02d7, B:126:0x02e0, B:127:0x02e4, B:129:0x02ea, B:94:0x0222, B:95:0x0229, B:96:0x022d, B:98:0x0233, B:268:0x0627, B:269:0x062e, B:270:0x0632, B:272:0x0638, B:236:0x056f, B:237:0x0576, B:238:0x057a, B:240:0x0580), top: B:433:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x07ba A[Catch: all -> 0x07f0, TRY_LEAVE, TryCatch #40 {, blocks: (B:5:0x000c, B:7:0x0036, B:10:0x0040, B:12:0x0054, B:14:0x005a, B:16:0x0066, B:21:0x0099, B:22:0x009c, B:27:0x00c0, B:29:0x00c5, B:56:0x014a, B:58:0x014f, B:89:0x0215, B:91:0x021a, B:120:0x02ca, B:122:0x02cf, B:179:0x0446, B:181:0x044b, B:358:0x0771, B:360:0x0776, B:381:0x07b5, B:383:0x07ba, B:395:0x07ef, B:231:0x0562, B:233:0x0567, B:263:0x061a, B:265:0x061f, B:295:0x06b4, B:297:0x06b9, B:363:0x077e, B:364:0x0785, B:365:0x0789, B:367:0x078f, B:300:0x06c1, B:301:0x06c8, B:302:0x06cc, B:304:0x06d2, B:386:0x07c2, B:387:0x07c9, B:388:0x07cd, B:390:0x07d3, B:32:0x00cd, B:33:0x00d4, B:34:0x00d8, B:36:0x00de, B:184:0x0453, B:185:0x045a, B:186:0x045e, B:188:0x0464, B:61:0x0157, B:62:0x015e, B:63:0x0162, B:65:0x0168, B:125:0x02d7, B:126:0x02e0, B:127:0x02e4, B:129:0x02ea, B:94:0x0222, B:95:0x0229, B:96:0x022d, B:98:0x0233, B:268:0x0627, B:269:0x062e, B:270:0x0632, B:272:0x0638, B:236:0x056f, B:237:0x0576, B:238:0x057a, B:240:0x0580), top: B:433:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x07c2 A[Catch: all -> 0x07e6, TRY_ENTER, TryCatch #40 {, blocks: (B:5:0x000c, B:7:0x0036, B:10:0x0040, B:12:0x0054, B:14:0x005a, B:16:0x0066, B:21:0x0099, B:22:0x009c, B:27:0x00c0, B:29:0x00c5, B:56:0x014a, B:58:0x014f, B:89:0x0215, B:91:0x021a, B:120:0x02ca, B:122:0x02cf, B:179:0x0446, B:181:0x044b, B:358:0x0771, B:360:0x0776, B:381:0x07b5, B:383:0x07ba, B:395:0x07ef, B:231:0x0562, B:233:0x0567, B:263:0x061a, B:265:0x061f, B:295:0x06b4, B:297:0x06b9, B:363:0x077e, B:364:0x0785, B:365:0x0789, B:367:0x078f, B:300:0x06c1, B:301:0x06c8, B:302:0x06cc, B:304:0x06d2, B:386:0x07c2, B:387:0x07c9, B:388:0x07cd, B:390:0x07d3, B:32:0x00cd, B:33:0x00d4, B:34:0x00d8, B:36:0x00de, B:184:0x0453, B:185:0x045a, B:186:0x045e, B:188:0x0464, B:61:0x0157, B:62:0x015e, B:63:0x0162, B:65:0x0168, B:125:0x02d7, B:126:0x02e0, B:127:0x02e4, B:129:0x02ea, B:94:0x0222, B:95:0x0229, B:96:0x022d, B:98:0x0233, B:268:0x0627, B:269:0x062e, B:270:0x0632, B:272:0x0638, B:236:0x056f, B:237:0x0576, B:238:0x057a, B:240:0x0580), top: B:433:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x07d3 A[Catch: all -> 0x07e6, LOOP:6: B:388:0x07cd->B:390:0x07d3, LOOP_END, TRY_LEAVE, TryCatch #40 {, blocks: (B:5:0x000c, B:7:0x0036, B:10:0x0040, B:12:0x0054, B:14:0x005a, B:16:0x0066, B:21:0x0099, B:22:0x009c, B:27:0x00c0, B:29:0x00c5, B:56:0x014a, B:58:0x014f, B:89:0x0215, B:91:0x021a, B:120:0x02ca, B:122:0x02cf, B:179:0x0446, B:181:0x044b, B:358:0x0771, B:360:0x0776, B:381:0x07b5, B:383:0x07ba, B:395:0x07ef, B:231:0x0562, B:233:0x0567, B:263:0x061a, B:265:0x061f, B:295:0x06b4, B:297:0x06b9, B:363:0x077e, B:364:0x0785, B:365:0x0789, B:367:0x078f, B:300:0x06c1, B:301:0x06c8, B:302:0x06cc, B:304:0x06d2, B:386:0x07c2, B:387:0x07c9, B:388:0x07cd, B:390:0x07d3, B:32:0x00cd, B:33:0x00d4, B:34:0x00d8, B:36:0x00de, B:184:0x0453, B:185:0x045a, B:186:0x045e, B:188:0x0464, B:61:0x0157, B:62:0x015e, B:63:0x0162, B:65:0x0168, B:125:0x02d7, B:126:0x02e0, B:127:0x02e4, B:129:0x02ea, B:94:0x0222, B:95:0x0229, B:96:0x022d, B:98:0x0233, B:268:0x0627, B:269:0x062e, B:270:0x0632, B:272:0x0638, B:236:0x056f, B:237:0x0576, B:238:0x057a, B:240:0x0580), top: B:433:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x054f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f5  */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static synchronized boolean aa(java.lang.String r26, java.lang.String[] r27, com.aimi.android.common.build.SoBuildInfo r28, boolean r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 2038
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.dynamic_so.d.aa(java.lang.String, java.lang.String[], com.aimi.android.common.build.SoBuildInfo, boolean, boolean):boolean");
    }

    private static al ac(String str, final String str2, String str3, final String str4, boolean z, String str5, SoBuildInfo soBuildInfo, com.xunmeng.pinduoduo.arch.vita.fs.d.a aVar) {
        al alVar;
        ZipFile zipFile = null;
        r13 = null;
        r13 = null;
        final String str6 = null;
        ZipFile zipFile2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3, str4, new Byte(z ? (byte) 1 : (byte) 0), str5, soBuildInfo, aVar}, null, f14352a, true, 6013);
        if (c.f1422a) {
            return (al) c.b;
        }
        al alVar2 = new al();
        File g = aVar.g("lib" + str2 + ".zip");
        if (g == null || !com.xunmeng.pinduoduo.aop_defensor.l.G(g)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073v8\u0005\u0007%s\u0005\u0007%s", "0", str4, Boolean.valueOf(z));
            return alVar2;
        }
        try {
            ZipFile zipFile3 = new ZipFile(g);
            try {
                try {
                    Enumeration<? extends ZipEntry> entries = zipFile3.entries();
                    if (!entries.hasMoreElements()) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00073va\u0005\u0007%s", "0", str4);
                        zipFile3.close();
                        try {
                            zipFile3.close();
                        } catch (IOException unused) {
                        }
                        return alVar2;
                    }
                    ZipEntry nextElement = entries.nextElement();
                    String name = nextElement.getName();
                    if (str5 != null && name.startsWith(str5)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073vb\u0005\u0007%s", "0", str4);
                        zipFile3.close();
                        ae(soBuildInfo, aVar);
                        try {
                            zipFile3.close();
                        } catch (IOException unused2) {
                        }
                        return alVar2;
                    } else if (!name.startsWith(str4)) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00073vc\u0005\u0007%s", "0", str4);
                        zipFile3.close();
                        try {
                            zipFile3.close();
                        } catch (IOException unused3) {
                        }
                        return alVar2;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        sb.append("/");
                        sb.append(name.substring(0, name.length() - 27));
                        sb.append("_");
                        sb.append(ao());
                        try {
                            sb.append(System.currentTimeMillis());
                            sb.append(".tmp");
                            String sb2 = sb.toString();
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073vK\u0005\u0007%s\u0005\u0007%s", "0", str4, name);
                            boolean an = an(zipFile3.getInputStream(nextElement), sb2, true, null);
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073vM\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(an), str4, name, sb2);
                            zipFile3.close();
                            if (!an) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00073wh\u0005\u0007%s", "0", str4);
                                try {
                                    zipFile3.close();
                                } catch (IOException unused4) {
                                }
                                return alVar2;
                            }
                            String[] split = name.split("_|\\.");
                            if (name.endsWith(".so") && split != null && split.length >= 4) {
                                str6 = split[split.length - 2];
                            }
                            final String n = n(sb2);
                            if (n.equalsIgnoreCase(str6)) {
                                String substring = name.substring(0, name.length() - 3);
                                alVar = alVar2;
                                try {
                                    alVar.e(str6);
                                    alVar.a(substring);
                                    alVar.c(sb2);
                                    try {
                                        zipFile3.close();
                                    } catch (IOException unused5) {
                                    }
                                    return alVar;
                                } catch (Exception unused6) {
                                    zipFile2 = zipFile3;
                                    if (zipFile2 != null) {
                                        try {
                                            zipFile2.close();
                                        } catch (IOException unused7) {
                                        }
                                    }
                                    return alVar;
                                }
                            }
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00073wj\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", n, str6, str4);
                            com.xunmeng.pinduoduo.sensitive_api.storage.l.d(new File(sb2), "com.xunmeng.pinduoduo.dynamic_so.DynamicSOTask");
                            ab(1000, "file_md5_err", str2, str6, str4, new Pair[]{new Pair("delTempFilePath", sb2), new Pair("fileMd5", n), new Pair("is_new_structure", "false")});
                            synchronized (M) {
                                ThreadPool.getInstance().computeTask(ThreadBiz.Tool, "DynamicSOTask#onSoFail", new Runnable(str2, n, str6, str4) { // from class: com.xunmeng.pinduoduo.dynamic_so.s

                                    /* renamed from: a  reason: collision with root package name */
                                    private final String f14367a;
                                    private final String b;
                                    private final String c;
                                    private final String d;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        com.aimi.android.common.util.k.m(this.f14367a, "checkFileReady fileMd5(" + this.b + ") != nameMd5(" + this.c + ")  libprefix:" + this.d);
                                    }

                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    {
                                        this.f14367a = str2;
                                        this.b = n;
                                        this.c = str6;
                                        this.d = str4;
                                    }
                                });
                            }
                            try {
                                zipFile3.close();
                            } catch (IOException unused8) {
                            }
                            return alVar2;
                        } catch (Exception unused9) {
                            alVar = alVar2;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    zipFile = zipFile3;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException unused10) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused11) {
                alVar = alVar2;
            }
        } catch (Exception unused12) {
            alVar = alVar2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String ah(com.xunmeng.pinduoduo.arch.vita.fs.d.a aVar) {
        File f;
        String str = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f14352a, true, 6020);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            f = aVar.f("extra_info.json");
        } catch (Exception e) {
            Logger.logE("Pdd.DynamicSOTask", "checkFileReady extra_info.json file error:" + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
        if (f != null && f.exists()) {
            String a2 = com.xunmeng.pinduoduo.basekit.d.a.a(f.getAbsolutePath());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073zE\u0005\u0007%s", "0", a2);
            str = new JSONObject(a2).optString("uuid");
            return str;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073zA", "0");
        return str;
    }

    private static void ai(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, null, f14352a, true, 6021).f1422a) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073A7", "0");
                return;
            }
            File file = new File(str, "uuid_" + str2);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073A8\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(StorageApi.a(file, "com.xunmeng.pinduoduo.dynamic_so.DynamicSOTask")), file.getAbsolutePath());
        } catch (Exception e) {
            Logger.logE("Pdd.DynamicSOTask", "read extra_info err" + e, "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void m(List<String> list, final a aVar, String str, boolean z, boolean z2, long j, final boolean z3) {
        final k.b bVar;
        List list2;
        long j2 = j;
        int i = 4;
        if (com.android.efix.d.c(new Object[]{list, aVar, str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j2), new Byte(z3 ? (byte) 1 : (byte) 0)}, null, f14352a, true, 6029).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073AS\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", list, str, Boolean.valueOf(z));
        ArrayList arrayList = new ArrayList();
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        final HashMap hashMap = new HashMap();
        final ArrayList arrayList2 = new ArrayList();
        final StringBuilder sb = new StringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        boolean z4 = false;
        while (V.hasNext()) {
            final String str2 = (String) V.next();
            if (y.d(str2) == i) {
                if (com.aimi.android.common.util.k.r(NewBaseApplication.getContext(), str2)) {
                    arrayList2.add(str2);
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    long ak = ak(str2, sb, j2);
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    if (ak != 0 && !com.aimi.android.common.util.k.r(NewBaseApplication.getContext(), str2)) {
                        ThreadPool.getInstance().computeTask(ThreadBiz.Tool, "DynamicSOTask#onunpack_failed", new Runnable(aVar, str2, sb) { // from class: com.xunmeng.pinduoduo.dynamic_so.u

                            /* renamed from: a  reason: collision with root package name */
                            private final d.a f14369a;
                            private final String b;
                            private final StringBuilder c;

                            @Override // java.lang.Runnable
                            public void run() {
                                d.a aVar2 = this.f14369a;
                                String str3 = this.b;
                                StringBuilder sb2 = this.c;
                                aVar2.onFailed(str3, "unpack assetsSo failed:" + ((Object) sb2));
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f14369a = aVar;
                                this.b = str2;
                                this.c = sb;
                            }
                        });
                        ak.e(str2, false, false, currentTimeMillis2, sb.toString());
                        z4 = true;
                    } else {
                        arrayList2.add(str2);
                        ak.e(str2, false, true, currentTimeMillis2, null);
                    }
                }
                j2 = j;
                i = 4;
            }
        }
        final boolean z5 = !z4;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Bj\u0005\u0007%s", "0", Boolean.valueOf(z5));
        if (Looper.myLooper() != Looper.getMainLooper()) {
            aVar.onLocalSoCheckEnd(z5, arrayList2);
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.Tool, "DynamicSOTask#onLocalSoCheckEnd", new Runnable(aVar, z5, arrayList2) { // from class: com.xunmeng.pinduoduo.dynamic_so.g

                /* renamed from: a  reason: collision with root package name */
                private final d.a f14355a;
                private final boolean b;
                private final List c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14355a.onLocalSoCheckEnd(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14355a = aVar;
                    this.b = z5;
                    this.c = arrayList2;
                }
            });
        }
        synchronized (M) {
            List fromJson2List = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("dynamic_so.just_main_download", "[\"titan\",\"marsxlog\"]"), String.class);
            boolean i2 = com.aimi.android.common.build.b.i();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V2.hasNext()) {
                final String str3 = (String) V2.next();
                String c = y.c(str3);
                if (c == null) {
                    if (com.aimi.android.common.util.k.r(NewBaseApplication.getContext(), str3)) {
                        ThreadPool.getInstance().computeTask(ThreadBiz.Tool, "DynamicSOTask#onReady0", new Runnable(aVar, str3) { // from class: com.xunmeng.pinduoduo.dynamic_so.h

                            /* renamed from: a  reason: collision with root package name */
                            private final d.a f14356a;
                            private final String b;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f14356a.onReady(this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f14356a = aVar;
                                this.b = str3;
                            }
                        });
                    } else {
                        ThreadPool.getInstance().computeTask(ThreadBiz.Tool, "DynamicSOTask#onSoFail3", new Runnable(aVar, str3) { // from class: com.xunmeng.pinduoduo.dynamic_so.i

                            /* renamed from: a  reason: collision with root package name */
                            private final d.a f14357a;
                            private final String b;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f14357a.onFailed(r1, "invalid so name:" + this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f14357a = aVar;
                                this.b = str3;
                            }
                        });
                    }
                } else if (!i2 && fromJson2List.contains(str3)) {
                    al(str3, aVar);
                } else {
                    if (com.aimi.android.common.util.k.r(NewBaseApplication.getContext(), str3)) {
                        list2 = fromJson2List;
                        ThreadPool.getInstance().computeTask(ThreadBiz.Tool, "DynamicSOTask#onReady", new Runnable(aVar, str3) { // from class: com.xunmeng.pinduoduo.dynamic_so.j

                            /* renamed from: a  reason: collision with root package name */
                            private final d.a f14358a;
                            private final String b;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f14358a.onReady(this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f14358a = aVar;
                                this.b = str3;
                            }
                        });
                        arrayList.add(c);
                    } else {
                        list2 = fromJson2List;
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, c, str3);
                        arrayList.add(c);
                        copyOnWriteArrayList.add(str3);
                    }
                    fromJson2List = list2;
                }
            }
            final long currentTimeMillis3 = System.currentTimeMillis();
            bVar = new k.b() { // from class: com.xunmeng.pinduoduo.dynamic_so.d.1
                public static com.android.efix.a c;

                @Override // com.aimi.android.common.util.k.b
                public void a(String str4) {
                    if (com.android.efix.d.c(new Object[]{str4}, this, c, false, 5954).f1422a) {
                        return;
                    }
                    if (copyOnWriteArrayList.contains(str4)) {
                        copyOnWriteArrayList.remove(str4);
                        aVar.onReady(str4);
                        ak.e(str4, true, true, System.currentTimeMillis() - currentTimeMillis3, null);
                    } else if (z3) {
                        aVar.onReady(str4);
                    }
                    if (copyOnWriteArrayList.isEmpty()) {
                        com.aimi.android.common.util.k.k(this);
                    }
                }

                @Override // com.aimi.android.common.util.k.b
                public void b(String str4, String str5) {
                    if (com.android.efix.d.c(new Object[]{str4, str5}, this, c, false, 5955).f1422a) {
                        return;
                    }
                    if (copyOnWriteArrayList.contains(str4)) {
                        copyOnWriteArrayList.remove(str4);
                        aVar.onFailed(str4, str5);
                        ak.e(str4, true, false, System.currentTimeMillis() - currentTimeMillis3, str5);
                    }
                    if (copyOnWriteArrayList.isEmpty()) {
                        com.aimi.android.common.util.k.k(this);
                    }
                }
            };
            com.aimi.android.common.util.k.j(bVar);
        }
        com.xunmeng.pinduoduo.arch.vita.k.a().o(arrayList, str, new IFetcherListener(hashMap, copyOnWriteArrayList, aVar, bVar) { // from class: com.xunmeng.pinduoduo.dynamic_so.k

            /* renamed from: a  reason: collision with root package name */
            private final Map f14359a;
            private final List b;
            private final d.a c;
            private final k.b f;

            @Override // com.xunmeng.pinduoduo.arch.vita.IFetcherListener
            public void d(String str4, IFetcherListener.UpdateResult updateResult, String str5) {
                d.r(this.f14359a, this.b, this.c, this.f, str4, updateResult, str5);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14359a = hashMap;
                this.b = copyOnWriteArrayList;
                this.c = aVar;
                this.f = bVar;
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.IFetcherListener
            public void e(IFetcherListener.a aVar2) {
                com.xunmeng.pinduoduo.arch.vita.c.a(this, aVar2);
            }
        }, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void F(SoBuildInfo soBuildInfo) {
        if (com.aimi.android.common.util.so.d.e() && com.aimi.android.common.util.so.d.g(soBuildInfo.soName)) {
            int f = com.aimi.android.common.util.so.d.f();
            if (1 != f && 2 != f) {
                Logger.logI("Pdd.DynamicSOTask", "checkMainSoComponent skip unzip assets so:" + soBuildInfo.soName + ",because of ab:" + f, "0");
                return;
            }
            R(soBuildInfo.soName, true, new StringBuilder());
            return;
        }
        R(soBuildInfo.soName, true, new StringBuilder());
    }

    private static al ad(String str, final String str2, String str3, final String str4, boolean z, String str5, SoBuildInfo soBuildInfo, com.xunmeng.pinduoduo.arch.vita.fs.d.a aVar, boolean z2) {
        JSONObject jSONObject;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3, str4, new Byte(z ? (byte) 1 : (byte) 0), str5, soBuildInfo, aVar, new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f14352a, true, 6014);
        if (c.f1422a) {
            return (al) c.b;
        }
        al alVar = new al();
        File g = aVar.g("extra_info.json");
        if (g == null || !com.xunmeng.pinduoduo.aop_defensor.l.G(g)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073wS\u0005\u0007%s\u0005\u0007%s", "0", str4, Boolean.valueOf(z));
            return alVar;
        }
        String a2 = com.xunmeng.pinduoduo.basekit.d.a.a(g.getAbsolutePath());
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073xn\u0005\u0007%s", "0", a2);
        try {
            jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(a2);
        } catch (JSONException e) {
            Logger.i("Pdd.DynamicSOTask", e);
            jSONObject = null;
        }
        if (jSONObject == null) {
            return alVar;
        }
        String optString = jSONObject.optString("virtualVersion");
        final String optString2 = jSONObject.optString("md5");
        if (TextUtils.isEmpty(optString)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073xo", "0");
            return alVar;
        } else if (TextUtils.isEmpty(optString2)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073xp", "0");
            return alVar;
        } else {
            File g2 = aVar.g("lib" + str2 + ".so");
            if (g2 != null && com.xunmeng.pinduoduo.aop_defensor.l.G(g2)) {
                String str6 = "lib" + str2 + "_" + optString + "_" + optString2;
                if (str5 != null && TextUtils.equals(str6, str5)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073xr\u0005\u0007%s", "0", str6);
                    if (z2) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073xs\u0005\u0007%s", "0", str4);
                    } else {
                        ae(soBuildInfo, aVar);
                    }
                    return alVar;
                } else if (str6.startsWith(str4)) {
                    if (z2) {
                        if (str5 != null) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073y2\u0005\u0007%s\u0005\u0007%s", "0", str5, str4);
                            Y(str2, str + "/" + str5, false);
                            com.aimi.android.common.util.k.d(str2);
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073y3\u0005\u0007%s", "0", str6);
                        alVar.e(optString2);
                        alVar.a(str6);
                        alVar.g(true);
                        return alVar;
                    }
                    String str7 = str + "/" + com.xunmeng.pinduoduo.aop_defensor.i.b(str6, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str6) - 24) + "_" + ao() + System.currentTimeMillis() + ".tmp";
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073yy\u0005\u0007%s\u0005\u0007%s", "0", str4, str6);
                    boolean a3 = com.aimi.android.common.util.g.a(g2.getAbsolutePath(), str7);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073yz\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(a3), str4, g2.getAbsolutePath(), str7);
                    if (!a3) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00073wh\u0005\u0007%s", "0", str4);
                        return alVar;
                    }
                    final String n = n(str7);
                    if (!com.xunmeng.pinduoduo.aop_defensor.l.S(n, optString2)) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00073yD\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", n, optString2, str4);
                        com.xunmeng.pinduoduo.sensitive_api.storage.l.d(new File(str7), "com.xunmeng.pinduoduo.dynamic_so.DynamicSOTask");
                        ab(1000, "file_md5_err", str2, optString2, str4, new Pair[]{new Pair("delTempFilePath", str7), new Pair("fileMd5", n), new Pair("is_new_structure", "true")});
                        synchronized (M) {
                            ThreadPool.getInstance().computeTask(ThreadBiz.Tool, "DynamicSOTask#onSoFail", new Runnable(str2, n, optString2, str4) { // from class: com.xunmeng.pinduoduo.dynamic_so.t

                                /* renamed from: a  reason: collision with root package name */
                                private final String f14368a;
                                private final String b;
                                private final String c;
                                private final String d;

                                @Override // java.lang.Runnable
                                public void run() {
                                    com.aimi.android.common.util.k.m(this.f14368a, "checkFileReady fileMd5(" + this.b + ") != nameMd5(" + this.c + ")  libprefix:" + this.d);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f14368a = str2;
                                    this.b = n;
                                    this.c = optString2;
                                    this.d = str4;
                                }
                            });
                        }
                        return alVar;
                    }
                    alVar.e(optString2);
                    alVar.a(str6);
                    alVar.c(str7);
                    return alVar;
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00073vc\u0005\u0007%s", "0", str4);
                    return alVar;
                }
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073xq", "0");
            return alVar;
        }
    }
}
