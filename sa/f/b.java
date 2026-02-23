package com.xunmeng.pinduoduo.sa.f;

import android.graphics.Typeface;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    static class a implements com.xunmeng.pinduoduo.sa.f.a {
        @Override // com.xunmeng.pinduoduo.sa.f.a
        public c a(String str) {
            c cVar = new c();
            cVar.f20064a = Typeface.DEFAULT;
            return cVar;
        }

        @Override // com.xunmeng.pinduoduo.sa.f.a
        public void b(String str, InterfaceC0818b interfaceC0818b) {
            c cVar = new c();
            cVar.f20064a = Typeface.DEFAULT;
            interfaceC0818b.a(cVar);
        }

        @Override // com.xunmeng.pinduoduo.sa.f.a
        public c c(String str) {
            c cVar = new c();
            cVar.f20064a = Typeface.DEFAULT;
            return cVar;
        }

        a() {
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sa.f.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0818b {
        void a(c cVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public Typeface f20064a;
        public String b;
    }

    public static com.xunmeng.pinduoduo.sa.f.a a() {
        try {
            Class<? extends com.xunmeng.pinduoduo.sa.f.a> b = com.xunmeng.pinduoduo.sensitive_api.e.b.h().b();
            if (b != null) {
                return b.newInstance();
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        return new a();
    }
}
