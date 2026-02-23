package com.xunmeng.pinduoduo.event.i;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.event.i.e;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static e d;

    private static e e() {
        Class<? extends e> cls;
        e eVar = d;
        if (eVar != null) {
            return eVar;
        }
        synchronized (b.class) {
            if (d == null && (cls = com.xunmeng.pinduoduo.event.a.a().e) != null) {
                try {
                    d = cls.newInstance();
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }
        return d;
    }

    public static void a(a aVar, final e.a aVar2) {
        e().a(aVar, new e.a(aVar2) { // from class: com.xunmeng.pinduoduo.event.i.c
            private final e.a b;

            @Override // com.xunmeng.pinduoduo.event.i.e.a
            public void a(f fVar) {
                com.xunmeng.pinduoduo.event.e.a.f14645a.post("Event.response", new Runnable(this.b, fVar) { // from class: com.xunmeng.pinduoduo.event.i.d

                    /* renamed from: a  reason: collision with root package name */
                    private final e.a f14653a;
                    private final f b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f14653a.a(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14653a = r1;
                        this.b = fVar;
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = aVar2;
            }
        });
    }
}
