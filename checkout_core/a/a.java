package com.xunmeng.pinduoduo.checkout_core.a;

import android.os.CountDownTimer;
import com.xunmeng.pinduoduo.aop_defensor.h;
import java.lang.ref.WeakReference;
import java.util.Formatter;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends CountDownTimer {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13161a;
    private final WeakReference<InterfaceC0565a> c;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.checkout_core.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0565a {
        void onFinish();

        void onTick(long j);
    }

    public static String b(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, null, f13161a, true, 5573);
        if (c.f1422a) {
            return (String) c.b;
        }
        String valueOf = String.valueOf(j / 60000);
        Formatter formatter = new Formatter();
        double d = j % 60000;
        Double.isNaN(d);
        return h.h("%s:%s", valueOf, formatter.format("%.1f", Double.valueOf(d / 1000.0d)).toString());
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        InterfaceC0565a interfaceC0565a;
        if (!com.android.efix.d.c(new Object[0], this, f13161a, false, 5570).f1422a && (interfaceC0565a = this.c.get()) != null) {
            interfaceC0565a.onFinish();
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f13161a, false, 5567).f1422a) {
            return;
        }
        InterfaceC0565a interfaceC0565a = this.c.get();
        if (interfaceC0565a != null) {
            interfaceC0565a.onTick(j);
        } else {
            cancel();
        }
    }

    public a(WeakReference<InterfaceC0565a> weakReference, long j, long j2) {
        super(j, j2);
        this.c = weakReference;
    }
}
