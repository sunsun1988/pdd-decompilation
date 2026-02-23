package com.xunmeng.pinduoduo.timeline.extension.selection;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.support.v4.app.FragmentActivity;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<String, Selection.a> f23119a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Selection.a c(String str) {
        return (Selection.a) l.L(f23119a, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String b(FragmentActivity fragmentActivity, Selection.a aVar) {
        final String str = StringUtil.get32UUID();
        l.K(f23119a, str, aVar);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075aW\u0005\u0007%s", "0", str);
        fragmentActivity.getLifecycle().a(new DefaultLifecycleObserver() { // from class: com.xunmeng.pinduoduo.timeline.extension.selection.SelectionCallbackHelper$1
            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onDestroy(LifecycleOwner lifecycleOwner) {
                e.f23119a.remove(str);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onCreate(LifecycleOwner lifecycleOwner) {
                android.arch.lifecycle.c.a(this, lifecycleOwner);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onPause(LifecycleOwner lifecycleOwner) {
                android.arch.lifecycle.c.d(this, lifecycleOwner);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onResume(LifecycleOwner lifecycleOwner) {
                android.arch.lifecycle.c.c(this, lifecycleOwner);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onStart(LifecycleOwner lifecycleOwner) {
                android.arch.lifecycle.c.b(this, lifecycleOwner);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onStop(LifecycleOwner lifecycleOwner) {
                android.arch.lifecycle.c.e(this, lifecycleOwner);
            }
        });
        return str;
    }
}
