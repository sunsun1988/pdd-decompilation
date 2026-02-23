package com.xunmeng.pinduoduo.secure.c;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private byte[] c = {47, 112, 114, 111, 99, 47, 115, 101, 108, 102, 47, 109, 97, 112, 115};

    private String d(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return com.pushsdk.a.d;
        }
        String l = l.l(i.a(str, indexOf));
        if (l.contains(".so")) {
            return l;
        }
        if (l.contains(".jar")) {
            return l;
        }
        if (l.contains(".dex")) {
            return l;
        }
        if (l.contains(".zip")) {
            return l;
        }
        return l.contains(".apk") ? l : com.pushsdk.a.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00af, code lost:
        if (r4 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b1, code lost:
        r4.destroy();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b7, code lost:
        if (r4 == null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String f(int r10) {
        /*
            r9 = this;
            java.lang.String r0 = "UTF-8"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "/proc/"
            r1.append(r2)
            r1.append(r10)
            java.lang.String r10 = "/fd"
            r1.append(r10)
            java.lang.String r10 = r1.toString()
            java.lang.String r1 = "ls -l "
            java.io.File r2 = new java.io.File
            r2.<init>(r10)
            java.lang.String r10 = ""
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = 0
            java.lang.String r5 = "com.xunmeng.pinduoduo.secure.old.InfoAppendType5Old"
            java.lang.Process r1 = com.xunmeng.pinduoduo.sensitive_api.d.a.c(r1, r4, r2, r5)     // Catch: java.lang.Throwable -> Lad java.lang.Throwable -> Lb5
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> La5 java.lang.Throwable -> La9
            r5 = 26
            if (r2 < r5) goto L3b
            r5 = 300(0x12c, double:1.48E-321)
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MICROSECONDS     // Catch: java.lang.Throwable -> La5 java.lang.Throwable -> La9
            r1.waitFor(r5, r2)     // Catch: java.lang.Throwable -> La5 java.lang.Throwable -> La9
            goto L3e
        L3b:
            r1.waitFor()     // Catch: java.lang.Throwable -> La5 java.lang.Throwable -> La9
        L3e:
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> La5 java.lang.Throwable -> La9
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> La5 java.lang.Throwable -> La9
            java.io.InputStream r6 = r1.getInputStream()     // Catch: java.lang.Throwable -> La5 java.lang.Throwable -> La9
            r5.<init>(r6, r0)     // Catch: java.lang.Throwable -> La5 java.lang.Throwable -> La9
            r2.<init>(r5)     // Catch: java.lang.Throwable -> La5 java.lang.Throwable -> La9
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> La1 java.lang.Throwable -> La3
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> La1 java.lang.Throwable -> La3
            java.io.InputStream r7 = r1.getErrorStream()     // Catch: java.lang.Throwable -> La1 java.lang.Throwable -> La3
            r6.<init>(r7, r0)     // Catch: java.lang.Throwable -> La1 java.lang.Throwable -> La3
            r5.<init>(r6)     // Catch: java.lang.Throwable -> La1 java.lang.Throwable -> La3
            r0 = 0
            r4 = 1
            r6 = 1
        L5d:
            java.lang.String r7 = r2.readLine()     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            if (r7 == 0) goto L7c
            if (r6 == 0) goto L67
            r6 = 0
            goto L5d
        L67:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            r8.<init>()     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            r8.append(r10)     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            r8.append(r7)     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            java.lang.String r7 = "|"
            r8.append(r7)     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            java.lang.String r10 = r8.toString()     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            goto L5d
        L7c:
            java.lang.String r6 = r5.readLine()     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            if (r6 == 0) goto L86
            r3.append(r6)     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            goto L7c
        L86:
            java.lang.String r6 = "Pdd.IAT5"
            java.lang.String r7 = "getFdsOfProc: error %s"
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            r4[r0] = r3     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            com.xunmeng.pinduoduo.secure.d.e.h(r6, r7, r4)     // Catch: java.lang.Throwable -> La7 java.lang.Throwable -> Lab
            if (r1 == 0) goto L9a
            r1.destroy()
        L9a:
            com.xunmeng.pinduoduo.secure.d.c.a(r2)
            com.xunmeng.pinduoduo.secure.d.c.a(r5)
            return r10
        La1:
            r5 = r4
            goto La7
        La3:
            r5 = r4
            goto Lab
        La5:
            r2 = r4
            r5 = r2
        La7:
            r4 = r1
            goto Laf
        La9:
            r2 = r4
            r5 = r2
        Lab:
            r4 = r1
            goto Lb7
        Lad:
            r2 = r4
            r5 = r2
        Laf:
            if (r4 == 0) goto L9a
        Lb1:
            r4.destroy()
            goto L9a
        Lb5:
            r2 = r4
            r5 = r2
        Lb7:
            if (r4 == 0) goto L9a
            goto Lb1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.secure.c.a.f(int):java.lang.String");
    }

    public JSONObject a(Context context, Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!map.containsKey("version")) {
                jSONObject.put("version", 3);
            }
            for (String str : map.keySet()) {
                jSONObject.put(str, l.h(map, str));
            }
            jSONObject.put("process_maps", b());
            jSONObject.put("exist_flag", 0);
            jSONObject.put("xp_callback", com.pushsdk.a.d);
            jSONObject.put("xp_method_cache", com.pushsdk.a.d);
            jSONObject.put("cmdline", e("/proc/self/cmdline"));
            jSONObject.put("environ", e("/proc/self/environ"));
            jSONObject.put("fd", f(Process.myPid()));
            jSONObject.put("fingerprint", Build.FINGERPRINT);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String b() {
        String str;
        String str2 = com.pushsdk.a.d;
        try {
            str = new String(com.xunmeng.pinduoduo.secure.d.b.c(new String(this.c)));
        } catch (Exception unused) {
        }
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        String[] split = str.split("\\n");
        if (split != null && split.length != 0) {
            for (String str3 : split) {
                String d = d(str3);
                if (d.length() != 0 && !str2.contains(d)) {
                    str2 = str2 + d + "|";
                }
            }
        }
        return str2;
    }

    private String e(String str) {
        try {
            byte[] c = com.xunmeng.pinduoduo.secure.d.b.c(str);
            for (int i = 0; i < c.length; i++) {
                if (c[i] == 0) {
                    c[i] = 32;
                }
            }
            return new String(c);
        } catch (Exception unused) {
            return com.pushsdk.a.d;
        }
    }
}
