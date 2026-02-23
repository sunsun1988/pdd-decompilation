package com.xunmeng.pinduoduo.safemode;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.net_aop.NetAopImpl;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class u {
    public static void a(Context context, t tVar, String str, String str2) {
        JSONObject jSONObject;
        if (context != null && !TextUtils.isEmpty(str)) {
            if (tVar != null) {
                tVar.b();
            }
            HttpURLConnection httpURLConnection = null;
            try {
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) NetAopImpl.openConnection(new URL(str), "com.xunmeng.pinduoduo.safemode.d_0");
                    try {
                        httpURLConnection2.setRequestMethod("POST");
                        httpURLConnection2.setDoOutput(true);
                        httpURLConnection2.setRequestProperty(TitanApiRequest.CONTENT_TYPE, "application/json;charset=utf-8");
                        OutputStream outputStream = httpURLConnection2.getOutputStream();
                        outputStream.write(e(context).toString().getBytes());
                        outputStream.flush();
                        outputStream.close();
                        int responseCode = httpURLConnection2.getResponseCode();
                        Logger.logI("PDD.FixManager", str + " code " + responseCode, "0");
                        if (responseCode == 200) {
                            byte[] h = h(httpURLConnection2.getInputStream());
                            if (h == null) {
                                if (tVar != null) {
                                    tVar.e(false);
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                    return;
                                }
                                return;
                            }
                            JSONArray jSONArray = new JSONArray(new String(h));
                            if (jSONArray.length() > 0) {
                                jSONObject = (JSONObject) jSONArray.get(0);
                            } else {
                                jSONObject = new JSONObject();
                            }
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074J6\u0005\u0007%s", "0", jSONObject);
                            String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
                            String optString2 = jSONObject.optString("md5");
                            int optInt = jSONObject.optInt("type");
                            long optLong = jSONObject.optLong("patch_version");
                            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                                File e = ad.e(context);
                                File file = new File(e, optString2 + "_patch.apk");
                                if (file.exists() && TextUtils.equals(optString2, l.l(file))) {
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Jy", "0");
                                    o.e.z(context, optInt, optLong, file, optString2);
                                    if (tVar != null) {
                                        tVar.e(true);
                                    }
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                        return;
                                    }
                                    return;
                                }
                                g(optString, file, tVar);
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074JD\u0005\u0007%s\u0005\u0007%s", "0", file.getPath(), Boolean.valueOf(file.exists()));
                                if (TextUtils.equals(optString2, l.l(file))) {
                                    o.e.z(context, optInt, optLong, file, optString2);
                                    if (TextUtils.equals(str2, "safe_mode")) {
                                        ab.c(true);
                                    }
                                    if (tVar != null) {
                                        tVar.e(true);
                                    }
                                } else {
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074JE\u0005\u0007%s", "0", optString2);
                                    if (TextUtils.equals(str2, "safe_mode")) {
                                        ab.c(false);
                                    }
                                    if (tVar != null) {
                                        tVar.d();
                                    }
                                }
                            } else if (tVar != null) {
                                tVar.e(false);
                            }
                        } else if (tVar != null) {
                            tVar.e(false);
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        httpURLConnection = httpURLConnection2;
                        Logger.i("PDD.FixManager", com.xunmeng.pinduoduo.aop_defensor.l.s(e), e);
                        if (tVar != null) {
                            tVar.e(false);
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection = httpURLConnection2;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else if (tVar != null) {
            tVar.e(false);
        }
    }

    public static void b(Context context, t tVar, boolean z) {
        JSONObject d = d(context, "https://meta.pinduoduo.com/api/app/v1/upgrade");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074K6\u0005\u0007%s", "0", d);
        if (d == null) {
            if (tVar != null) {
                tVar.e(false);
                return;
            }
            return;
        }
        if (tVar != null) {
            tVar.b();
        }
        File c = c(context);
        String optString = d.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        String optString2 = d.optString("md5");
        if (com.xunmeng.pinduoduo.aop_defensor.l.G(c) && TextUtils.equals(optString2, l.l(c))) {
            if (tVar != null) {
                tVar.e(true);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kc", "0");
            return;
        }
        g(optString, c, tVar);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kd\u0005\u0007%s\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.H(c), Boolean.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.G(c)));
        if (TextUtils.equals(optString2, l.l(c))) {
            ab.d(true);
            if (tVar != null) {
                tVar.e(true);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ke", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kf\u0005\u0007%s", "0", optString2);
        ab.d(false);
        if (tVar != null) {
            tVar.d();
        }
    }

    public static File c(Context context) {
        return new File(com.xunmeng.pinduoduo.aop_defensor.l.E(context), "pdd_safe_upgrade.apk");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009c, code lost:
        if (r2 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ac, code lost:
        if (r2 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ae, code lost:
        r2.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b1, code lost:
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject d(android.content.Context r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "PDD.FixManager"
            r1 = 0
            if (r5 == 0) goto Lba
            boolean r2 = android.text.TextUtils.isEmpty(r6)
            if (r2 == 0) goto Ld
            goto Lba
        Ld:
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> La1 java.lang.Exception -> La3
            r2.<init>(r6)     // Catch: java.lang.Throwable -> La1 java.lang.Exception -> La3
            java.lang.String r3 = "com.xunmeng.pinduoduo.safemode.d_0"
            java.net.URLConnection r2 = com.xunmeng.pinduoduo.net_aop.NetAopImpl.openConnection(r2, r3)     // Catch: java.lang.Throwable -> La1 java.lang.Exception -> La3
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Throwable -> La1 java.lang.Exception -> La3
            java.lang.String r3 = "POST"
            r2.setRequestMethod(r3)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            r3 = 1
            r2.setDoOutput(r3)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            java.lang.String r3 = "Content-Type"
            java.lang.String r4 = "application/json;charset=utf-8"
            r2.setRequestProperty(r3, r4)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            java.io.OutputStream r3 = r2.getOutputStream()     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            org.json.JSONObject r5 = f(r5)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            byte[] r5 = r5.getBytes()     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            r3.write(r5)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            r3.flush()     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            r3.close()     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            int r5 = r2.getResponseCode()     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            r3.<init>()     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            r3.append(r6)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            java.lang.String r6 = " code "
            r3.append(r6)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            r3.append(r5)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            java.lang.String r3 = "0"
            com.xunmeng.core.log.Logger.logI(r0, r6, r3)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            r6 = 200(0xc8, float:2.8E-43)
            if (r5 != r6) goto L9c
            java.io.InputStream r5 = r2.getInputStream()     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            byte[] r5 = h(r5)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            if (r5 != 0) goto L74
            if (r2 == 0) goto L73
            r2.disconnect()
        L73:
            return r1
        L74:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            r3.<init>(r5)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            r6.<init>(r3)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            java.lang.String r5 = "url"
            java.lang.String r5 = r6.optString(r5)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            java.lang.String r3 = "md5"
            java.lang.String r3 = r6.optString(r3)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            if (r5 != 0) goto L9c
            boolean r5 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lb2
            if (r5 != 0) goto L9c
            if (r2 == 0) goto L9b
            r2.disconnect()
        L9b:
            return r6
        L9c:
            if (r2 == 0) goto Lb1
            goto Lae
        L9f:
            r5 = move-exception
            goto La5
        La1:
            r5 = move-exception
            goto Lb4
        La3:
            r5 = move-exception
            r2 = r1
        La5:
            java.lang.String r6 = com.xunmeng.pinduoduo.aop_defensor.l.s(r5)     // Catch: java.lang.Throwable -> Lb2
            com.xunmeng.core.log.Logger.i(r0, r6, r5)     // Catch: java.lang.Throwable -> Lb2
            if (r2 == 0) goto Lb1
        Lae:
            r2.disconnect()
        Lb1:
            return r1
        Lb2:
            r5 = move-exception
            r1 = r2
        Lb4:
            if (r1 == 0) goto Lb9
            r1.disconnect()
        Lb9:
            throw r5
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.safemode.u.d(android.content.Context, java.lang.String):org.json.JSONObject");
    }

    static JSONObject e(Context context) {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            Bundle bundle = l.j(context).metaData;
            jSONObject.put("sub_type", bundle.getString("volantis.subtype"));
            jSONObject.put("screen", l.g(context));
            jSONObject.put("build_no", com.aimi.android.common.build.a.g);
            String string = bundle.getString("KENIT_ID");
            if (!TextUtils.isEmpty(string) && string.startsWith("kenit_id_")) {
                string = string.replaceFirst("kenit_id_", com.pushsdk.a.d);
                jSONObject.put("commit_id", string);
            }
            jSONObject.put("version", com.aimi.android.common.build.a.h);
            jSONObject.put("appid", "com.xunmeng.pinduoduo");
            jSONObject.put("env", "prod");
            jSONObject.put("network", "wifi");
            jSONObject.put("operator", com.pushsdk.a.d);
            jSONObject.put("platform", "Android");
            jSONObject.put("manufacturer", Build.MANUFACTURER);
            jSONObject.put("apk_arch", ad.i(context));
            JSONArray jSONArray = new JSONArray();
            String str2 = com.aimi.android.common.build.a.i;
            String valueOf = String.valueOf(com.aimi.android.common.build.a.P);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("patch_type", String.valueOf(0));
            if (!"tinker".equals(str2)) {
                str = "0";
            } else {
                str = valueOf;
            }
            jSONObject2.put("patch_version", str);
            jSONObject2.put("commit_id", string);
            jSONArray.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("patch_type", String.valueOf(3));
            if (!"efix".equals(str2)) {
                valueOf = "0";
            }
            jSONObject3.put("patch_version", valueOf);
            jSONObject3.put("commit_id", string);
            jSONArray.put(jSONObject3);
            jSONObject.put("inner_pacth_list", jSONArray);
            jSONObject.put("device_id", l.i(context));
            jSONObject.put("brand", Build.MANUFACTURER);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("channel", "gw");
            jSONObject.put("os_version_code", Build.VERSION.SDK_INT);
            long j = 0;
            String string2 = bundle.getString("volantis.internalNo");
            if (!TextUtils.isEmpty(string2)) {
                j = Long.parseLong(string2.substring(0, string2.length() - 1));
            }
            jSONObject.put("internal_no", j);
            jSONObject.put("model", Build.MODEL);
        } catch (Exception e) {
            Logger.i("PDD.FixManager", com.xunmeng.pinduoduo.aop_defensor.l.s(e), e);
        }
        return jSONObject;
    }

    static JSONObject f(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sub_type", l.j(context).metaData.getString("volantis.subtype"));
            jSONObject.put("screen", l.g(context));
            jSONObject.put("build_no", 0);
            jSONObject.put("version", com.aimi.android.common.build.a.h);
            jSONObject.put("appid", "com.xunmeng.pinduoduo");
            jSONObject.put("env", "prod");
            jSONObject.put("manual", "1");
            jSONObject.put("network", "wifi");
            jSONObject.put("operator", com.pushsdk.a.d);
            jSONObject.put("platform", "Android");
            jSONObject.put("device_id", l.i(context));
            jSONObject.put("brand", Build.MANUFACTURER);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("channel", "gw");
            jSONObject.put("os_version_code", Build.VERSION.SDK_INT);
            ArrayList arrayList = new ArrayList();
            if (Build.VERSION.SDK_INT >= 21) {
                Collections.addAll(arrayList, Build.SUPPORTED_ABIS);
            }
            if (arrayList.size() == 0) {
                arrayList.add(Build.CPU_ABI);
                arrayList.add(Build.CPU_ABI2);
            }
            jSONObject.put("arch_list", new JSONArray((Collection) arrayList));
            jSONObject.put("internal_no", 0);
            jSONObject.put("model", Build.MODEL);
        } catch (Exception e) {
            Logger.i("PDD.FixManager", com.xunmeng.pinduoduo.aop_defensor.l.s(e), e);
        }
        return jSONObject;
    }

    public static void g(String str, File file, t tVar) {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) NetAopImpl.openConnection(new URL(str), "com.xunmeng.pinduoduo.safemode.d_0");
                try {
                    httpURLConnection2.setRequestMethod("GET");
                    httpURLConnection2.setDoInput(true);
                    httpURLConnection2.connect();
                    int responseCode = httpURLConnection2.getResponseCode();
                    Logger.logI("PDD.FixManager", str + " code " + responseCode, "0");
                    int contentLength = httpURLConnection2.getContentLength();
                    if (responseCode == 200) {
                        l.k(httpURLConnection2.getInputStream(), file, contentLength, tVar);
                    }
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                } catch (Exception e) {
                    e = e;
                    httpURLConnection = httpURLConnection2;
                    Logger.i("PDD.FixManager", com.xunmeng.pinduoduo.aop_defensor.l.s(e), e);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static byte[] h(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                try {
                    int read = bufferedInputStream.read(bArr);
                    if (read > 0) {
                        bufferedOutputStream.write(bArr, 0, read);
                    } else {
                        bufferedOutputStream.flush();
                        return byteArrayOutputStream.toByteArray();
                    }
                } catch (IOException e) {
                    ThrowableExtension.printStackTrace(e);
                    com.aimi.android.common.util.g.d(bufferedOutputStream);
                    com.aimi.android.common.util.g.d(bufferedInputStream);
                    return null;
                }
            } finally {
                com.aimi.android.common.util.g.d(bufferedOutputStream);
                com.aimi.android.common.util.g.d(bufferedInputStream);
            }
        }
    }
}
