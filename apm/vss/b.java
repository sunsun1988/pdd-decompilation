package com.xunmeng.pinduoduo.apm.vss;

import android.content.Context;
import android.os.Build;
import com.xunmeng.pinduoduo.event.error.ErrorCode;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class b {
    private static volatile boolean b;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f6734a = false;
        public boolean b = true;
        public float c = 0.76f;
        public int d = ErrorCode.EVENT_NETWORK_NO_CALLBACK;
        public int e = 30;
        public int f = 384;
        public boolean g = false;
        public boolean h = false;

        public String toString() {
            return "{ debuggable=" + this.f6734a + ", auto=" + this.b + ", periodOfShrink=" + this.c + ", shrinkStep=" + this.d + ", periodOfCheck=" + this.e + ", lowerLimit=" + this.f + ", recordInitResult=" + this.h + " }";
        }
    }

    private static boolean c() {
        if (Build.VERSION.SDK_INT >= 26 && Build.VERSION.SDK_INT <= 31) {
            return true;
        }
        return false;
    }

    public static int a(Context context, a aVar) {
        boolean z;
        if (!c()) {
            com.xunmeng.pinduoduo.apm.common.b.i("Papm.Vss", "patrons init failed, android version or abi not match !");
            return 2001;
        }
        int d = _Patrons.d(context, aVar);
        if (d == 0) {
            z = true;
        } else {
            z = false;
        }
        b = z;
        return d;
    }
}
