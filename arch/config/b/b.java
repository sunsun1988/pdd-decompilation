package com.xunmeng.pinduoduo.arch.config.b;

import android.app.PddActivityThread;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.config.b.f;
import com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker;
import com.xunmeng.pinduoduo.arch.config.internal.c;
import com.xunmeng.pinduoduo.arch.config.internal.util.k;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.net_aop.NetAopImpl;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b implements f<ABExpWorker.a> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8132a;
    com.xunmeng.pinduoduo.arch.foundation.a.e<String> b;
    List<String> e;
    long f;
    boolean g;
    long h;
    c.a i;
    HttpURLConnection j;

    @Override // com.xunmeng.pinduoduo.arch.config.b.f
    public void d() {
        HttpURLConnection httpURLConnection;
        if (!com.android.efix.d.c(new Object[0], this, f8132a, false, 20914).f1422a && (httpURLConnection = this.j) != null) {
            httpURLConnection.disconnect();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072TG", "0");
        }
    }

    private String k() {
        boolean z;
        String f;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8132a, false, 20916);
        if (c.f1422a) {
            return (String) c.b;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            xmg.mobilebase.a.a.d.a a2 = xmg.mobilebase.a.a.d.c.a();
            jSONObject.put("version", com.aimi.android.common.build.a.g).put("brand", Build.BRAND).put("model", Build.MODEL).put("platform", "Android").put("os_version", Build.VERSION.RELEASE).put("os_version_code", String.valueOf(Build.VERSION.SDK_INT)).put("appid", PddActivityThread.currentApplication().getApplicationContext().getPackageName()).put("device_id", a2.a()).put("build_no", a2.b()).put("version", a2.c()).put("sub_type", a2.d()).put("internal_no", a2.e()).put("operator", a2.f()).put("network", a2.g()).put("app_key", this.b.get()).put("exp_ver", this.f).put("support_encrypt", true).put("apk_arch", m.d().m()).put("runtime_arch", m.d().n()).put("channel", m.d().p());
            if (!this.g) {
                long j = this.h;
                if (j != 0) {
                    jSONObject.put("cfg_ver", j);
                }
            }
            if (!com.xunmeng.pinduoduo.arch.config.internal.d.b().h("ab_exp_update_flag", false) && this.i.h().F()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                jSONObject.put("digest", com.pushsdk.a.d);
                f = com.pushsdk.a.d;
            } else {
                f = com.xunmeng.pinduoduo.arch.config.internal.d.b().f("exp_ab_digest", com.pushsdk.a.d);
                jSONObject.put("digest", f);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Vv\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(this.f), f);
            List<String> list = this.e;
            if (list != null && list.size() > 0) {
                com.google.gson.g gVar = new com.google.gson.g();
                for (String str : this.e) {
                    gVar.c(str);
                }
                jSONObject.put("force_update_keys", gVar);
            }
            for (Map.Entry<String, String> entry : k.b().entrySet()) {
                if (entry != null) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            Map<String, String> q = m.d().q();
            if (q != null && !q.isEmpty()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072VB\u0005\u0007%s", "0", q);
                for (Map.Entry<String, String> entry2 : q.entrySet()) {
                    String key = entry2.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        jSONObject.put(key, entry2.getValue());
                    }
                }
            }
        } catch (Exception e) {
            Logger.e("PinRC.AbExpSystemCall", "generate api body error!", e);
        }
        return jSONObject.toString();
    }

    @Override // com.xunmeng.pinduoduo.arch.config.b.f
    public void c(f.a<ABExpWorker.a> aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f8132a, false, 20908).f1422a) {
            return;
        }
        OutputStream outputStream = null;
        try {
            try {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) NetAopImpl.openConnection(new URL("https://meta.pinduoduo.com/api/app/v2/experiment"), "com.xunmeng.pinduoduo.arch.config.b.b_0");
                    this.j = httpURLConnection;
                    httpURLConnection.setRequestMethod("POST");
                    this.j.setConnectTimeout(5000);
                    this.j.setReadTimeout(5000);
                    this.j.setDoOutput(true);
                    this.j.setDoInput(true);
                    this.j.setUseCaches(false);
                    this.j.setInstanceFollowRedirects(true);
                    this.j.setRequestProperty(TitanApiRequest.CONTENT_TYPE, "application/json;charset=UTF-8");
                    Map<String, String> r = m.d().r();
                    if (r != null && !r.isEmpty()) {
                        for (Map.Entry<String, String> entry : r.entrySet()) {
                            if (entry.getKey() != null && entry.getValue() != null) {
                                this.j.setRequestProperty(entry.getKey(), entry.getValue());
                            }
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072RA\u0005\u0007%s", "0", Integer.valueOf(r.size()));
                    }
                    this.j.connect();
                    OutputStream outputStream2 = this.j.getOutputStream();
                    try {
                        outputStream2.write(k().getBytes());
                        int responseCode = this.j.getResponseCode();
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072RU\u0005\u0007%s", "0", Integer.valueOf(responseCode));
                        if (responseCode == 200) {
                            byte[] M = com.xunmeng.pinduoduo.arch.config.e.a.M(this.j.getInputStream());
                            if (M == null) {
                                aVar.b(new IOException("response code is 200, but responseBody is null"));
                            }
                            String str = new String(M);
                            aVar.a(new g<>((ABExpWorker.a) com.xunmeng.pinduoduo.arch.config.internal.util.a.c(str, ABExpWorker.a.class), true, str, null));
                        } else {
                            aVar.b(new IOException("response code is " + responseCode));
                        }
                        if (outputStream2 != null) {
                            outputStream2.flush();
                            outputStream2.close();
                        }
                        HttpURLConnection httpURLConnection2 = this.j;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (Exception e) {
                        e = e;
                        outputStream = outputStream2;
                        Logger.e("PinRC.AbExpSystemCall", "exception", e);
                        aVar.b(new IOException(e.getMessage()));
                        if (outputStream != null) {
                            outputStream.flush();
                            outputStream.close();
                        }
                        HttpURLConnection httpURLConnection3 = this.j;
                        if (httpURLConnection3 != null) {
                            httpURLConnection3.disconnect();
                        }
                    } catch (Throwable th) {
                        th = th;
                        outputStream = outputStream2;
                        if (outputStream != null) {
                            try {
                                outputStream.flush();
                                outputStream.close();
                            } catch (Exception e2) {
                                Logger.e("PinRC.AbExpSystemCall", "close stream error!", e2);
                                throw th;
                            }
                        }
                        HttpURLConnection httpURLConnection4 = this.j;
                        if (httpURLConnection4 != null) {
                            httpURLConnection4.disconnect();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            Logger.e("PinRC.AbExpSystemCall", "close stream error!", e4);
        }
    }

    public b(com.xunmeng.pinduoduo.arch.foundation.a.e<String> eVar, List<String> list, long j, boolean z, long j2, c.a aVar) {
        this.b = eVar;
        this.e = list;
        this.f = j;
        this.g = z;
        this.h = j2;
        this.i = aVar;
    }
}
