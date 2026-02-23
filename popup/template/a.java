package com.xunmeng.pinduoduo.popup.template;

import android.app.Activity;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import android.arch.lifecycle.f;
import com.aimi.android.common.callback.ICommonCallBack;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static void a(Activity activity, final ICommonCallBack iCommonCallBack, int i) {
        if (!(activity instanceof LifecycleOwner)) {
            iCommonCallBack.invoke(-1, null);
            return;
        }
        final Lifecycle lifecycle = ((LifecycleOwner) activity).getLifecycle();
        if (lifecycle.c() != Lifecycle.State.RESUMED) {
            iCommonCallBack.invoke(1, null);
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (i > 0) {
            com.xunmeng.pinduoduo.operation.a.b.a().postDelayed("PopupTemplateUtils#observeHostGoingInvisible", new Runnable(atomicBoolean, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.popup.template.b

                /* renamed from: a  reason: collision with root package name */
                private final AtomicBoolean f19476a;
                private final ICommonCallBack b;

                @Override // java.lang.Runnable
                public void run() {
                    a.b(this.f19476a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19476a = atomicBoolean;
                    this.b = iCommonCallBack;
                }
            }, i);
        }
        lifecycle.a(new f() { // from class: com.xunmeng.pinduoduo.popup.template.PopupTemplateUtils$1
            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public void onPause() {
                if (!atomicBoolean.get()) {
                    iCommonCallBack.invoke(0, null);
                    atomicBoolean.set(true);
                }
                lifecycle.b(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(AtomicBoolean atomicBoolean, ICommonCallBack iCommonCallBack) {
        if (!atomicBoolean.get()) {
            iCommonCallBack.invoke(2, null);
            atomicBoolean.set(true);
        }
    }
}
