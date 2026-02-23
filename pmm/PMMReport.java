package com.xunmeng.pinduoduo.pmm;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.widget.Toast;
import com.aimi.android.common.util.j;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.api.pmm.PMMReportType;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.PageReportParams;
import com.xunmeng.core.track.api.pmm.params.ResourceReportParams;
import com.xunmeng.core.track.api.pmm.params.b;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.basiccomponent.a.a.a;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.pmm.b.c;
import com.xunmeng.pinduoduo.pmm.interceptor.IPMMInterceptor;
import com.xunmeng.pinduoduo.pmm.interceptor.PMMInterceptorType;
import com.xunmeng.pinduoduo.pmm.utils.ApiReportFilter;
import com.xunmeng.pinduoduo.pmm.utils.PMMTransferUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.report.cmt.CmtReporter;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import com.xunmeng.pinduoduo.util.ac;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.CRC32;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PMMReport implements com.xunmeng.core.track.api.pmm.a {
    private static Class<? extends a> implClass;
    private static PMMReport instance;
    private static final a r = new a() { // from class: com.xunmeng.pinduoduo.pmm.PMMReport.5
        @Override // com.xunmeng.pinduoduo.pmm.a
        public c a() {
            return null;
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public String f() {
            return com.pushsdk.a.d;
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public String g() {
            return com.pushsdk.a.d;
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public String h() {
            return com.pushsdk.a.d;
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public String i() {
            return com.pushsdk.a.d;
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public String j() {
            return com.pushsdk.a.d;
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public boolean k() {
            return false;
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public boolean l() {
            return false;
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public String m() {
            return com.pushsdk.a.d;
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public String n() {
            return com.pushsdk.a.d;
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public String o() {
            return com.pushsdk.a.d;
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public void b(Map<String, String> map) {
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public void c(Map<String, String> map) {
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public void d(Map<String, Object> map) {
        }

        @Override // com.xunmeng.pinduoduo.pmm.a
        public void e(Map<String, String> map) {
        }
    };
    private final Map<PMMInterceptorType, IPMMInterceptor> interceptors;
    private final Map<String, String> p;
    private a q;

    public void report(b bVar) {
        report(bVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.pmm.PMMReport$6  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass6 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19332a;

        static {
            int[] iArr = new int[PMMReportType.values().length];
            f19332a = iArr;
            try {
                iArr[PMMReportType.API_REPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19332a[PMMReportType.CUSTOM_ERROR_REPORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19332a[PMMReportType.API_ERROR_REPORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19332a[PMMReportType.RESOURCE_ERROR_REPORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19332a[PMMReportType.FRONT_LOG_REPORT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        __initRouter();
    }

    private static void __initRouter() {
        implClass = com.aimi.android.common.d.b.class;
    }

    private long a(long j, int i) {
        CRC32 crc32 = new CRC32();
        crc32.update((j + "-" + i).getBytes());
        return crc32.getValue();
    }

    private a.d.C0500a a(int i, String str) {
        int i2;
        String str2;
        long currentTimeMillis = System.currentTimeMillis();
        int random = getRandom(currentTimeMillis);
        long a2 = a(currentTimeMillis, random);
        updateCommonTags();
        a.d.C0500a V = a.d.V();
        if (i == 0) {
            i2 = getVersionCode();
        } else {
            i2 = i;
        }
        String appID = getAppID();
        String bizSide = getBizSide();
        if (str.contains("?")) {
            String[] k = l.k(i.a(str, str.indexOf("?") + 1), "&");
            int length = k.length;
            int i3 = 0;
            String str3 = null;
            while (i3 < length) {
                String str4 = appID;
                String[] k2 = l.k(k[i3], "=");
                String str5 = bizSide;
                if (l.R("app", k2[0])) {
                    appID = k2[1];
                } else {
                    if (l.R("biz_side", k2[0])) {
                        str5 = k2[1];
                    } else if (l.R("p", k2[0])) {
                        str3 = k2[1];
                    }
                    appID = str4;
                }
                i3++;
                bizSide = str5;
            }
            str2 = str3;
        } else {
            str2 = null;
        }
        V.z(i2).A(currentTimeMillis).B(random).C(a2).E(appID).D(bizSide);
        V.H(a(this.p, str, false));
        if (str2 != null) {
            V.F("p", str2);
        }
        return V;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.xunmeng.pinduoduo.pmm.a a() {
        /*
            r5 = this;
            com.xunmeng.pinduoduo.pmm.a r0 = r5.q
            if (r0 != 0) goto L34
            java.lang.Class<? extends com.xunmeng.pinduoduo.pmm.a> r1 = com.xunmeng.pinduoduo.pmm.PMMReport.implClass     // Catch: java.lang.Exception -> L13
            if (r1 == 0) goto L34
            java.lang.Object r1 = r1.newInstance()     // Catch: java.lang.Exception -> L13
            com.xunmeng.pinduoduo.pmm.a r1 = (com.xunmeng.pinduoduo.pmm.a) r1     // Catch: java.lang.Exception -> L13
            r5.q = r1     // Catch: java.lang.Exception -> L11
            goto L33
        L11:
            r0 = move-exception
            goto L17
        L13:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L17:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "callback throw "
            r2.append(r3)
            java.lang.String r0 = com.xunmeng.pinduoduo.aop_defensor.l.s(r0)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = "PddReport.PMMReport"
            java.lang.String r3 = "0"
            com.xunmeng.core.log.Logger.logE(r2, r0, r3)
        L33:
            r0 = r1
        L34:
            if (r0 != 0) goto L38
            com.xunmeng.pinduoduo.pmm.a r0 = com.xunmeng.pinduoduo.pmm.PMMReport.r
        L38:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.pmm.PMMReport.a():com.xunmeng.pinduoduo.pmm.a");
    }

    private String a(b bVar) throws MalformedURLException {
        PMMReportType pMMReportType = bVar.f2611a;
        int b = l.b(AnonymousClass6.f19332a, pMMReportType.ordinal());
        if (b != 1) {
            if (b != 2) {
                if (b != 3 && b != 4 && b != 5) {
                    return bVar.b;
                }
                return String.valueOf(pMMReportType.getType());
            }
            String str = bVar.b;
            return str + "#" + ((String) l.h(bVar.n(), "errorCode"));
        }
        String path = new URL(bVar.b).getPath();
        return ((String) l.h(bVar.n(), "method")) + ":" + path;
    }

    private String a(String str, String str2, String str3) {
        if (str.contains("?")) {
            return str + "&" + str2 + "=" + str3;
        }
        return str + "?" + str2 + "=" + str3;
    }

    private Map<String, a.c> a(Map<String, List<Long>> map) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "biz_svr_timestamp", a.c.O().z(TimeStamp.getRealLocalTimeV2()).y());
        if (ac.c(map)) {
            return hashMap;
        }
        for (Map.Entry<String, List<Long>> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                l.I(hashMap, entry.getKey(), a.c.O().A(entry.getValue()).y());
            } else {
                Logger.logV("PddReport.PMMReport", "removeNullValuePair, (" + entry.getKey() + "," + entry.getValue() + ")", "0");
            }
        }
        return hashMap;
    }

    private Map<String, a.b> a(Map<String, List<Float>> map, String str) {
        HashMap hashMap = new HashMap();
        if (ac.c(map)) {
            return hashMap;
        }
        for (Map.Entry<String, List<Float>> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                Iterator V = l.V(entry.getValue());
                while (V.hasNext()) {
                    float d = p.d((Float) V.next());
                    if (Float.isNaN(d) || Float.isInfinite(d)) {
                        internalErrorReport(3002, "idRawValue:" + str + ", key:" + entry.getKey() + ", value:" + d);
                    }
                }
                l.I(hashMap, entry.getKey(), a.b.M().z(entry.getValue()).y());
            } else {
                Logger.logV("PddReport.PMMReport", "removeNullValuePair, (" + entry.getKey() + "," + entry.getValue() + ")", "0");
            }
        }
        return hashMap;
    }

    private Map<String, String> a(Map<String, String> map, String str, boolean z) {
        HashMap hashMap = new HashMap();
        if (ac.c(map)) {
            return hashMap;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                String value = entry.getValue();
                int k = com.xunmeng.pinduoduo.pmm.a.a.a().k();
                if (l.m(value) >= k) {
                    value = i.b(value, 0, k);
                    final String str2 = "idRawValue:" + str + ", key:" + entry.getKey();
                    internalErrorReport(3001, str2);
                    if (com.aimi.android.common.build.a.f883a) {
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.BC).post("PMMReport#toast", new Runnable() { // from class: com.xunmeng.pinduoduo.pmm.PMMReport.4
                            @Override // java.lang.Runnable
                            public void run() {
                                Toast.makeText(NewBaseApplication.getContext(), "PMM value.length illegal, " + str2, 1).show();
                            }
                        });
                    }
                }
                String key = entry.getKey();
                if (z && !key.startsWith("custom_") && !l.R(key, "ab_tag") && !l.R(key, "pageSn") && !l.R(key, "pagePath") && !l.R(key, "pageDomain")) {
                    key = "custom_" + key;
                }
                l.I(hashMap, key, value);
            } else {
                Logger.logV("PddReport.PMMReport", "removeNullValuePair, (" + entry.getKey() + "," + entry.getValue() + ")", "0");
            }
        }
        return hashMap;
    }

    private void b(b bVar) {
        IPMMInterceptor value;
        try {
            PMMReportType pMMReportType = bVar.f2611a;
            if ((pMMReportType == PMMReportType.CUSTOM_REPORT || pMMReportType == PMMReportType.CUSTOM_ERROR_REPORT) && !ac.c(this.interceptors)) {
                for (Map.Entry<PMMInterceptorType, IPMMInterceptor> entry : this.interceptors.entrySet()) {
                    if (com.xunmeng.pinduoduo.pmm.a.a.a().r(entry.getKey()) && (value = entry.getValue()) != null) {
                        value.intercept(bVar);
                    }
                }
            }
        } catch (Throwable th) {
            Logger.logE("PddReport.PMMReport", "interceptPMMReport throw:" + l.r(th), "0");
        }
    }

    private byte[] b(com.xunmeng.core.track.api.pmm.params.scene.b bVar) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventType", bVar.f2614a.getEventType());
        jSONObject.put("msg", (Object) null);
        if (bVar.b == null) {
            str = UUID.randomUUID().toString();
        } else {
            str = bVar.b;
        }
        jSONObject.put("traceId", str);
        jSONObject.put("payload", new JSONObject(bVar.c()).put("extraInfo", new JSONObject(c(bVar))).toString());
        return jSONObject.toString().getBytes();
    }

    private Map<String, Object> c(com.xunmeng.core.track.api.pmm.params.scene.b bVar) {
        String str;
        HashMap hashMap = new HashMap();
        if (bVar.b == null) {
            str = UUID.randomUUID().toString();
        } else {
            str = bVar.b;
        }
        l.I(hashMap, "id", str);
        l.I(hashMap, "eventType", bVar.f2614a.getEventType());
        l.I(hashMap, GroupMemberFTSPO.UID, getUid());
        l.I(hashMap, "deviceId", getPid());
        l.I(hashMap, "androidId", getDid());
        l.I(hashMap, "appVersion", com.aimi.android.common.build.a.h);
        l.I(hashMap, "appId", Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.a(getAppID())));
        l.I(hashMap, "bizSide", getBizSide());
        l.I(hashMap, "osVer", Build.VERSION.RELEASE);
        l.I(hashMap, "platform", "ANDROID");
        l.I(hashMap, "brand", Build.BRAND);
        l.I(hashMap, "manufacture", Build.MANUFACTURER);
        l.I(hashMap, "model", Build.MODEL);
        l.I(hashMap, "eventTime", Long.valueOf(TimeStamp.getRealLocalTimeV2()));
        l.I(hashMap, "reportTime", Long.valueOf(TimeStamp.getRealLocalTimeV2()));
        a().d(hashMap);
        return hashMap;
    }

    public static PMMReport getInstance() {
        if (instance == null) {
            instance = InnerClass.INSTANCE;
        }
        return instance;
    }

    public void a(b bVar, boolean z) {
        boolean z2;
        String str = bVar.b;
        PMMReportType pMMReportType = bVar.f2611a;
        if (pMMReportType == null) {
            return;
        }
        if (pMMReportType == PMMReportType.API_REPORT && ApiReportFilter.b(str)) {
            Logger.logI("PddReport.PMMReport", "apiReport but url is filtered, url: " + str, "0");
            return;
        }
        int category = pMMReportType.getCategory();
        int type = pMMReportType.getType();
        try {
            Pair<Boolean, Integer> a2 = a(type, a(bVar), bVar.m);
            if (!((Boolean) a2.first).booleanValue()) {
                Logger.logV(com.pushsdk.a.d, "\u0005\u00074oL\u0005\u0007%s\u0005\u0007%d", "0", str, a2.second);
                return;
            }
            Logger.logV(com.pushsdk.a.d, "\u0005\u00074oV\u0005\u0007%s\u0005\u0007%d", "0", str, a2.second);
            b(bVar);
            a.C0495a.C0497a J = a.C0495a.Z().z(category).A(type).C(bVar.c).J(((Integer) a2.second).intValue());
            if (!TextUtils.isEmpty(str)) {
                J.B(str);
            }
            J.D("network", String.valueOf(j.q()));
            if (bVar.j != 0) {
                J.D("pageSn", String.valueOf(bVar.j));
            }
            if (bVar.k != null) {
                J.D("pagePath", bVar.k);
            }
            if (bVar.l != null) {
                J.D("pageDomain", bVar.l);
            }
            Map<String, String> n = bVar.n();
            if (pMMReportType == PMMReportType.CUSTOM_REPORT) {
                z2 = true;
            } else {
                z2 = false;
            }
            J.E(a(n, str, z2));
            J.F(a(getSDKExtras(bVar), str, false));
            J.F(a(bVar.o(), str, false));
            J.H(a(bVar.p()));
            J.I(a(bVar.q(), str));
            String str2 = bVar.h;
            String str3 = bVar.i;
            String path = bVar.f2611a.getPath();
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                path = a(a(path, "app", str2), "biz_side", str3);
            }
            if (z && com.xunmeng.pinduoduo.pmm.a.a.a().n(bVar.b) && isAppOnBackground()) {
                path = a(path, "background_allow", String.valueOf(true));
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074pl\u0005\u0007%s\u0005\u0007%s", "0", str, path);
            }
            if (bVar.e && (pMMReportType == PMMReportType.API_REPORT || pMMReportType.getCategory() == 3)) {
                path = a(path, "p", "6");
            }
            String host = getHost();
            if (!TextUtils.isEmpty(host)) {
                path = host + path;
            }
            a(path, J.y(), bVar.d);
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074pm\u0005\u0007%s\u0005\u0007%s", "0", th.toString(), str);
            internalErrorReport(1001, th.toString() + ", id:" + str);
        }
    }

    public void a(com.xunmeng.core.track.api.pmm.params.scene.b bVar) {
        try {
            String eventType = bVar.f2614a.getEventType();
            Pair<Boolean, Integer> c = com.xunmeng.pinduoduo.pmm.sampling.c.a().c(eventType, eventType, 10000);
            Logger.logV(com.pushsdk.a.d, "\u0005\u00074qa\u0005\u0007%s\u0005\u0007%b", "0", bVar.toString(), c.first);
            if (!((Boolean) c.first).booleanValue() || !com.xunmeng.pinduoduo.pmm.b.a.d().f()) {
                return;
            }
            String path = bVar.f2614a.getPath();
            String host = getHost();
            if (!TextUtils.isEmpty(host)) {
                path = host + path;
            }
            CmtReporter.cmtByteDataCollect(path, b(bVar));
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074qG\u0005\u0007%s", "0", l.r(th));
        }
    }

    public Map<String, String> getCustomReportSDKExtras() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "logId", UUID.randomUUID().toString());
        a().c(hashMap);
        return hashMap;
    }

    public Map<String, String> getErrorReportSDKExtras() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "logId", UUID.randomUUID().toString());
        a().e(hashMap);
        return hashMap;
    }

    public int getRandom(long j) {
        int nextInt = new Random((int) j).nextInt() % Integer.MAX_VALUE;
        if (nextInt < 1000000000) {
            return nextInt + 1000000000;
        }
        return nextInt;
    }

    public Map<String, String> getSDKExtras(b bVar) {
        if (bVar.e) {
            return null;
        }
        if (bVar.f2611a == PMMReportType.CUSTOM_REPORT) {
            return getCustomReportSDKExtras();
        }
        if (bVar.f2611a.getCategory() != 5) {
            return null;
        }
        return getErrorReportSDKExtras();
    }

    public void internalErrorReport(int i, String str) {
        errorReport(new ErrorReportParams.a().q(30093).o(i).p(str).F());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008a A[Catch: InvalidProtocolBufferException -> 0x00d4, all -> 0x015f, TryCatch #0 {InvalidProtocolBufferException -> 0x00d4, blocks: (B:17:0x0048, B:19:0x0058, B:21:0x006a, B:31:0x008a, B:32:0x00b8, B:24:0x007e, B:26:0x0082), top: B:56:0x0048, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8 A[Catch: InvalidProtocolBufferException -> 0x00d4, all -> 0x015f, TRY_LEAVE, TryCatch #0 {InvalidProtocolBufferException -> 0x00d4, blocks: (B:17:0x0048, B:19:0x0058, B:21:0x006a, B:31:0x008a, B:32:0x00b8, B:24:0x007e, B:26:0x0082), top: B:56:0x0048, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<java.lang.Object, java.lang.String> makeReportData(java.lang.String r22, java.nio.ByteBuffer[] r23, int r24, long r25, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.pmm.PMMReport.makeReportData(java.lang.String, java.nio.ByteBuffer[], int, long, java.lang.String):android.util.Pair");
    }

    public Pair<Object, String> makeSceneReportData(String str, ByteBuffer[] byteBufferArr, long j, String str2) {
        JSONArray jSONArray = new JSONArray();
        for (ByteBuffer byteBuffer : byteBufferArr) {
            try {
                jSONArray.put(new JSONObject(new String(byteBuffer.array())));
            } catch (Throwable th) {
                ThrowableExtension.printStackTrace(th);
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074qH\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", str, Long.valueOf(j), str2, Integer.valueOf(byteBufferArr.length), jSONArray);
        if (jSONArray.length() == 0) {
            return null;
        }
        return new Pair<>(jSONArray.toString(), null);
    }

    public void registerPMMInterceptor(PMMInterceptorType pMMInterceptorType, IPMMInterceptor iPMMInterceptor) {
        if (pMMInterceptorType != null && pMMInterceptorType != null) {
            l.I(this.interceptors, pMMInterceptorType, iPMMInterceptor);
            Logger.logI("PddReport.PMMReport", "registerPMMInterceptor, interceptorType:" + pMMInterceptorType, "0");
        }
    }

    public void report(final b bVar, final boolean z) {
        if (bVar != null && bVar.f2611a != null) {
            PddHandler shareHandler = HandlerBuilder.shareHandler(ThreadBiz.BC);
            shareHandler.post("PMMReport#report", bVar.f2611a.getType() + "#" + bVar.b, new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.pmm.PMMReport.1
                @Override // java.lang.Runnable
                public void run() {
                    PMMReport.this.a(bVar, z);
                }

                @Override // com.xunmeng.pinduoduo.threadpool.an
                public String getSubName() {
                    return ao.a(this);
                }

                @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                public boolean isNoLog() {
                    return z.a(this);
                }
            });
        }
    }

    public void sceneReport(final com.xunmeng.core.track.api.pmm.params.scene.b bVar) {
        if (bVar == null) {
            return;
        }
        HandlerBuilder.shareHandler(ThreadBiz.BC).post("PMMReport#report", bVar.f2614a.getEventType(), new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.pmm.PMMReport.2
            @Override // java.lang.Runnable
            public void run() {
                PMMReport.this.a(bVar);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public String getSubName() {
                return ao.a(this);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
            public boolean isNoLog() {
                return z.a(this);
            }
        });
    }

    public void unRegisterPMMInterceptor(PMMInterceptorType pMMInterceptorType) {
        this.interceptors.remove(pMMInterceptorType);
        Logger.logI("PddReport.PMMReport", "unRegisterPMMInterceptor, interceptorType:" + pMMInterceptorType, "0");
    }

    public void updateCommonTags() {
        if (this.p.isEmpty()) {
            l.I(this.p, "m", Build.MODEL);
            l.I(this.p, "d", com.xunmeng.pinduoduo.pmm.utils.b.a());
            l.I(this.p, "osV", com.xunmeng.pinduoduo.pmm.utils.b.b());
            l.I(this.p, "p", a().n());
            l.I(this.p, "releaseOsVersion", Build.VERSION.RELEASE);
            l.I(this.p, "brand", Build.BRAND);
            try {
                a().b(this.p);
            } catch (NullPointerException unused) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074rq", "0");
            }
        }
        l.I(this.p, GroupMemberFTSPO.UID, StringUtil.getNonNullString(getUid()));
        l.I(this.p, "pid", StringUtil.getNonNullString(getPid()));
        l.I(this.p, "did", StringUtil.getNonNullString(getDid()));
    }

    private PMMReport() {
        this.p = new ConcurrentHashMap();
        this.interceptors = new ConcurrentHashMap();
        _initRouter();
    }

    /* synthetic */ PMMReport(AnonymousClass1 anonymousClass1) {
        this();
        _initRouter();
    }

    private Pair<Boolean, Integer> a(int i, String str, int i2) {
        return com.xunmeng.pinduoduo.pmm.sampling.c.a().c(String.valueOf(i), str, i2);
    }

    private void a(String str, final a.C0495a c0495a, boolean z) {
        if (a() == r) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074qI", "0");
        } else if (com.xunmeng.pinduoduo.pmm.b.a.d().e()) {
            byte[] c = c0495a.c();
            if (c != null && c.length != 0) {
                if (c.length > 32768) {
                    a.d.C0500a a2 = a(getVersionCode(), str);
                    a2.F("reportStrategy", "size_limit");
                    a2.J(c0495a);
                    sendRequest(str, com.xunmeng.pinduoduo.basekit.util.j.a(a2.y().c()), c0495a.N());
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00074qK\u0005\u0007%s\u0005\u0007%s", "0", str, c0495a.N());
                    internalErrorReport(1002, "data too large, id:" + c0495a.N());
                    if (com.aimi.android.common.build.a.f883a) {
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.BC).post("PMMReport#toast", new Runnable() { // from class: com.xunmeng.pinduoduo.pmm.PMMReport.3
                            @Override // java.lang.Runnable
                            public void run() {
                                Toast.makeText(NewBaseApplication.getContext(), "PMM data.length > 32KB, id:" + c0495a.N(), 1).show();
                            }
                        });
                        return;
                    }
                    return;
                } else if (z) {
                    try {
                        CmtReporter.cmtByteDataCollectRapidly(str, c);
                        return;
                    } catch (UnsatisfiedLinkError e) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074qQ\u0005\u0007%s", "0", Log.getStackTraceString(e));
                        CmtReporter.cmtByteDataCollectRapidly(str, c);
                        return;
                    }
                } else {
                    try {
                        CmtReporter.cmtByteDataCollect(str, c);
                        return;
                    } catch (UnsatisfiedLinkError e2) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074ro\u0005\u0007%s", "0", Log.getStackTraceString(e2));
                        CmtReporter.cmtByteDataCollect(str, c);
                        return;
                    }
                }
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074qJ\u0005\u0007%s\u0005\u0007%s", "0", str, c0495a.N());
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074rp\u0005\u0007%s", "0", c0495a.N());
            if (AbTest.instance().isFlowControl("ab_enable_downgrade_so_load_failed_5840", false)) {
                a.d.C0500a a3 = a(getVersionCode(), str);
                a3.F("reportStrategy", "soLoadFailed");
                a3.J(c0495a);
                sendRequest(str, com.xunmeng.pinduoduo.basekit.util.j.a(a3.y().c()), c0495a.N());
            }
        }
    }

    public String getAppID() {
        return a().f();
    }

    public String getBizSide() {
        return a().g();
    }

    public String getDid() {
        return a().j();
    }

    public String getHost() {
        return a().o();
    }

    public String getPid() {
        return a().h();
    }

    public c getSoLoader() {
        c a2 = a().a();
        if (a2 == null) {
            return c.c;
        }
        return a2;
    }

    public String getUid() {
        return a().i();
    }

    public int getVersionCode() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.a(a().m());
    }

    public boolean isAppOnBackground() {
        return a().l();
    }

    @Override // com.xunmeng.core.track.api.pmm.a
    public boolean isHitSampling(PMMReportType pMMReportType, long j) {
        return isHitSampling(pMMReportType, String.valueOf(j));
    }

    @Override // com.xunmeng.core.track.api.pmm.a
    public boolean isHitSampling(PMMReportType pMMReportType, String str) {
        return p.g((Boolean) a(pMMReportType.getType(), str, 10000).first);
    }

    public boolean isHtjEnv() {
        return a().k();
    }

    public boolean isPMMReportUrl(String str) {
        if (!TextUtils.isEmpty(str) && str.contains("/api/pmm")) {
            return true;
        }
        return false;
    }

    public void migratePMMCustomReportSync(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4, boolean z) {
        if (PMMTransferUtil.b(j)) {
            c.a p = new c.a().q(j).l(map).n(map2).o(map4).p(map3);
            if (z) {
                p.m();
            }
            a((b) p.v(), false);
        }
    }

    public void sendRequest(String str, byte[] bArr, String str2) {
        com.xunmeng.pinduoduo.pmm.request.b.b().j(str, bArr, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class InnerClass {
        static final PMMReport INSTANCE = new PMMReport(null);

        private InnerClass() {
        }
    }

    private void _initRouter() {
    }

    @Override // com.xunmeng.core.track.api.pmm.a
    public void apiReport(com.xunmeng.core.track.api.pmm.params.a aVar) {
        report(aVar);
    }

    @Override // com.xunmeng.core.track.api.pmm.a
    public void connAccessReport(com.xunmeng.core.track.api.pmm.params.scene.a aVar) {
        sceneReport(aVar);
    }

    @Override // com.xunmeng.core.track.api.pmm.a
    public void customReport(com.xunmeng.core.track.api.pmm.params.c cVar) {
        report(cVar);
    }

    @Override // com.xunmeng.core.track.api.pmm.a
    public void errorReport(ErrorReportParams errorReportParams) {
        report(errorReportParams);
    }

    public void initPMMReport(a aVar) {
        this.q = aVar;
    }

    @Override // com.xunmeng.core.track.api.pmm.a
    public void pageReport(PageReportParams pageReportParams) {
        report(pageReportParams);
    }

    @Override // com.xunmeng.core.track.api.pmm.a
    public void staticResourceReport(ResourceReportParams resourceReportParams) {
        report(resourceReportParams);
    }
}
