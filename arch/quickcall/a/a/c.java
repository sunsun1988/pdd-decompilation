package com.xunmeng.pinduoduo.arch.quickcall.a.a;

import android.os.Build;
import android.os.SystemClock;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.net_base.hera.model.d;
import java.io.IOException;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.internal.b.l;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements z {
    private static void a(d dVar) {
        if (dVar != null) {
            dVar.I = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        int i;
        af a2 = aVar.a();
        com.xunmeng.pinduoduo.net_base.hera.model.c cVar = (com.xunmeng.pinduoduo.net_base.hera.model.c) a2.r(com.xunmeng.pinduoduo.net_base.hera.model.c.class);
        d a3 = com.xunmeng.pinduoduo.arch.quickcall.a.b.a(aVar.d());
        if (cVar != null) {
            i = cVar.d;
        } else {
            i = 0;
        }
        if (a3 != null) {
            a3.aO = i;
        }
        IOException iOException = null;
        a(a3);
        int i2 = -1;
        while (true) {
            i2++;
            if (a3 != null) {
                try {
                    if (a3.bf != null) {
                        if (i2 == 0) {
                            a3.bf.clear();
                        }
                        d.a aVar2 = new d.a(a3.e, i2);
                        a3.aP = i2;
                        a3.bf.add(aVar2);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072rf\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i2), a3.e);
                    }
                } catch (IOException e) {
                    if (iOException == null) {
                        iOException = e;
                    } else if (Build.VERSION.SDK_INT >= 19) {
                        ThrowableExtension.addSuppressed(iOException, e);
                    }
                    d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(aVar.d());
                    if (c != null) {
                        c.H = e.getMessage();
                    }
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072rD\u0005\u0007%d", "0", Integer.valueOf(i));
                    int i3 = i - 1;
                    if (i > 0 && (a2.p() == null || !(a2.p() instanceof l))) {
                        i = i3;
                    } else {
                        throw iOException;
                    }
                }
            }
            return aVar.b(a2);
        }
        throw iOException;
    }
}
