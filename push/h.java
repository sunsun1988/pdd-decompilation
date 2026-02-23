package com.xunmeng.pinduoduo.push;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h implements com.xunmeng.pinduoduo.push.b {
    private com.xunmeng.pinduoduo.push.b e;
    private Class<? extends com.xunmeng.pinduoduo.push.b> f;
    private final Object g;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a implements com.xunmeng.pinduoduo.push.b {
        @Override // com.xunmeng.pinduoduo.push.b
        public void a(String str, String str2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Bw", "0");
        }

        @Override // com.xunmeng.pinduoduo.push.b
        public void b(boolean z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Bx", "0");
        }

        @Override // com.xunmeng.pinduoduo.push.b
        public void c() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074By", "0");
        }

        private a() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final h f19640a = new h(null);
    }

    private com.xunmeng.pinduoduo.push.b h() {
        com.xunmeng.pinduoduo.push.b bVar = this.e;
        if (bVar != null) {
            return bVar;
        }
        Class<? extends com.xunmeng.pinduoduo.push.b> cls = this.f;
        if (cls != null) {
            try {
                this.e = cls.newInstance();
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        } else {
            this.e = new a();
        }
        return this.e;
    }

    private void j() {
        this.f = com.aimi.android.common.push.push.a.class;
    }

    private h() {
        this.g = new Object();
        j();
    }

    /* synthetic */ h(AnonymousClass1 anonymousClass1) {
        this();
        j();
    }

    @Override // com.xunmeng.pinduoduo.push.b
    public void a(String str, String str2) {
        if (h() != null) {
            h().a(str, str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.push.b
    public void b(boolean z) {
        if (h() != null) {
            h().b(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.push.b
    public void c() {
        com.xunmeng.pinduoduo.push.b h = h();
        if (h != null) {
            synchronized (this.g) {
                h.c();
            }
        }
    }

    static {
        i();
    }

    public static final h d() {
        return b.f19640a;
    }

    private static void i() {
    }
}
