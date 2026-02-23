package com.xunmeng.pinduoduo.router.f.a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.bolts.j;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements com.xunmeng.core.config.d {
    private static volatile b e;

    /* renamed from: a  reason: collision with root package name */
    public List<d> f20018a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("scheme")

        /* renamed from: a  reason: collision with root package name */
        String f20020a;
        @SerializedName("host")
        String b;
        @SerializedName("path")
        String c;
        @SerializedName("query")
        List<C0816b> d;
        @SerializedName("type")
        String e;
    }

    public static b b() {
        if (e == null) {
            synchronized (b.class) {
                if (e == null) {
                    e = new b();
                }
            }
        }
        return e;
    }

    private String g(Uri uri, a aVar) {
        String scheme;
        String path;
        Uri.Builder builder = new Uri.Builder();
        String str = null;
        if (!TextUtils.isEmpty(aVar.f20020a)) {
            scheme = aVar.f20020a;
        } else if (l.R("pinduoduo", uri.getScheme())) {
            scheme = null;
        } else {
            scheme = uri.getScheme();
        }
        Uri.Builder scheme2 = builder.scheme(scheme);
        if (!TextUtils.isEmpty(aVar.b)) {
            str = aVar.b;
        } else if (!l.R("com.xunmeng.pinduoduo", uri.getAuthority())) {
            str = uri.getAuthority();
        }
        Uri.Builder authority = scheme2.authority(str);
        if (!TextUtils.isEmpty(aVar.c)) {
            path = aVar.c;
        } else {
            path = uri.getPath();
        }
        Uri.Builder path2 = authority.path(path);
        HashMap hashMap = new HashMap();
        for (String str2 : uri.getQueryParameterNames()) {
            l.K(hashMap, str2, q.a(uri, str2));
        }
        if (aVar.d != null) {
            Iterator V = l.V(aVar.d);
            while (V.hasNext()) {
                C0816b c0816b = (C0816b) V.next();
                if (c0816b != null && !TextUtils.isEmpty(c0816b.f20021a)) {
                    if (!TextUtils.isEmpty(c0816b.b)) {
                        l.K(hashMap, c0816b.f20021a, c0816b.b);
                    } else {
                        hashMap.remove(c0816b.f20021a);
                    }
                }
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            path2.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return path2.toString();
    }

    public boolean c(d dVar) {
        if (dVar != null && dVar.f20023a != null && dVar.b != null) {
            for (int i = 0; i < l.u(dVar.f20023a); i++) {
                c cVar = (c) l.y(dVar.f20023a, i);
                if ((cVar.f == 1 && !NewAppConfig.e()) || (cVar.f == 2 && NewAppConfig.e())) {
                    Logger.logI("Router.UrlRewrite", "rules ignore, index: " + i + " ,isLite: " + NewAppConfig.e() + ", rules.lite: " + cVar.f, "0");
                    return false;
                } else if ((!TextUtils.isEmpty(cVar.h) && VersionUtils.versionCompare(com.aimi.android.common.build.a.h, cVar.h)) || (!TextUtils.isEmpty(cVar.g) && VersionUtils.versionCompare(cVar.g, com.aimi.android.common.build.a.h))) {
                    Logger.logI("Router.UrlRewrite", "rules ignore, index: " + i + " ,version: " + com.aimi.android.common.build.a.h + " ,minVersion: " + cVar.h + " ,maxVersion " + cVar.g, "0");
                    return false;
                }
            }
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074HR", "0");
        return false;
    }

    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean] */
    public Pair<String, String> d(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        String str2;
        boolean z4;
        String str3 = str;
        boolean z5 = false;
        int i2 = 1;
        if (this.f20018a != null && !TextUtils.isEmpty(str)) {
            Uri a2 = r.a(com.xunmeng.pinduoduo.router.utils.b.a(str));
            int i3 = 0;
            while (i3 < l.u(this.f20018a)) {
                d dVar = (d) l.y(this.f20018a, i3);
                if (dVar == null) {
                    Object[] objArr = new Object[i2];
                    objArr[z5 ? 1 : 0] = Integer.valueOf(i3);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074It\u0005\u0007%s", "0", objArr);
                } else {
                    int i4 = 3;
                    if (dVar.f20023a != null && dVar.b != null && a2.isHierarchical()) {
                        String scheme = a2.getScheme();
                        String host = a2.getHost();
                        String path = a2.getPath();
                        if (!TextUtils.isEmpty(path) && path.startsWith("/")) {
                            path = i.a(path, i2);
                        }
                        int i5 = 0;
                        ?? r7 = z5;
                        while (dVar.f20023a != null && i5 < l.u(dVar.f20023a)) {
                            c cVar = (c) l.y(dVar.f20023a, i5);
                            if (cVar != null) {
                                if (!TextUtils.isEmpty(cVar.f20022a) && !com.xunmeng.pinduoduo.router.utils.b.d(cVar.f20022a, r7)) {
                                    Object[] objArr2 = new Object[i4];
                                    objArr2[r7] = Integer.valueOf(i3);
                                    objArr2[i2] = Integer.valueOf(i5);
                                    objArr2[2] = cVar.f20022a;
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074IL\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr2);
                                } else {
                                    Object[] objArr3 = new Object[2];
                                    objArr3[r7] = Integer.valueOf(i3);
                                    objArr3[i2] = Integer.valueOf(i5);
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074IZ\u0005\u0007%s\u0005\u0007%s", "0", objArr3);
                                    if (cVar.b != null && !cVar.b.contains(scheme)) {
                                        Object[] objArr4 = new Object[3];
                                        objArr4[r7] = Integer.valueOf(i3);
                                        objArr4[i2] = Integer.valueOf(i5);
                                        objArr4[2] = scheme;
                                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074J0\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr4);
                                    } else {
                                        if (cVar.c != null) {
                                            Iterator V = l.V(cVar.c);
                                            while (true) {
                                                if (V.hasNext()) {
                                                    String str4 = (String) V.next();
                                                    if (!TextUtils.isEmpty(host) && host.endsWith(str4)) {
                                                        z4 = true;
                                                        break;
                                                    }
                                                } else {
                                                    z4 = false;
                                                    break;
                                                }
                                            }
                                            if (!z4) {
                                                Object[] objArr5 = new Object[3];
                                                objArr5[r7] = Integer.valueOf(i3);
                                                objArr5[i2] = Integer.valueOf(i5);
                                                objArr5[2] = host;
                                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Jf\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr5);
                                            }
                                        }
                                        if (cVar.d != null && !cVar.d.contains(path)) {
                                            Object[] objArr6 = new Object[3];
                                            objArr6[r7] = Integer.valueOf(i3);
                                            objArr6[i2] = Integer.valueOf(i5);
                                            objArr6[2] = path;
                                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Jr\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr6);
                                        } else {
                                            if (cVar.e != null) {
                                                char c2 = 65535;
                                                Iterator V2 = l.V(cVar.e);
                                                while (V2.hasNext()) {
                                                    C0816b c0816b = (C0816b) V2.next();
                                                    if (c0816b != null && !TextUtils.isEmpty(c0816b.f20021a)) {
                                                        String a3 = q.a(a2, c0816b.f20021a);
                                                        if (a3 != null) {
                                                            if (!TextUtils.isEmpty(c0816b.b) && !TextUtils.equals(c0816b.b, a3)) {
                                                                c2 = 0;
                                                                break;
                                                            }
                                                            c2 = 1;
                                                        } else {
                                                            if (!TextUtils.isEmpty(c0816b.b)) {
                                                                c2 = 0;
                                                                break;
                                                            }
                                                            c2 = 1;
                                                        }
                                                    }
                                                }
                                                if (c2 != 1) {
                                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074JN\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i3), Integer.valueOf(i5));
                                                }
                                            }
                                            if (!TextUtils.isEmpty(cVar.i) && !TextUtils.isEmpty(cVar.j) && !com.xunmeng.pinduoduo.router.utils.b.e(cVar.i, cVar.j)) {
                                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074JZ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i3), Integer.valueOf(i5), cVar.i, cVar.j);
                                            } else {
                                                if (dVar.b != null) {
                                                    str3 = g(a2, dVar.b);
                                                    str2 = dVar.b.e;
                                                    i = 2;
                                                } else {
                                                    i = 2;
                                                    str2 = null;
                                                }
                                                Object[] objArr7 = new Object[i];
                                                objArr7[0] = Integer.valueOf(i3);
                                                objArr7[1] = str3;
                                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kn\u0005\u0007%s\u0005\u0007%s", "0", objArr7);
                                                return new Pair<>(str3, str2);
                                            }
                                        }
                                    }
                                }
                            }
                            i5++;
                            r7 = 0;
                            i2 = 1;
                            i4 = 3;
                        }
                    } else {
                        Object[] objArr8 = new Object[3];
                        if (dVar.f20023a != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objArr8[0] = Boolean.valueOf(z2);
                        if (dVar.b != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objArr8[1] = Boolean.valueOf(z3);
                        objArr8[2] = Boolean.valueOf(a2.isHierarchical());
                        Logger.logI("Router.UrlRewrite", "Config illegal, rules: %s , behavior: %s , hierarchical: %s", "0", objArr8);
                    }
                }
                i3++;
                z5 = false;
                i2 = 1;
            }
            return new Pair<>(str3, null);
        }
        Object[] objArr9 = new Object[2];
        if (this.f20018a != null) {
            z = true;
        } else {
            z = false;
        }
        objArr9[0] = Boolean.valueOf(z);
        objArr9[1] = str3;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ig\u0005\u0007%s\u0005\u0007%s", "0", objArr9);
        return new Pair<>(str3, null);
    }

    @Override // com.xunmeng.core.config.d
    public void onConfigChanged(String str, String str2, String str3) {
        if (l.R("router.url_rewrite_config", str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ho", "0");
            f();
        }
    }

    private b() {
        f();
        Configuration.getInstance().registerListener("router.url_rewrite_config", this);
    }

    private void f() {
        final String configuration = Configuration.getInstance().getConfiguration("router.url_rewrite_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(configuration)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074HH", "0");
            return;
        }
        Logger.logI("Router.UrlRewrite", "resetConfig: " + configuration, "0");
        com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.Router, "UrlRewrite#resetConfig#fromJson2List", new Callable<List<d>>() { // from class: com.xunmeng.pinduoduo.router.f.a.b.2
            @Override // java.util.concurrent.Callable
            /* renamed from: c */
            public List<d> call() {
                List<d> fromJson2List = JSONFormatUtils.fromJson2List(configuration, d.class);
                Iterator V = l.V(fromJson2List);
                while (V.hasNext()) {
                    if (!b.this.c((d) V.next())) {
                        V.remove();
                    }
                }
                return fromJson2List;
            }
        }).g("UrlRewrite#resetConfig#getResult", new j<List<d>, Void>() { // from class: com.xunmeng.pinduoduo.router.f.a.b.1
            @Override // com.xunmeng.pinduoduo.bolts.j
            /* renamed from: c */
            public Void a(com.xunmeng.pinduoduo.bolts.b<List<d>> bVar) {
                b.this.f20018a = bVar.l();
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.router.f.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0816b {
        @SerializedName("key")

        /* renamed from: a  reason: collision with root package name */
        public String f20021a;
        @SerializedName("value")
        public String b;

        private C0816b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {
        @SerializedName("ab")

        /* renamed from: a  reason: collision with root package name */
        public String f20022a;
        @SerializedName("scheme")
        public List<String> b;
        @SerializedName("host")
        public List<String> c;
        @SerializedName("path")
        public List<String> d;
        @SerializedName("query")
        public List<C0816b> e;
        @SerializedName("lite")
        public int f;
        @SerializedName("max_v")
        public String g;
        @SerializedName("min_v")
        public String h;
        @SerializedName("exp")
        public String i;
        @SerializedName("value")
        public String j;

        private c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class d {
        @SerializedName("rules")

        /* renamed from: a  reason: collision with root package name */
        public List<c> f20023a;
        @SerializedName("behaviors")
        public a b;

        private d() {
        }
    }
}
