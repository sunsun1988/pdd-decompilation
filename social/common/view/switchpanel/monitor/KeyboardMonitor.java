package com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor;

import android.app.Activity;
import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.c;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.common.util.bg;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class KeyboardMonitor implements DefaultLifecycleObserver {
    private final List<b> listeners = new ArrayList();
    private bg provider;

    public Activity getValidActivity(Context context) {
        if (context == null) {
            return null;
        }
        Activity d = x.d(context);
        if (!x.a(d)) {
            PLog.logI("KeyboardMonitor", "context is not valid " + context, "0");
            return null;
        }
        return d;
    }

    public void addKeyboardListener(b bVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000751S", "0");
        if (bVar != null) {
            this.listeners.add(bVar);
        }
    }

    public void detach() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752n", "0");
        bg bgVar = this.provider;
        if (bgVar != null) {
            bgVar.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$0$KeyboardMonitor(boolean z) {
        int i;
        PLog.logI("KeyboardMonitor", "onKeyboardShowStatusChanged showKeyboard is " + z, "0");
        Iterator V = l.V(this.listeners);
        while (V.hasNext()) {
            b bVar = (b) V.next();
            bg bgVar = this.provider;
            if (bgVar == null) {
                i = 0;
            } else {
                i = bgVar.b;
            }
            bVar.a(z, i);
        }
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        PLog.logI("KeyboardMonitor", "onDestroy LifecycleOwner is " + lifecycleOwner, "0");
        bg bgVar = this.provider;
        if (bgVar != null) {
            bgVar.dismiss();
        }
    }

    public KeyboardMonitor(Context context) {
        Activity validActivity = getValidActivity(context);
        if (validActivity == null) {
            PLog.logI("KeyboardMonitor", "initKeyboardMonitor context is " + context + ", not valid", "0");
            return;
        }
        bg bgVar = new bg(validActivity);
        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.social.common.util.g_0");
        this.provider = bgVar;
        if (validActivity instanceof FragmentActivity) {
            ((FragmentActivity) validActivity).getLifecycle().a(this);
        }
        bg bgVar2 = this.provider;
        if (bgVar2 != null) {
            bgVar2.c();
            this.provider.f22131a = new bg.a(this) { // from class: com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.a
                private final KeyboardMonitor b;

                @Override // com.xunmeng.pinduoduo.social.common.util.bg.a
                public void a(boolean z) {
                    this.b.lambda$new$0$KeyboardMonitor(z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
        }
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        c.a(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        c.d(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        c.c(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        c.b(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        c.e(this, lifecycleOwner);
    }
}
