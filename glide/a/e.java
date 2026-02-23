package com.xunmeng.pinduoduo.glide.a;

import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.a.c;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.glide.config.model.GlideOptimizeParams;
import com.xunmeng.pinduoduo.glide.monitor.j;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e implements com.bumptech.glide.load.a.c<InputStream>, com.xunmeng.basiccomponent.cdn.a {
    private final com.xunmeng.basiccomponent.cdn.b k;
    private com.xunmeng.basiccomponent.cdn.d l;
    private String m;
    private c.a<InputStream> n;
    private com.bumptech.glide.load.b.b o;
    private long p;

    private String q(String str) {
        if (str.contains("/format/pdic/decver/4")) {
            return str.replace("/format/pdic/decver/4", "/format/webp");
        }
        return str;
    }

    private String r(String str) {
        if (str.contains("?imageMogr2")) {
            return i.b(str, 0, str.indexOf("?imageMogr2"));
        }
        return str;
    }

    @Override // com.bumptech.glide.load.a.c
    public void c() {
        com.xunmeng.basiccomponent.cdn.d dVar = this.l;
        if (dVar != null) {
            dVar.c();
        }
    }

    @Override // com.bumptech.glide.load.a.c
    public void e() {
        com.xunmeng.basiccomponent.cdn.d dVar = this.l;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // com.xunmeng.basiccomponent.cdn.a
    public void f(byte[] bArr, Exception exc) {
        j.a(this.l.e(), this.o);
        com.bumptech.glide.load.b.b bVar = this.o;
        if (bVar != null) {
            bVar.aw += com.bumptech.glide.i.e.c(this.p);
            com.bumptech.glide.load.b.b bVar2 = this.o;
            com.bumptech.glide.f.e.b(bVar2, ", loadData:", bVar2.aw);
        }
        if (bArr != null && bArr.length != 0) {
            this.n.a(com.bumptech.glide.i.b.a(new ByteArrayInputStream(bArr), bArr.length), null);
        } else {
            this.n.a(null, exc);
        }
    }

    public e(com.xunmeng.basiccomponent.cdn.b bVar, String str) {
        this.k = bVar;
        this.m = str;
    }

    private void s() {
        if (com.xunmeng.pinduoduo.glide.config.d.c().g()) {
            com.xunmeng.pinduoduo.glide.pdic.b.a();
            if (!com.xunmeng.pinduoduo.glide.pdic.b.b()) {
                this.m = q(this.m);
            }
        }
    }

    @Override // com.bumptech.glide.load.a.c
    /* renamed from: g */
    public InputStream a(Priority priority, com.bumptech.glide.load.b.b bVar) throws Exception {
        byte[] b;
        s();
        long b2 = com.bumptech.glide.i.e.b();
        byte[] b3 = b.a().b(bVar, b2);
        if (b3 != null && b3.length > 0) {
            if (bVar != null) {
                bVar.aw += bVar.ax;
                com.bumptech.glide.f.e.b(bVar, ", loadData:", bVar.aw);
            }
            return com.bumptech.glide.i.b.a(new ByteArrayInputStream(b3), b3.length);
        }
        com.xunmeng.basiccomponent.cdn.f.e eVar = new com.xunmeng.basiccomponent.cdn.f.e();
        if (bVar != null) {
            eVar.f2331a = bVar.e;
            eVar.h = bVar;
            if (bVar.n) {
                eVar.b = 1;
            }
            if (bVar.d != null && bVar.d.size() > 0) {
                eVar.j(bVar.d);
            }
        }
        eVar.c = GlideOptimizeParams.getInstance().getAsyncTimeoutValue();
        eVar.d = GlideOptimizeParams.getInstance().getParallelRequestCount();
        com.xunmeng.basiccomponent.cdn.d m = this.k.m(this.m, eVar);
        this.l = m;
        try {
            return com.bumptech.glide.i.b.a(new ByteArrayInputStream(m.b()), b.length);
        } finally {
            j.a(this.l.e(), bVar);
            if (bVar != null) {
                bVar.aw += com.bumptech.glide.i.e.c(b2);
                com.bumptech.glide.f.e.b(bVar, ", loadData:", bVar.aw);
            }
        }
    }

    @Override // com.bumptech.glide.load.a.c
    public void h(Priority priority, com.bumptech.glide.load.b.b bVar, c.a<InputStream> aVar) {
        s();
        c();
        this.p = com.bumptech.glide.i.e.b();
        this.n = aVar;
        this.o = bVar;
        byte[] b = b.a().b(bVar, this.p);
        if (b != null && b.length > 0) {
            if (bVar != null) {
                bVar.aw += bVar.ax;
                com.bumptech.glide.f.e.b(bVar, ", loadData:", bVar.aw);
            }
            aVar.a(com.bumptech.glide.i.b.a(new ByteArrayInputStream(b), b.length), null);
        }
        com.xunmeng.basiccomponent.cdn.f.e eVar = new com.xunmeng.basiccomponent.cdn.f.e();
        if (bVar != null) {
            Exception exc = bVar.bl;
            if (exc != null && exc.toString().contains("bitmapFactoryDecodeFailed")) {
                this.m = this.m.replace("/format/webp", com.pushsdk.a.d).replace("/format/pdic/decver/4", com.pushsdk.a.d);
            }
            eVar.f2331a = bVar.e;
            eVar.h = bVar;
            if (bVar.n) {
                eVar.b = 1;
            }
            if (bVar.d != null && l.M(bVar.d) > 0) {
                eVar.j(bVar.d);
            }
        }
        eVar.c = GlideOptimizeParams.getInstance().getAsyncTimeoutValue();
        eVar.d = GlideOptimizeParams.getInstance().getParallelRequestCount();
        com.xunmeng.basiccomponent.cdn.d n = this.k.n(this.m, eVar);
        this.l = n;
        n.f(this);
    }

    @Override // com.bumptech.glide.load.a.c
    public void i(Priority priority, com.bumptech.glide.load.b.b bVar, String str, c.a<InputStream> aVar) {
        String str2;
        c();
        if (TextUtils.isEmpty(str)) {
            Object[] objArr = new Object[1];
            if (bVar != null) {
                str2 = bVar.B;
            } else {
                str2 = "empty";
            }
            objArr[0] = str2;
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073xm\u0005\u0007%s", "0", objArr);
            aVar.a(null, null);
        }
        long j = -1;
        if (bVar != null) {
            j = bVar.e;
        }
        String q = q(str);
        if (l.R(str, q)) {
            q = r(q);
        }
        Logger.logI("Image.StreamFetcher", "reloadData for pdic error, loadId:" + j + ", oldUrl:" + str + ", newRequestUrl:" + q, "0");
        this.m = q;
        h(priority, bVar, aVar);
    }

    @Override // com.bumptech.glide.load.a.c
    /* renamed from: j */
    public InputStream b(Priority priority, com.bumptech.glide.load.b.b bVar, String str) throws Exception {
        String str2;
        c();
        if (TextUtils.isEmpty(str)) {
            Object[] objArr = new Object[1];
            if (bVar != null) {
                str2 = bVar.B;
            } else {
                str2 = "empty";
            }
            objArr[0] = str2;
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073xm\u0005\u0007%s", "0", objArr);
            return null;
        }
        long j = -1;
        if (bVar != null) {
            j = bVar.e;
        }
        String q = q(str);
        if (str.equals(q)) {
            q = r(q);
        }
        Logger.logI("Image.StreamFetcher", "reloadData for pdic error, loadId:" + j + ", oldUrl:" + str + ", newRequestUrl:" + q, "0");
        this.m = q;
        return a(priority, bVar);
    }

    @Override // com.bumptech.glide.load.a.c
    public String d() {
        return this.m;
    }
}
