package com.xunmeng.pinduoduo.cmt_zeus;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.protobuf.InvalidProtocolBufferException;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basiccomponent.a.a;
import com.xunmeng.pinduoduo.basiccomponent.a.c;
import com.xunmeng.pinduoduo.cmt_zeus.interceptor.ZeusInterceptorType;
import com.xunmeng.pinduoduo.report.cmt.CmtReporter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static a p;
    private final ConcurrentHashMap<String, String> l;
    private final ConcurrentHashMap<String, String> m;
    private final ConcurrentHashMap<String, String> n;
    private InterfaceC0574a o;
    private final Map<ZeusInterceptorType, com.xunmeng.pinduoduo.cmt_zeus.interceptor.a> q;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.cmt_zeus.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0574a {
        Map<String, String> c();

        void d(ConcurrentHashMap<String, String> concurrentHashMap);

        void e(ConcurrentHashMap<String, String> concurrentHashMap);

        void f(ConcurrentHashMap<String, String> concurrentHashMap);

        Pair<Boolean, Integer> g(long j);

        Pair<Boolean, Integer> h(long j);

        Pair<Boolean, Integer> i(long j);

        long j();

        void k(long j, String str);

        boolean l();

        void m(String str, String str2, Object... objArr);

        void n(String str, String str2, Object... objArr);

        void o(String str, String str2, Object... objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        static final a f13359a = new a();
    }

    private void r(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4, boolean z) {
        s(j, map, map2, map3, map4, z, false);
    }

    public void d(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        r(j, map, map2, map3, map4, false);
    }

    public void e(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        s(j, map, map2, map3, map4, false, true);
    }

    public void f(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        r(j, map, map2, map3, map4, true);
    }

    public void g(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        t(j, map, map2, map3, map4, true);
    }

    public String k(String str) {
        int w = w(str, 0);
        return (w / 10000) + "." + ((w % 10000) / 100) + "." + (w % 100);
    }

    private String A(Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        return "tagsMap:" + map + ", strDataMap:" + map2 + ", floatDataMap:" + map3 + ", longDataMap:" + map4;
    }

    private Pair<Boolean, Integer> B(long j) {
        InterfaceC0574a interfaceC0574a = this.o;
        if (interfaceC0574a != null) {
            return interfaceC0574a.g(j);
        }
        return new Pair<>(true, 1);
    }

    private Pair<Boolean, Integer> C(long j) {
        InterfaceC0574a interfaceC0574a = this.o;
        if (interfaceC0574a != null) {
            return interfaceC0574a.h(j);
        }
        return new Pair<>(true, 1);
    }

    private Pair<Boolean, Integer> D(long j) {
        InterfaceC0574a interfaceC0574a = this.o;
        if (interfaceC0574a != null) {
            return interfaceC0574a.i(j);
        }
        return new Pair<>(true, 1);
    }

    private void E(String str, String str2, Object... objArr) {
        InterfaceC0574a interfaceC0574a = this.o;
        if (interfaceC0574a != null) {
            interfaceC0574a.m(str, str2, objArr);
        }
    }

    private void F(String str, String str2, Object... objArr) {
        InterfaceC0574a interfaceC0574a = this.o;
        if (interfaceC0574a != null) {
            interfaceC0574a.o(str, str2, objArr);
        }
    }

    private void G(String str, String str2, Object... objArr) {
        InterfaceC0574a interfaceC0574a = this.o;
        if (interfaceC0574a != null) {
            interfaceC0574a.n(str, str2, objArr);
        }
    }

    private void H(long j, String str) {
        InterfaceC0574a interfaceC0574a = this.o;
        if (interfaceC0574a != null) {
            interfaceC0574a.k(j, str);
        }
    }

    public static a b() {
        if (p == null) {
            p = b.f13359a;
        }
        return p;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0190 A[Catch: all -> 0x01d4, TRY_LEAVE, TryCatch #2 {all -> 0x01d4, blocks: (B:47:0x0113, B:49:0x0135, B:51:0x013b, B:53:0x0144, B:55:0x014a, B:57:0x0153, B:59:0x0159, B:60:0x0160, B:62:0x016d, B:64:0x0173, B:65:0x017a, B:67:0x0186, B:70:0x018a, B:72:0x0190), top: B:89:0x0113 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ac A[Catch: all -> 0x01d2, TryCatch #1 {all -> 0x01d2, blocks: (B:74:0x01a8, B:75:0x01ac, B:76:0x01b6), top: B:87:0x0184 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void s(long r19, java.util.Map<java.lang.String, java.lang.String> r21, java.util.Map<java.lang.String, java.lang.String> r22, java.util.Map<java.lang.String, java.lang.Float> r23, java.util.Map<java.lang.String, java.lang.Long> r24, boolean r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.cmt_zeus.a.s(long, java.util.Map, java.util.Map, java.util.Map, java.util.Map, boolean, boolean):void");
    }

    private void t(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4, boolean z) {
        int M;
        int M2;
        int M3;
        if (map2 == null && map3 == null && map4 == null) {
            F("PddReport.ZeusReport", "appConnectReportRapidly groupId:%d, strDataMap null and floatDataMap null and longDataMap null", Long.valueOf(j));
            return;
        }
        Object[] objArr = new Object[4];
        objArr[0] = Long.valueOf(j);
        if (map2 == null) {
            M = 0;
        } else {
            M = l.M(map2);
        }
        objArr[1] = Integer.valueOf(M);
        if (map3 == null) {
            M2 = 0;
        } else {
            M2 = l.M(map3);
        }
        objArr[2] = Integer.valueOf(M2);
        if (map4 == null) {
            M3 = 0;
        } else {
            M3 = l.M(map4);
        }
        objArr[3] = Integer.valueOf(M3);
        E("PddReport.ZeusReport", "appConnectReportRapidly groupId:%d, strDataMap.len:%d, floatDataMap.len:%d, longDataMap.len:%d", objArr);
        Pair<Boolean, Integer> D = D(j);
        if (!p.g((Boolean) D.first)) {
            E("PddReport.ZeusReport", "appConnectReportRapidly groupId:%d, restore ratio: %d, sampling miss", Long.valueOf(j), D.second);
            return;
        }
        E("PddReport.ZeusReport", "appConnectReportRapidly groupId:%d, restore ratio: %d, hit sampling", Long.valueOf(j), D.second);
        try {
            c.a.C0501a K = c.a.U().A(System.currentTimeMillis()).z(String.valueOf(j)).K(((Integer) D.second).intValue());
            if (map2 != null) {
                K.H(z(map2));
            }
            if (map3 != null) {
                K.E(z(map3));
            }
            if (map4 != null) {
                K.J(z(map4));
            }
            u(K, ((Integer) D.second).intValue(), false);
            if (map != null && !map.isEmpty()) {
                K.C(z(map));
            }
            byte[] c = K.y().c();
            if (c != null && c.length != 0) {
                if (c.length > 32768) {
                    F("PddReport.ZeusReport", "groupId:%d, pb serialize is too large, reportData: %s", Long.valueOf(j), A(map, map2, map3, map4));
                    H(j, "large_item_data");
                    return;
                }
                v("/ac.gif", c, z);
                return;
            }
            F("PddReport.ZeusReport", "groupId:%d, pb serialize is empty, reportData: %s", Long.valueOf(j), A(map, map2, map3, map4));
            H(j, "empty_item_data");
        } catch (Throwable th) {
            F("PddReport.ZeusReport", "groupId:%d pb serialize occur throwable, reportData: %s, stack: %s", Long.valueOf(j), A(map, map2, map3, map4), Log.getStackTraceString(th));
            H(j, "throwable_item_data");
        }
    }

    private void u(c.a.C0501a c0501a, int i, boolean z) {
        InterfaceC0574a interfaceC0574a = this.o;
        if (interfaceC0574a != null) {
            interfaceC0574a.d(this.m);
        }
        if (c0501a != null) {
            c0501a.F("logId", y());
            c0501a.I("ratio", i);
            InterfaceC0574a interfaceC0574a2 = this.o;
            if (interfaceC0574a2 != null) {
                c0501a.I("biz_svr_timestamp", interfaceC0574a2.j());
                c0501a.H(this.o.c());
            }
            if (!TextUtils.isEmpty((CharSequence) l.g(this.m, "app_version"))) {
                if (z) {
                    c0501a.F("app_version", (String) l.g(this.m, "app_version"));
                } else {
                    c0501a.B("app_version", (String) l.g(this.m, "app_version"));
                }
            }
            if (!TextUtils.isEmpty((CharSequence) l.g(this.m, "internal_version"))) {
                c0501a.F("internal_version", (String) l.g(this.m, "internal_version"));
            }
            if (!TextUtils.isEmpty((CharSequence) l.g(this.m, "appversionno"))) {
                c0501a.D("appversionno", w((String) l.g(this.m, "appversionno"), 0));
            }
            if (!TextUtils.isEmpty((CharSequence) l.g(this.m, "internal_no"))) {
                c0501a.F("internal_no", (String) l.g(this.m, "internal_no"));
            }
        }
    }

    private void v(String str, byte[] bArr, boolean z) {
        InterfaceC0574a interfaceC0574a = this.o;
        if (interfaceC0574a != null && interfaceC0574a.l()) {
            if (z) {
                try {
                    CmtReporter.cmtByteDataCollectRapidly(str, bArr);
                    return;
                } catch (UnsatisfiedLinkError e) {
                    F("PddReport.ZeusReport", "try once more, cmtByteDataCollectRapidly, e:%s", Log.getStackTraceString(e));
                    CmtReporter.cmtByteDataCollectRapidly(str, bArr);
                    return;
                }
            }
            try {
                CmtReporter.cmtByteDataCollect(str, bArr);
                return;
            } catch (UnsatisfiedLinkError e2) {
                F("PddReport.ZeusReport", "try once more, cmtByteDataCollect, e:%s", Log.getStackTraceString(e2));
                CmtReporter.cmtByteDataCollect(str, bArr);
                return;
            }
        }
        F("PddReport.ZeusReport", "cmt so load failed.", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private byte[] x(byte[] r8) {
        /*
            r7 = this;
            java.lang.String r0 = "zip occur exception, stackInfo: %s"
            java.lang.String r1 = "PddReport.ZeusReport"
            r2 = 0
            if (r8 != 0) goto L8
            return r2
        L8:
            r3 = 0
            r4 = 1
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r5.<init>()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            java.util.zip.GZIPOutputStream r6 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r6.write(r8)     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L53
            r6.finish()     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L53
            byte[] r2 = r5.toByteArray()     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L53
            r6.close()     // Catch: java.io.IOException -> L22
            goto L52
        L22:
            r8 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            r4[r3] = r8
            r7.F(r1, r0, r4)
            goto L52
        L2f:
            r8 = move-exception
            goto L35
        L31:
            r8 = move-exception
            goto L55
        L33:
            r8 = move-exception
            r6 = r2
        L35:
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L53
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)     // Catch: java.lang.Throwable -> L53
            r5[r3] = r8     // Catch: java.lang.Throwable -> L53
            r7.F(r1, r0, r5)     // Catch: java.lang.Throwable -> L53
            if (r6 == 0) goto L52
            r6.close()     // Catch: java.io.IOException -> L46
            goto L52
        L46:
            r8 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            r4[r3] = r8
            r7.F(r1, r0, r4)
        L52:
            return r2
        L53:
            r8 = move-exception
            r2 = r6
        L55:
            if (r2 == 0) goto L67
            r2.close()     // Catch: java.io.IOException -> L5b
            goto L67
        L5b:
            r2 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r2 = android.util.Log.getStackTraceString(r2)
            r4[r3] = r2
            r7.F(r1, r0, r4)
        L67:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.cmt_zeus.a.x(byte[]):byte[]");
    }

    private <K, V> Map<K, V> z(Map<K, V> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                l.I(hashMap, entry.getKey(), entry.getValue());
            } else {
                E("PddReport.ZeusReport", "removeNullValuePair, (" + entry.getKey() + "," + entry.getValue() + ")", new Object[0]);
            }
        }
        return hashMap;
    }

    public void a(ZeusInterceptorType zeusInterceptorType, com.xunmeng.pinduoduo.cmt_zeus.interceptor.a aVar) {
        if (zeusInterceptorType != null && aVar != null) {
            l.I(this.q, zeusInterceptorType, aVar);
            G("PddReport.ZeusReport", "registerZeusInterceptor, interceptorType:" + zeusInterceptorType, new Object[0]);
        }
    }

    public void c(ConcurrentHashMap<String, String> concurrentHashMap, InterfaceC0574a interfaceC0574a) {
        this.o = interfaceC0574a;
        if (concurrentHashMap != null) {
            String str = (String) l.g(concurrentHashMap, "app_version");
            if (!TextUtils.isEmpty(str)) {
                l.J(this.m, "app_version", str);
            }
            String str2 = (String) l.g(concurrentHashMap, "appversionno");
            if (!TextUtils.isEmpty(str2)) {
                l.J(this.m, "appversionno", str2);
            }
            String str3 = (String) l.g(concurrentHashMap, "internal_version");
            if (!TextUtils.isEmpty(str3)) {
                l.J(this.m, "internal_version", str3);
            }
            String str4 = (String) l.g(concurrentHashMap, "internal_no");
            if (!TextUtils.isEmpty(str4)) {
                l.J(this.m, "internal_no", str4);
            }
            String str5 = (String) l.g(concurrentHashMap, "os_version");
            if (!TextUtils.isEmpty(str5)) {
                l.J(this.l, "os_version", str5);
            }
            String str6 = (String) l.g(concurrentHashMap, "model");
            if (!TextUtils.isEmpty(str6)) {
                l.J(this.l, "model", str6);
            }
            String str7 = (String) l.g(concurrentHashMap, "brand");
            if (!TextUtils.isEmpty(str7)) {
                l.J(this.l, "brand", str7);
            }
            String str8 = (String) l.g(concurrentHashMap, "lite_mode");
            if (!TextUtils.isEmpty(str8)) {
                l.J(this.l, "lite_mode", str8);
            }
            String str9 = (String) l.g(concurrentHashMap, "patch_type");
            if (!TextUtils.isEmpty(str9)) {
                l.J(this.l, "patch_type", str9);
            }
            String str10 = (String) l.g(concurrentHashMap, "channel");
            if (!TextUtils.isEmpty(str10)) {
                l.J(this.l, "channel", str10);
            }
            String str11 = (String) l.g(concurrentHashMap, "volantis_subtype");
            if (!TextUtils.isEmpty(str11)) {
                l.J(this.l, "volantis_subtype", str11);
            }
        }
        l.J(this.l, "platform", "android");
    }

    public byte[] h(String str, ByteBuffer[] byteBufferArr, long j, String str2) {
        int i;
        int length;
        int length2;
        if (byteBufferArr != null && byteBufferArr.length != 0) {
            try {
                a.C0494a.C0496a O = a.C0494a.O();
                InterfaceC0574a interfaceC0574a = this.o;
                if (interfaceC0574a != null) {
                    interfaceC0574a.e(this.l);
                }
                O.B(this.l);
                InterfaceC0574a interfaceC0574a2 = this.o;
                if (interfaceC0574a2 != null) {
                    interfaceC0574a2.f(this.n);
                }
                O.D(z(this.n));
                if (str2 != null) {
                    O.C("reportStrategy", str2);
                }
                ArrayList arrayList = new ArrayList();
                for (ByteBuffer byteBuffer : byteBufferArr) {
                    try {
                        c.a T = c.a.T(byteBuffer.array());
                        arrayList.add(T.K() + "##" + T.P("logId", "empty"));
                        O.A(T);
                    } catch (InvalidProtocolBufferException unused) {
                        F("PddReport.ZeusReport", "makeReportData url:%s, buffer:%s", str, Arrays.toString(byteBuffer.array()));
                        H(1000L, "throwable_item_data");
                    }
                }
                G("PddReport.ZeusReport", "makeReportData, url:%s, requestId:%d, reportStrategy:%s, byteBuffers.len:%d, groupIds:%s", str, Long.valueOf(j), str2, Integer.valueOf(byteBufferArr.length), arrayList);
                if (O.z() == 0) {
                    i = 1;
                    try {
                        Object[] objArr = new Object[1];
                        objArr[0] = str;
                        F("PddReport.ZeusReport", "makeReportData url:%s, arrayBuilder.getDataCount() == 0", objArr);
                        H(1001L, "throwable_item_data");
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        Object[] objArr2 = new Object[i];
                        objArr2[0] = Log.getStackTraceString(th);
                        F("PddReport.ZeusReport", "makeReportData occur throwable:, stackInfo: %s", objArr2);
                        H(1002L, "throwable_item_data");
                        return null;
                    }
                }
                byte[] c = O.y().c();
                byte[] x = x(c);
                Object[] objArr3 = new Object[3];
                objArr3[0] = str;
                if (c == null) {
                    length = 0;
                } else {
                    length = c.length;
                }
                objArr3[1] = Integer.valueOf(length);
                if (x == null) {
                    length2 = 0;
                } else {
                    length2 = x.length;
                }
                objArr3[2] = Integer.valueOf(length2);
                E("PddReport.ZeusReport", "makeReportData url:%s, retByteBuf.len:%d, zip.len:%d", objArr3);
                return x;
            } catch (Throwable th2) {
                th = th2;
                i = 1;
                Object[] objArr22 = new Object[i];
                objArr22[0] = Log.getStackTraceString(th);
                F("PddReport.ZeusReport", "makeReportData occur throwable:, stackInfo: %s", objArr22);
                H(1002L, "throwable_item_data");
                return null;
            }
        }
        F("PddReport.ZeusReport", "makeReportData url:%s, byteBuffers empty", str);
        return null;
    }

    private a() {
        this.l = new ConcurrentHashMap<>();
        this.m = new ConcurrentHashMap<>();
        this.n = new ConcurrentHashMap<>();
        this.q = new ConcurrentHashMap();
    }

    private int w(String str, int i) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return i;
    }

    private String y() {
        return UUID.randomUUID().toString().replaceAll("-", com.pushsdk.a.d);
    }

    public boolean i(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.endsWith("/api/cmt/zeus");
    }

    public boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.endsWith("/ac.gif");
    }
}
