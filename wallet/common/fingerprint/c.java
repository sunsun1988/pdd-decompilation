package com.xunmeng.pinduoduo.wallet.common.fingerprint;

import android.os.Build;
import android.support.v4.a.a.a;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.util.WalletSignatureException;
import com.xunmeng.pinduoduo.wallet.common.util.g;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private final android.support.v4.a.a.a n = android.support.v4.a.a.a.a(NewBaseApplication.getContext());

    /* renamed from: a  reason: collision with root package name */
    public final e f25548a = new e();
    private final com.xunmeng.pinduoduo.mmkv.a o = g.a();

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a implements InterfaceC0936c {

        /* renamed from: a  reason: collision with root package name */
        public a.AbstractC0017a f25549a;
        public boolean b;
        private android.support.v4.a.a.a g;
        private a.c h;
        private android.support.v4.os.a i = new android.support.v4.os.a();

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.c.InterfaceC0936c
        public void c() {
            android.support.v4.os.a aVar = new android.support.v4.os.a();
            this.i = aVar;
            this.b = false;
            this.g.d(this.h, 0, aVar, new a.AbstractC0017a() { // from class: com.xunmeng.pinduoduo.wallet.common.fingerprint.c.a.1
                @Override // android.support.v4.a.a.a.AbstractC0017a
                public void a(int i, CharSequence charSequence) {
                    if (a.this.b) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075FD\u0005\u0007%s", "0", charSequence);
                    } else if (a.this.f25549a != null) {
                        a.this.f25549a.a(i, charSequence);
                    } else {
                        a.this.d("error", Integer.valueOf(i), charSequence);
                    }
                }

                @Override // android.support.v4.a.a.a.AbstractC0017a
                public void b(int i, CharSequence charSequence) {
                    if (a.this.f25549a != null) {
                        a.this.f25549a.b(i, charSequence);
                    } else {
                        a.this.d("help", Integer.valueOf(i), charSequence);
                    }
                }

                @Override // android.support.v4.a.a.a.AbstractC0017a
                public void c(a.b bVar) {
                    if (a.this.f25549a != null) {
                        a.this.f25549a.c(bVar);
                    } else {
                        a.this.d("succeeded", null, null);
                    }
                }

                @Override // android.support.v4.a.a.a.AbstractC0017a
                public void d() {
                    if (a.this.f25549a != null) {
                        a.this.f25549a.d();
                    } else {
                        a.this.d("failed", null, null);
                    }
                }
            }, null);
        }

        public void d(String str, Integer num, CharSequence charSequence) {
            Logger.logI("DDPay.FingerprintHelper", "[AuthenticController] report " + str + num + ((Object) charSequence) + this.b, "0");
            if (this.b) {
                return;
            }
            HashMap hashMap = new HashMap();
            l.I(hashMap, "finger_state", str);
            if (num != null) {
                l.I(hashMap, "finger_msg_id", num.toString());
            }
            if (charSequence != null) {
                l.I(hashMap, "finger_msg", charSequence.toString());
            }
            WalletMarmot.d(WalletMarmot.MarmotError.PAY_FINGER_NULL_CALLBACK).g(hashMap).l();
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.c.InterfaceC0936c
        public void e() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075FE", "0");
            this.b = true;
            android.support.v4.os.a aVar = this.i;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.c.InterfaceC0936c
        public void f() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075FF", "0");
            this.f25549a = null;
        }

        public a(android.support.v4.a.a.a aVar, a.c cVar, a.AbstractC0017a abstractC0017a) {
            this.g = aVar;
            this.h = cVar;
            this.f25549a = abstractC0017a;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b {
        void a(int i);

        void b(String str);

        void c(a aVar);

        Map<String, String> d();

        void e(int i, CharSequence charSequence);

        void f(a.b bVar, String str);

        void g();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.fingerprint.c$c  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface InterfaceC0936c {
        void c();

        void e();

        void f();
    }

    public String h() {
        try {
            j();
            KeyPair r = r(true);
            PrivateKey privateKey = r.getPrivate();
            PublicKey publicKey = r.getPublic();
            if (this.f25548a.p(privateKey, false) == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075Gc", "0");
                return null;
            }
            return com.xunmeng.pinduoduo.wallet.common.util.a.b.r(publicKey);
        } catch (WalletSignatureException e) {
            Logger.e("DDPay.FingerprintHelper", e);
            return null;
        }
    }

    public void i(boolean z, final b bVar) throws WalletSignatureException {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Gd\u0005\u0007%s", "0", Boolean.valueOf(z));
        j();
        KeyPair r = r(z);
        PrivateKey privateKey = r.getPrivate();
        bVar.b(com.xunmeng.pinduoduo.wallet.common.util.a.b.r(r.getPublic()));
        Signature p = this.f25548a.p(privateKey, false);
        if (p == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075GC", "0");
            bVar.a(5);
            return;
        }
        bVar.c(new a(this.n, new a.c(p), new a.AbstractC0017a() { // from class: com.xunmeng.pinduoduo.wallet.common.fingerprint.c.1
            @Override // android.support.v4.a.a.a.AbstractC0017a
            public void b(int i, CharSequence charSequence) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Gh\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), charSequence);
            }

            @Override // android.support.v4.a.a.a.AbstractC0017a
            public void c(a.b bVar2) {
                if (bVar2 != null && bVar2.f303a != null && bVar2.f303a.f304a != null) {
                    Signature signature = bVar2.f303a.f304a;
                    if (signature != null) {
                        String q = c.this.f25548a.q(signature, bVar.d());
                        if (!TextUtils.isEmpty(q)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ge", "0");
                            bVar.f(bVar2, q);
                            return;
                        }
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00075Gf", "0");
                        bVar.a(8);
                        return;
                    }
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Gg", "0");
                    bVar.a(6);
                    return;
                }
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075FL", "0");
                bVar.a(6);
            }

            @Override // android.support.v4.a.a.a.AbstractC0017a
            public void a(int i, CharSequence charSequence) {
                bVar.e(i, charSequence);
            }

            @Override // android.support.v4.a.a.a.AbstractC0017a
            public void d() {
                bVar.g();
            }
        }));
    }

    public boolean m(int i) {
        if (i == 4) {
            return true;
        }
        return false;
    }

    private KeyPair r(boolean z) throws FingerprintException {
        KeyPair n;
        if (Build.VERSION.SDK_INT >= 23) {
            if (z) {
                n = this.f25548a.h(false, true);
                e(true);
            } else if (!d()) {
                n = this.f25548a.n();
            } else {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075FN", "0");
                throw new FingerprintException(4);
            }
            if (n != null && n.getPublic() != null && n.getPrivate() != null) {
                return n;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075FO", "0");
            throw new FingerprintException(4);
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075FM\u0005\u0007%s", "0", Integer.valueOf(Build.VERSION.SDK_INT));
        throw new FingerprintException(2);
    }

    public boolean b() {
        return p(this.n);
    }

    public boolean c() {
        try {
            return q(this.n);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
            return false;
        }
    }

    public boolean d() {
        if (this.o == null || TextUtils.isEmpty(this.f25548a.a())) {
            return false;
        }
        return this.o.getBoolean(this.f25548a.a(), false);
    }

    public void e(boolean z) {
        if (this.o != null && !TextUtils.isEmpty(this.f25548a.a())) {
            this.o.putBoolean(this.f25548a.a(), z).commit();
        }
    }

    public void g() {
        this.f25548a.o();
    }

    public static boolean k() {
        android.support.v4.a.a.a a2 = android.support.v4.a.a.a.a(NewBaseApplication.getContext());
        try {
            if (!p(a2)) {
                return false;
            }
            if (!q(a2)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(th);
            return false;
        }
    }

    private static boolean p(android.support.v4.a.a.a aVar) {
        return aVar.c();
    }

    private static boolean q(android.support.v4.a.a.a aVar) {
        return aVar.b();
    }

    public void f() throws FingerprintException {
        j();
        r(false);
    }

    public boolean j() throws FingerprintException {
        if (b()) {
            if (c()) {
                return true;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075GE", "0");
            throw new FingerprintException(3);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075GD", "0");
        throw new FingerprintException(1);
    }

    public boolean l(FingerprintException fingerprintException) {
        return m(fingerprintException.getError());
    }
}
