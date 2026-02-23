package com.xunmeng.pinduoduo.review.video.a;

import android.util.SparseArray;
import com.xunmeng.core.log.Logger;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static int e;
    private static SparseArray<WeakReference<c>> f = new SparseArray<>();

    public static c a(int i) {
        return g(f.get(i));
    }

    public static void b(int i, c cVar) {
        Logger.logI("PgcVideoBridge", "putCrossPageManager with manager id " + i, "0");
        f.put(i, new WeakReference<>(cVar));
    }

    public static void c(int i) {
        Logger.logI("PgcVideoBridge", "deleteCrossPageManager with manager id " + i, "0");
        f.delete(i);
    }

    public static int d() {
        int i = e;
        e = i + 1;
        return i;
    }

    private static c g(WeakReference<c> weakReference) {
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }
}
