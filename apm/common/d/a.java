package com.xunmeng.pinduoduo.apm.common.d;

import android.os.Build;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.protobuf.InvalidProtocolBufferException;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.a.a;
import com.xunmeng.pinduoduo.apm.common.a.c;
import com.xunmeng.pinduoduo.apm.common.b.g;
import com.xunmeng.pinduoduo.apm.common.utils.k;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.net_aop.NetAopImpl;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static byte[] f(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                a.C0358a.C0359a M = a.C0358a.M();
                try {
                    M.A(c.a.Q(bArr));
                } catch (InvalidProtocolBufferException unused) {
                }
                if (M.z() == 0) {
                    return null;
                }
                return g(M.y().c());
            } catch (Throwable unused2) {
                return null;
            }
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.TrackerWrapper", "makeReportData buffer is empty.");
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0025, code lost:
        if (r2 == null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] g(byte[] r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            r1.<init>()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            r2.write(r3)     // Catch: java.io.IOException -> L1c java.lang.Throwable -> L29
            r2.finish()     // Catch: java.io.IOException -> L1c java.lang.Throwable -> L29
            byte[] r0 = r1.toByteArray()     // Catch: java.io.IOException -> L1c java.lang.Throwable -> L29
        L18:
            r2.close()     // Catch: java.io.IOException -> L28
            goto L28
        L1c:
            r3 = move-exception
            goto L22
        L1e:
            r3 = move-exception
            goto L2b
        L20:
            r3 = move-exception
            r2 = r0
        L22:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r3)     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L28
            goto L18
        L28:
            return r0
        L29:
            r3 = move-exception
            r0 = r2
        L2b:
            if (r0 == 0) goto L30
            r0.close()     // Catch: java.io.IOException -> L30
        L30:
            goto L32
        L31:
            throw r3
        L32:
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.common.d.a.g(byte[]):byte[]");
    }

    public static boolean c(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3) {
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.TrackerWrapper", "makeThunderDataAndUpload.");
        try {
            c.a.C0360a z = c.a.R().A(System.currentTimeMillis()).z(String.valueOf(j));
            if (map != null) {
                z.B(h(map));
            }
            if (map2 != null) {
                z.D(h(map2));
            }
            if (map3 != null) {
                z.C(h(map3));
            }
            byte[] c = z.y().c();
            if (c != null && c.length != 0) {
                if (c.length > 32768) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.TrackerWrapper", "groupId:" + j + ", pb serialize is too large");
                    return false;
                }
                return e(f(c));
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.TrackerWrapper", "groupId:" + j + ", pb serialize is empty");
            return false;
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.TrackerWrapper", "groupId:" + j + ", pb serialize occur throwable, throwable is " + th.toString());
            return false;
        }
    }

    public static boolean d(int i) {
        if (i >= 200 && i < 300) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.OutputStream] */
    private static boolean e(byte[] bArr) {
        OutputStream outputStream;
        ?? r0 = "Papm.TrackerWrapper";
        boolean z = false;
        if (bArr == null) {
            return false;
        }
        HttpURLConnection httpURLConnection = null;
        try {
        } catch (IOException e) {
            ThrowableExtension.printStackTrace(e);
        }
        try {
            try {
                com.xunmeng.pinduoduo.apm.common.c.h().n();
                String m = com.xunmeng.pinduoduo.apm.common.c.h().o().m();
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) NetAopImpl.openConnection(new URL("https://apm.pinduoduo.com/api/cmt/zeus"), "com.xunmeng.pinduoduo.apm.common.upload.TrackerWrapper");
                try {
                    httpURLConnection2.setConnectTimeout(10000);
                    httpURLConnection2.setReadTimeout(10000);
                    httpURLConnection2.setDoOutput(true);
                    httpURLConnection2.setDoInput(true);
                    httpURLConnection2.setUseCaches(false);
                    httpURLConnection2.setRequestMethod("POST");
                    httpURLConnection2.setInstanceFollowRedirects(true);
                    httpURLConnection2.addRequestProperty("platform", "android");
                    httpURLConnection2.addRequestProperty(TitanApiRequest.CONTENT_TYPE, TitanApiRequest.OCTET_STREAM);
                    httpURLConnection2.addRequestProperty("Content-Encoding", "gzip");
                    httpURLConnection2.addRequestProperty("User-Agent", m);
                    httpURLConnection2.connect();
                    outputStream = httpURLConnection2.getOutputStream();
                    outputStream.write(bArr);
                    int responseCode = httpURLConnection2.getResponseCode();
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.TrackerWrapper", "uploadPBData response code is:" + String.valueOf(responseCode));
                    if (d(responseCode)) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.TrackerWrapper", "uploadPBData success.");
                        z = true;
                    } else {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.TrackerWrapper", "uploadPBData fail.");
                    }
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                } catch (IOException e2) {
                    e = e2;
                    r0 = 0;
                    httpURLConnection = httpURLConnection2;
                    ThrowableExtension.printStackTrace(e);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (r0 != 0) {
                        r0.close();
                    }
                    return z;
                } catch (ArrayIndexOutOfBoundsException e3) {
                    e = e3;
                    r0 = 0;
                    httpURLConnection = httpURLConnection2;
                    ThrowableExtension.printStackTrace(e);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (r0 != 0) {
                        r0.close();
                    }
                    return z;
                } catch (Throwable th) {
                    th = th;
                    r0 = 0;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (r0 != 0) {
                        try {
                            r0.close();
                        } catch (IOException e4) {
                            ThrowableExtension.printStackTrace(e4);
                        }
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
                r0 = 0;
            } catch (ArrayIndexOutOfBoundsException e6) {
                e = e6;
                r0 = 0;
            } catch (Throwable th2) {
                th = th2;
                r0 = 0;
            }
            if (outputStream != null) {
                outputStream.close();
            }
            return z;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static <K, V> Map<K, V> h(Map<K, V> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                l.I(hashMap, entry.getKey(), entry.getValue());
            } else {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.TrackerWrapper", "removeNullValuePair, (" + entry.getKey() + "," + entry.getValue() + ")");
            }
        }
        return hashMap;
    }

    public static Map<String, String> a() {
        g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
        String b = o.b();
        String e = o.e();
        String a2 = o.a();
        String m = o.m();
        HashMap hashMap = new HashMap();
        l.I(hashMap, "app_id", a2);
        l.I(hashMap, "brand", com.xunmeng.pinduoduo.apm.common.utils.b.p());
        l.I(hashMap, "channel", e);
        l.I(hashMap, "cpu_arch", Build.CPU_ABI);
        l.I(hashMap, "manufacturer", Build.MANUFACTURER);
        l.I(hashMap, "model", o.n());
        l.I(hashMap, "network", k.e());
        l.I(hashMap, "os_version", Build.VERSION.RELEASE);
        l.I(hashMap, "rom", Build.DISPLAY);
        l.I(hashMap, "ua", m);
        l.I(hashMap, "app_version", b);
        l.I(hashMap, "internal_no", com.xunmeng.pinduoduo.apm.common.protocol.a.a().e());
        l.I(hashMap, "root_flag", String.valueOf(com.xunmeng.pinduoduo.apm.common.protocol.a.a().i()));
        l.I(hashMap, "device_id", com.xunmeng.pinduoduo.apm.common.protocol.a.a().h());
        l.I(hashMap, GroupMemberFTSPO.UID, o.k());
        return hashMap;
    }

    public static Map<String, String> b() {
        g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
        HashMap hashMap = new HashMap();
        if (o != null) {
            l.I(hashMap, "app_id", o.a());
            l.I(hashMap, "phone_type", o.n());
            l.I(hashMap, "primary_os_version", String.valueOf(Build.VERSION.SDK_INT));
        }
        return hashMap;
    }
}
