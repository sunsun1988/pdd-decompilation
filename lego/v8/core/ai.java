package com.xunmeng.pinduoduo.lego.v8.core;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ai implements a {
    private String A;
    private int B;
    private int C;
    private z D;
    public String o;
    private String x;
    private String y;
    private String z;
    private boolean E = false;
    private boolean F = false;
    private boolean G = false;
    private Map<String, String> H = new HashMap();
    long p = 0;
    int q = 10;

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public void g(c cVar, Context context, int i, String str, Map<String, String> map) {
        I(cVar, context, i, str, map, false);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public void h(Context context, int i, String str) {
        f(null, context, i, str);
    }

    private void I(c cVar, final Context context, int i, final String str, Map<String, String> map, boolean z) {
        HashMap hashMap;
        long j;
        String str2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.p < this.q * 1000) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00073NL", "0");
            return;
        }
        if (map == null) {
            hashMap = new HashMap();
        } else {
            hashMap = map;
        }
        hashMap.putAll(this.H);
        if (this.D != null) {
            if (this.E && hashMap.containsKey("bt")) {
                str2 = str + " stackTrace: " + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "bt"));
            } else {
                str2 = str;
            }
            if (this.F) {
                Map<String, String> a2 = ah.c().a();
                for (Map.Entry<String, String> entry : a2.entrySet()) {
                    String key = entry.getKey();
                    if (!hashMap.containsKey(key)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, key, entry.getValue());
                    }
                }
                if (!str2.contains(" callStackInMsg: ")) {
                    if (a2.containsKey("callStack")) {
                        str2 = str2 + " callStack: " + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(a2, "callStack"));
                    }
                    if (a2.containsKey("callStackM2")) {
                        str2 = str2 + " callStackM2: " + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(a2, "callStackM2"));
                    }
                }
            }
            this.D.a(cVar, i, str2, hashMap, this.y, this.o, this.B, this.z, this.A, z, this.x);
            if (cVar != null) {
                try {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
                    if (bw != null) {
                        String str3 = "pmm上报错误: code=" + i + ",msg=" + str2;
                        com.xunmeng.el.v8.core.a cf = cVar.cf();
                        if (cf != null && cf.c.E()) {
                            str3 = str3 + ",worker=" + cf.c.F();
                        }
                        bw.e("lego:", str3);
                    }
                } catch (Throwable th) {
                    com.xunmeng.pinduoduo.lego.log.d.d("LegoErrorTracker", "Error occurs", th);
                }
            }
            if (this.G) {
                Map<String, String> a3 = ah.c().a();
                final String str4 = null;
                if (a3.containsKey("callStack")) {
                    str4 = "bt:" + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(a3, "callStack"));
                } else if (a3.containsKey("callStackM2")) {
                    str4 = "bt:" + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(a3, "callStackM2"));
                }
                com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.core.ai.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String str5;
                        if (!(context instanceof Activity)) {
                            return;
                        }
                        try {
                            AlertDialog.Builder title = new AlertDialog.Builder(context).setTitle(str);
                            if (TextUtils.isEmpty(str4)) {
                                str5 = ai.this.o;
                            } else {
                                str5 = ai.this.o + "\n" + str4;
                            }
                            title.setMessage(str5).create().show();
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
            j = currentTimeMillis;
        } else {
            j = currentTimeMillis;
        }
        this.p = j;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public void b(String str) {
        this.y = str;
        if (!TextUtils.isEmpty(str)) {
            try {
                Uri parse = Uri.parse(str);
                this.z = parse.getQueryParameter("pmm_app_id");
                this.A = parse.getQueryParameter("pmm_biz_side");
                String queryParameter = parse.getQueryParameter("lego_ssr_api");
                this.o = queryParameter;
                if (TextUtils.isEmpty(queryParameter)) {
                    this.o = parse.getQueryParameter("lego_url");
                }
                String queryParameter2 = parse.getQueryParameter("pmm_module_id");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    this.B = Integer.parseInt(queryParameter2);
                }
                String queryParameter3 = parse.getQueryParameter("pmm_custom_module_id");
                if (!TextUtils.isEmpty(queryParameter3)) {
                    this.C = Integer.parseInt(queryParameter3);
                }
            } catch (RuntimeException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public void e(String str, int i, String str2, String str3) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.H, "bundle_url", str);
        Map<String, String> map = this.H;
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "loadType", i + com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.H, "currentVersion", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.H, "cacheVersion", str3);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public void f(c cVar, Context context, int i, String str) {
        g(cVar, context, i, str, new HashMap());
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public void a(String str) {
        this.x = str;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public void c(int i) {
        this.B = i;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public void d(int i) {
        this.C = i;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public void l(String str) {
        this.z = str;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public void m(String str) {
        this.A = str;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public void n(z zVar) {
        this.D = zVar;
    }

    public void u(boolean z) {
        this.G = z;
    }

    public void v(boolean z) {
        this.F = z;
    }

    public void w(boolean z) {
        this.E = z;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public String i() {
        return this.z;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public String j() {
        return this.A;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.a
    public int k() {
        return this.C;
    }

    public String r() {
        return this.y;
    }

    public String s() {
        return this.x;
    }

    public int t() {
        return this.B;
    }
}
