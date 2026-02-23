package com.xunmeng.pinduoduo.apm.common.d;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.protocol.BaseReportInfo;
import com.xunmeng.pinduoduo.apm.common.protocol.EventType;
import com.xunmeng.pinduoduo.apm.common.protocol.h;
import com.xunmeng.pinduoduo.apm.common.utils.g;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static long f6543a = 604800;
    private static volatile boolean g;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01c0 A[Catch: IOException -> 0x01dc, TRY_ENTER, TRY_LEAVE, TryCatch #8 {IOException -> 0x01dc, blocks: (B:50:0x01c0, B:36:0x00d5, B:40:0x017d, B:42:0x0196, B:48:0x01bb, B:43:0x019a, B:45:0x01b3, B:47:0x01b8), top: B:81:0x00d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(org.json.JSONObject r19, com.xunmeng.pinduoduo.apm.common.b.e r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.common.d.b.b(org.json.JSONObject, com.xunmeng.pinduoduo.apm.common.b.e, boolean):void");
    }

    public static String c(InputStream inputStream) {
        if (inputStream == null) {
            return com.pushsdk.a.d;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.close();
                    inputStream.close();
                    return new String(byteArrayOutputStream.toByteArray());
                }
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    private static void i(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("reject_host_paths");
            if (optJSONObject == null) {
                return;
            }
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                long optLong = optJSONObject.optLong(next);
                long j = f6543a;
                if (optLong >= j) {
                    optLong = j;
                }
                optJSONObject.put(next, optLong + (com.xunmeng.pinduoduo.apm.common.c.h().o().Y() / 1000));
            }
            com.xunmeng.pinduoduo.apm.common.c.h().x().edit().putString("reject_host_paths", optJSONObject.toString()).commit();
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.j("Papm.Uploader.Wrapper", com.pushsdk.a.d, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ec A[Catch: IOException -> 0x00fc, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x00fc, blocks: (B:24:0x00ec, B:31:0x00f8), top: B:47:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.common.d.b.d(java.lang.String):void");
    }

    public static void e(String str, EventType eventType, Map<String, String> map) {
        d(g.f(BaseReportInfo.a.b().c("UPDATE").e(UUID.randomUUID().toString().replace("-", com.pushsdk.a.d)).d(g.f(h.a.b().c(str).d(eventType.name()).e(map).f())).f()));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f4 A[Catch: IOException -> 0x010c, TRY_ENTER, TRY_LEAVE, TryCatch #5 {IOException -> 0x010c, blocks: (B:30:0x00f4, B:40:0x0108), top: B:62:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.common.d.b.f(java.lang.String):void");
    }

    private static long h(String str) {
        String Q = l.Q(com.xunmeng.pinduoduo.apm.common.c.h().x(), "reject_host_paths", com.pushsdk.a.d);
        if (TextUtils.isEmpty(Q)) {
            return -1L;
        }
        try {
            JSONObject jSONObject = new JSONObject(Q);
            URL url = new URL(str);
            return jSONObject.optLong(url.getHost() + url.getPath(), -1L);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.j("Papm.Uploader.Wrapper", com.pushsdk.a.d, th);
            return -1L;
        }
    }

    private static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!str.startsWith("https")) {
            return str;
        }
        return str.replaceFirst("https", "http");
    }

    private static boolean k() {
        if (com.xunmeng.pinduoduo.apm.common.c.h().o() != null && com.xunmeng.pinduoduo.apm.common.c.h().o().F()) {
            if (g) {
                com.xunmeng.pinduoduo.apm.common.b.g("Papm.Uploader.Wrapper", "ssl parse error happened before.");
                return true;
            }
            long j = com.xunmeng.pinduoduo.apm.common.c.h().x().getLong("papm_sp_ssl_parse_error_time", -1L);
            if (j <= 0 || System.currentTimeMillis() - j >= 86400000) {
                return false;
            }
            g = true;
            com.xunmeng.pinduoduo.apm.common.b.g("Papm.Uploader.Wrapper", "ssl parse error happened before.");
            return true;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Uploader.Wrapper", "not enable ssl parse error check.");
        return false;
    }

    private static boolean l(String str) {
        if (com.xunmeng.pinduoduo.apm.common.c.h().o() != null && com.xunmeng.pinduoduo.apm.common.c.h().o().F()) {
            if (k()) {
                return true;
            }
            if (TextUtils.isEmpty(str) || !str.contains("CertificateExtensions.parseExtension")) {
                return false;
            }
            g = true;
            com.xunmeng.pinduoduo.apm.common.c.h().x().edit().putLong("papm_sp_ssl_parse_error_time", System.currentTimeMillis()).commit();
            com.xunmeng.pinduoduo.apm.common.b.g("Papm.Uploader.Wrapper", "find ssl parse error!");
            return true;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Uploader.Wrapper", "not enable ssl parse error check.");
        return false;
    }
}
