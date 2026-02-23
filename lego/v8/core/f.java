package com.xunmeng.pinduoduo.lego.v8.core;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Choreographer;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    public final String c;
    public boolean d;
    public boolean e;
    private int m;
    private long n;
    private boolean o;

    /* renamed from: a  reason: collision with root package name */
    public Map<Integer, d> f16846a = new HashMap();
    private AtomicInteger k = new AtomicInteger(0);
    private final Choreographer.FrameCallback p = new a(this);
    private long l = System.currentTimeMillis();
    public final com.xunmeng.pinduoduo.threadpool.ad b = com.xunmeng.pinduoduo.threadpool.ae.a();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a implements Choreographer.FrameCallback {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<f> f16847a;

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            f fVar = this.f16847a.get();
            if (fVar != null) {
                if (fVar.d) {
                    fVar.e = false;
                    fVar.g();
                    return;
                }
                fVar.g();
                if (com.xunmeng.pinduoduo.aop_defensor.l.M(fVar.f16846a) > 0) {
                    fVar.b.a(ThreadBiz.Lego, "AnimationFrameManager#requestAnimationFrame", fVar.c, this);
                }
            }
        }

        a(f fVar) {
            this.f16847a = new WeakReference<>(fVar);
        }
    }

    private void r() {
        if (this.e) {
            return;
        }
        if (!this.o && SystemClock.uptimeMillis() - this.n > this.m) {
            return;
        }
        this.b.a(ThreadBiz.Lego, "AnimationFrameManager#requestAnimationFrame", this.c, this.p);
        this.e = true;
    }

    public void f() {
        this.f16846a.clear();
    }

    public int h(d dVar) {
        if (Build.VERSION.SDK_INT >= 16) {
            if (this.d) {
                r();
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.M(this.f16846a) == 0) {
                this.b.a(ThreadBiz.Lego, "AnimationFrameManager#requestAnimationFrame", this.c, this.p);
            }
            int incrementAndGet = this.k.incrementAndGet();
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f16846a, Integer.valueOf(incrementAndGet), dVar);
            return incrementAndGet;
        }
        return 0;
    }

    public int i(int i) {
        this.f16846a.remove(Integer.valueOf(i));
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(boolean z) {
        this.o = z;
        if (z) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ng", "0");
            r();
            return;
        }
        this.n = SystemClock.uptimeMillis();
        PLog.logI("LegoV8.AnimationFrameManager", "进入后台, 暂停后台animationFrame: " + this.m, "0");
    }

    public f(String str, boolean z) {
        this.c = str;
        this.d = z;
        if (z) {
            this.m = q(5000);
            boolean K = com.xunmeng.pinduoduo.lego.dependency.a.g().K();
            this.o = K;
            if (!K) {
                this.n = SystemClock.uptimeMillis();
            }
        }
    }

    private int q(int i) {
        String v = com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego.raf_pause_threshold", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(v)) {
            try {
                int parseInt = Integer.parseInt(v);
                PLog.logI("LegoV8.AnimationFrameManager", "raf_pause_threshold=" + parseInt, "0");
                return parseInt;
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return i;
    }

    public void g() {
        long currentTimeMillis = System.currentTimeMillis() - this.l;
        for (Integer num : new HashSet(this.f16846a.keySet())) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b(num);
            if (com.xunmeng.pinduoduo.aop_defensor.l.h(this.f16846a, Integer.valueOf(b)) != null) {
                ((d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f16846a, Integer.valueOf(b))).c(currentTimeMillis);
            }
            this.f16846a.remove(Integer.valueOf(b));
        }
    }
}
