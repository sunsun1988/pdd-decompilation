package com.xunmeng.pinduoduo.lego.d;

import android.content.Context;
import android.os.Looper;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.lego.d.f;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.io.File;
import java.io.FileNotFoundException;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends e {
    private PddHandler t;

    private void v(File file, boolean z) {
        if (!z && l.G(file) && file.length() == 0) {
            StorageApi.a.a(file, "com.xunmeng.pinduoduo.lego.loader.c_4");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str, f.b bVar) {
        try {
            if (this.f != null) {
                this.f.b(str, new g(this.t, bVar));
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, e eVar, PddHandler pddHandler) {
        super(context, eVar);
        this.t = pddHandler;
    }

    private void u(final String str, final f.b bVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.xunmeng.pinduoduo.lego.dependency.a.g().r("CachedJSLoader#CallNextLoader", new Runnable(this, str, bVar) { // from class: com.xunmeng.pinduoduo.lego.d.d

                /* renamed from: a  reason: collision with root package name */
                private final b f16742a;
                private final String b;
                private final f.b c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16742a.c(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16742a = this;
                    this.b = str;
                    this.c = bVar;
                }
            });
            return;
        }
        try {
            if (this.f != null) {
                this.f.b(str, bVar);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    private String w(String str, File file) {
        int S = com.xunmeng.pinduoduo.m2.core.a.S();
        if (S > 0) {
            try {
                return com.xunmeng.pinduoduo.app_lego.v8.preload.i.r(file, S);
            } catch (Throwable unused) {
                return null;
            }
        }
        return q(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.d.e
    public void b(final String str, f.b bVar) {
        String str2;
        Object valueOf;
        long currentTimeMillis = System.currentTimeMillis();
        final File m = m(str);
        if ((m == null || !l.G(m) || !m.canRead()) && this.f != null) {
            u(str, bVar);
            return;
        }
        final String str3 = null;
        if (m != null) {
            str2 = m.getAbsolutePath();
        } else {
            str2 = null;
        }
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.Loader", "start CachedJSLoader readJsScriptFile : " + str + " file: " + str2);
        boolean containsKey = e.containsKey(str);
        if (!containsKey) {
            str3 = w(str2, m);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("end CachedJSLoader readJsScriptFile : ");
        sb.append(str);
        sb.append(" script.length: ");
        if (str3 == null) {
            valueOf = "null";
        } else {
            valueOf = Integer.valueOf(l.m(str3));
        }
        sb.append(valueOf);
        sb.append(" fileInWrite:");
        sb.append(containsKey);
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.Loader", sb.toString());
        boolean k = k(str, str3);
        v(m, k);
        if (k) {
            com.xunmeng.pinduoduo.lego.dependency.a.g().r("CachedJSLoader#bundle md5 check", new Runnable(this, str, str3, m) { // from class: com.xunmeng.pinduoduo.lego.d.c

                /* renamed from: a  reason: collision with root package name */
                private final b f16741a;
                private final String b;
                private final String c;
                private final File d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16741a.d(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16741a = this;
                    this.b = str;
                    this.c = str3;
                    this.d = m;
                }
            });
        }
        int currentTimeMillis2 = (int) (System.currentTimeMillis() - currentTimeMillis);
        if (k && str3 != null && bVar != null) {
            bVar.f(str3, str, a(), currentTimeMillis2);
        } else if (this.f != null) {
            u(str, bVar);
        } else if (bVar != null) {
            bVar.g(str, a(), currentTimeMillis2, new FileNotFoundException("file not found in cache: " + str));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(String str, String str2, File file) {
        try {
            if (!l(str, str2) && file.exists()) {
                StorageApi.a.a(file, "com.xunmeng.pinduoduo.lego.loader.c_4");
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.d.e
    public int a() {
        return 2;
    }
}
