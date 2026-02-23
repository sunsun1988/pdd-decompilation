package com.xunmeng.pinduoduo.number.a;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.cdn_test.i;
import com.xunmeng.pinduoduo.number.a.e;
import com.xunmeng.pinduoduo.number.api.NumberStatus;
import com.xunmeng.pinduoduo.number.b.b.a;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends b {
    public int i;
    public long j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.number.a.e$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements QuickCall.b<com.xunmeng.pinduoduo.number.b.b.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f18592a;
        final /* synthetic */ com.xunmeng.pinduoduo.number.api.b b;

        @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
        public void onResponse(com.xunmeng.pinduoduo.arch.quickcall.f<com.xunmeng.pinduoduo.number.b.b.a> fVar) {
            com.xunmeng.pinduoduo.number.b.b.a h;
            if (fVar == null) {
                h = null;
            } else {
                h = fVar.h();
            }
            if (h == null) {
                onFailure(new IOException("resp is null"));
                return;
            }
            Logger.logD(com.pushsdk.a.d, "\u0005\u00074eq\u0005\u0007%s", "0", JSONFormatUtils.toJson(h));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074eM\u0005\u0007%b", "0", Boolean.valueOf(h.c()));
            e.this.g.f = h.g();
            final com.xunmeng.pinduoduo.number.api.c cVar = new com.xunmeng.pinduoduo.number.api.c();
            cVar.c = h.d();
            cVar.d = h.e();
            e.this.g.i = NumberStatus.AUTH_RETURNED;
            com.xunmeng.pinduoduo.number.util.b.a(30, e.this.i, "auth_request");
            if (h.c()) {
                com.xunmeng.pinduoduo.number.util.b.b(e.this.i, "auth_request", 1, this.f18592a, new int[0]);
                if (h.b.isEmpty()) {
                    onFailure(new IOException("empty data"));
                    return;
                } else if (h.f()) {
                    e eVar = e.this;
                    final com.xunmeng.pinduoduo.number.api.b bVar = this.b;
                    eVar.k(h, new com.xunmeng.pinduoduo.number.api.b(cVar, bVar) { // from class: com.xunmeng.pinduoduo.number.a.g

                        /* renamed from: a  reason: collision with root package name */
                        private final com.xunmeng.pinduoduo.number.api.c f18594a;
                        private final com.xunmeng.pinduoduo.number.api.b b;

                        @Override // com.xunmeng.pinduoduo.number.api.b
                        public void accept(Object obj) {
                            e.AnonymousClass1.d(this.f18594a, this.b, (Pair) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f18594a = cVar;
                            this.b = bVar;
                        }
                    });
                    return;
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074eX", "0");
                    this.b.accept(null);
                    return;
                }
            }
            com.xunmeng.pinduoduo.number.util.b.b(e.this.i, "auth_request", 2, this.f18592a, new int[0]);
            this.b.accept(null);
        }

        AnonymousClass1(long j, com.xunmeng.pinduoduo.number.api.b bVar) {
            this.f18592a = j;
            this.b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void d(com.xunmeng.pinduoduo.number.api.c cVar, com.xunmeng.pinduoduo.number.api.b bVar, Pair pair) {
            if (pair != null) {
                cVar.f18595a = (String) pair.first;
                cVar.b = (String) pair.second;
            }
            bVar.accept(cVar);
        }

        @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
        public void onFailure(IOException iOException) {
            Logger.e("PhoneNumber.InitState", "auth fail", iOException);
            e.this.g.i = NumberStatus.AUTH_FAILED;
            com.xunmeng.pinduoduo.number.util.b.a(40, e.this.i, "auth_request");
            com.xunmeng.pinduoduo.number.util.b.b(e.this.i, "auth_request", 3, this.f18592a, new int[0]);
            this.b.accept(null);
        }
    }

    private void o(String str, com.xunmeng.pinduoduo.number.api.b<com.xunmeng.pinduoduo.number.api.c> bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eu\u0005\u0007%d", "0", Integer.valueOf(this.i));
        this.g.i = NumberStatus.AUTH_PENDING;
        com.xunmeng.pinduoduo.number.util.b.a(20, this.i, "auth_request");
        long currentTimeMillis = System.currentTimeMillis();
        com.xunmeng.pinduoduo.number.util.b.b(this.i, "auth_request", 0, currentTimeMillis, new int[0]);
        QuickCall.n(str).p(com.xunmeng.pinduoduo.aj.c.b()).r(n()).E(false).L().w(new AnonymousClass1(currentTimeMillis, bVar));
    }

    public void l(String str, a.C0762a c0762a, AtomicInteger atomicInteger, com.xunmeng.pinduoduo.number.api.b<Pair<String, String>> bVar) {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074fj\u0005\u0007%s", "0", str);
        if (this.g.s().get() != null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074fk", "0");
            return;
        }
        boolean z = atomicInteger.decrementAndGet() == 0;
        Pair<String, String> p = p(str, c0762a);
        if (p != null && !TextUtils.isEmpty((CharSequence) p.first)) {
            if (this.g.s().compareAndSet(null, str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074fV", "0");
                this.g.g = c0762a.f18600a;
                s();
                bVar.accept(p);
                return;
            }
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074fB", "0");
        if (z) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074fC", "0");
            bVar.accept(null);
        }
    }

    private String n() {
        String g = new com.xunmeng.pinduoduo.number.b.a.a().a(this.g.e).b(com.xunmeng.pinduoduo.number.util.a.a()).c(i.a(f)).d(com.xunmeng.pinduoduo.number.api.a.c()).e(com.xunmeng.pinduoduo.number.api.a.b()).f(com.xunmeng.pinduoduo.number.api.a.a()).g();
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074et\u0005\u0007%s", "0", g);
        return g;
    }

    private Pair<String, String> p(String str, a.C0762a c0762a) {
        if (l.R("aes", c0762a.d) && !TextUtils.isEmpty(c0762a.e)) {
            if (!StringUtil.isEqualIgnoreBroadSense(c0762a.f, com.xunmeng.pinduoduo.number.util.c.a(str, c0762a.g))) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074gf", "0");
                return null;
            }
            String a2 = com.xunmeng.pinduoduo.number.util.c.a(str, c0762a.h);
            if (TextUtils.isEmpty(a2)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074gt", "0");
                return null;
            }
            try {
                String q = q(c0762a.e, a2);
                Logger.logD(com.pushsdk.a.d, "\u0005\u00074gu\u0005\u0007%s", "0", q);
                return Pair.create(com.xunmeng.pinduoduo.number.util.c.a(q, c0762a.i), com.xunmeng.pinduoduo.number.util.c.a(q, c0762a.j));
            } catch (Exception e) {
                Logger.e("PhoneNumber.InitState", e);
                return null;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074ge", "0");
        return null;
    }

    private static String q(String str, String str2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(com.xunmeng.pinduoduo.secure_interface.d.a().y(0).getBytes());
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return new String(cipher.doFinal(r(str2)), Charset.forName("UTF-8"));
    }

    private void s() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074gK", "0");
        if (this.g.s().get() == null) {
            this.g.i = NumberStatus.CDN_AUTH_FAILED;
            com.xunmeng.pinduoduo.number.util.b.a(70, this.i, "third_operate");
            com.xunmeng.pinduoduo.number.util.b.b(this.i, "third_operate", 2, this.j, new int[0]);
            return;
        }
        this.g.i = NumberStatus.CDN_AUTH_RETURNED;
        com.xunmeng.pinduoduo.number.util.b.a(60, this.i, "third_operate");
        if (com.xunmeng.pinduoduo.number.api.a.f()) {
            com.xunmeng.pinduoduo.number.util.b.a(180, this.i, "third_operate");
        }
        com.xunmeng.pinduoduo.number.util.b.b(this.i, "third_operate", 1, this.j, new int[0]);
    }

    @Override // com.xunmeng.pinduoduo.number.a.a
    public void a(String str) {
        this.i = this.g.e;
        o(str, new com.xunmeng.pinduoduo.number.api.b(this) { // from class: com.xunmeng.pinduoduo.number.a.f

            /* renamed from: a  reason: collision with root package name */
            private final e f18593a;

            @Override // com.xunmeng.pinduoduo.number.api.b
            public void accept(Object obj) {
                this.f18593a.m((com.xunmeng.pinduoduo.number.api.c) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18593a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.number.a.a
    public void c(com.xunmeng.pinduoduo.number.api.b<com.xunmeng.pinduoduo.number.api.c> bVar) {
        this.g.t(bVar);
    }

    @Override // com.xunmeng.pinduoduo.number.a.a
    public void e(int i, String str, com.xunmeng.pinduoduo.number.api.b<com.xunmeng.pinduoduo.number.b.b.b> bVar) {
        this.g.v(i, bVar);
    }

    public void k(com.xunmeng.pinduoduo.number.b.b.a aVar, final com.xunmeng.pinduoduo.number.api.b<Pair<String, String>> bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eK\u0005\u0007%d", "0", Integer.valueOf(this.i));
        this.g.i = NumberStatus.CDN_AUTH_PENDING;
        com.xunmeng.pinduoduo.number.util.b.a(50, this.i, "third_operate");
        if (com.xunmeng.pinduoduo.number.api.a.e()) {
            com.xunmeng.pinduoduo.number.util.b.a(120, this.i, "third_operate");
        }
        if (com.xunmeng.pinduoduo.number.api.a.f()) {
            com.xunmeng.pinduoduo.number.util.b.a(170, this.i, "third_operate");
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.j = currentTimeMillis;
        com.xunmeng.pinduoduo.number.util.b.b(this.i, "third_operate", 0, currentTimeMillis, new int[0]);
        List<a.C0762a> list = aVar.b;
        int u = l.u(list);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eZ\u0005\u0007%d", "0", Integer.valueOf(u));
        final AtomicInteger atomicInteger = new AtomicInteger(u);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        for (int i = 0; i < u; i++) {
            final a.C0762a c0762a = (a.C0762a) l.y(list, i);
            final String str = c0762a.b;
            new com.xunmeng.pinduoduo.cdn_test.c(f).b(str, c0762a.c, new com.xunmeng.pinduoduo.cdn_test.a<String>() { // from class: com.xunmeng.pinduoduo.number.a.e.2
                @Override // com.xunmeng.pinduoduo.cdn_test.a, com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
                public void onResponse(com.xunmeng.pinduoduo.arch.quickcall.f<String> fVar) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074ep\u0005\u0007%s", "0", str);
                    if (fVar == null) {
                        onFailure(new IOException("empty body"));
                    } else {
                        e.this.l(fVar.h(), c0762a, atomicInteger, bVar);
                    }
                }

                @Override // com.xunmeng.pinduoduo.cdn_test.a
                public void a() {
                    if (!atomicBoolean.getAndSet(true)) {
                        e.this.g.i = NumberStatus.CDN_AUTH_NETWORK_PENDING;
                        com.xunmeng.pinduoduo.number.util.b.a(130, e.this.i, "third_operate");
                        com.xunmeng.pinduoduo.number.util.b.b(e.this.i, "third_operate", 3, e.this.j, new int[0]);
                    }
                }

                @Override // com.xunmeng.pinduoduo.cdn_test.a, com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
                public void onFailure(IOException iOException) {
                    Logger.e("PhoneNumber.InitState", "cdnAuth fail: " + str, iOException);
                    e.this.l(null, c0762a, atomicInteger, bVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(com.xunmeng.pinduoduo.number.api.c cVar) {
        this.g.h = cVar;
        this.g.j(com.xunmeng.pinduoduo.number.a.b);
        this.g.d.c(null);
    }

    private static byte[] r(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        char[] p = l.p(str);
        int length = p.length / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            int digit = Character.digit(l.f(p, i2 + 1), 16) | (Character.digit(l.f(p, i2), 16) << 4);
            if (digit > 127) {
                digit -= 256;
            }
            bArr[i] = (byte) digit;
        }
        return bArr;
    }

    @Override // com.xunmeng.pinduoduo.number.a.a
    public com.xunmeng.pinduoduo.number.b.b.b d(int i, String str) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.number.a.a
    public com.xunmeng.pinduoduo.number.api.c b() {
        return null;
    }
}
