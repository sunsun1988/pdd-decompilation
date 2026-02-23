package com.xunmeng.pinduoduo.fastjs.utils;

import android.content.Context;
import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public static long f14941a = -1;
    private static volatile Boolean e = null;
    private static volatile a f = null;
    private static volatile boolean g = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(boolean z);
    }

    public static void b(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073rC\u0005\u0007%b", "0", Boolean.valueOf(z));
        e = Boolean.valueOf(z);
        if (f != null) {
            f.a(z);
        }
    }

    public static void c(Context context) {
        Logger.logI("WebViewPreCreateUtil", "preCreate : " + e, "0");
        if (g) {
            f14941a = SystemClock.elapsedRealtime();
            g = false;
        }
        if (e == null) {
            final WeakReference weakReference = new WeakReference(context);
            f = new a(weakReference) { // from class: com.xunmeng.pinduoduo.fastjs.utils.l
                private final WeakReference b;

                @Override // com.xunmeng.pinduoduo.fastjs.utils.k.a
                public void a(boolean z) {
                    k.d(this.b, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = weakReference;
                }
            };
        } else if (com.xunmeng.pinduoduo.aop_defensor.p.g(e)) {
            com.xunmeng.pinduoduo.fastjs.precreate.a.c(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(WeakReference weakReference, boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.fastjs.precreate.a.c((Context) weakReference.get());
        }
    }
}
