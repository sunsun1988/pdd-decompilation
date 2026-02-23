package com.xunmeng.pinduoduo.operation.a.a;

import android.os.Handler;
import android.os.SystemClock;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    public static boolean a(a aVar, int i, int i2, Handler handler) {
        if (i < 0 || i2 <= 0) {
            return false;
        }
        synchronized (aVar.f18619a) {
            if (aVar.g() != 0) {
                return false;
            }
            aVar.d(1);
            aVar.b(handler);
            aVar.c(i2);
            aVar.getClass();
            handler.postAtTime(e.a(aVar), aVar, i + SystemClock.uptimeMillis());
            return true;
        }
    }
}
