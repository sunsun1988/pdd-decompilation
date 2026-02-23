package com.xunmeng.pinduoduo.lego.v8.core;

import android.animation.ValueAnimator;
import android.os.Build;
import android.provider.Settings;
import android.util.SparseArray;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k {
    private final SparseArray<ValueAnimator> g = new SparseArray<>();
    private final AtomicInteger h = new AtomicInteger(0);

    public void e() {
        for (int i = 0; i < this.g.size(); i++) {
            ValueAnimator valueAnimator = this.g.get(this.g.keyAt(i));
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
        this.g.clear();
    }

    public int a(ValueAnimator valueAnimator) {
        return b(this.h.incrementAndGet(), valueAnimator);
    }

    public int b(int i, ValueAnimator valueAnimator) {
        this.g.append(i, valueAnimator);
        return i;
    }

    public int c(int i) {
        ValueAnimator valueAnimator = this.g.get(i);
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        d(i);
        return i;
    }

    public void d(int i) {
        this.g.remove(i);
    }

    public void f(ValueAnimator valueAnimator, c cVar) {
        try {
            Method method = valueAnimator.getClass().getMethod("overrideDurationScale", Float.TYPE);
            method.setAccessible(true);
            method.invoke(valueAnimator, Float.valueOf(1.0f));
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            try {
                if (Build.VERSION.SDK_INT >= 17) {
                    float f = Settings.Global.getFloat(com.xunmeng.pinduoduo.sa.e.c.a(cVar.bI(), "com.xunmeng.pinduoduo.lego.v8.core.c_2"), "animator_duration_scale", 0.0f);
                    com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.animatorManager", "Settings.Global.ANIMATOR_DURATION_SCALE:" + f);
                } else {
                    com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.animatorManager", "get Settings.Global.ANIMATOR_DURATION_SCALE error ");
                }
            } catch (Exception e2) {
                ThrowableExtension.printStackTrace(e2);
            }
            com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.animatorManager", "valueAnimator.overrideDurationScale not exist");
        }
    }
}
