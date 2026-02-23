package com.xunmeng.pinduoduo.app_apm_page.apm.page;

import android.app.Activity;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.util.SparseArray;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.p;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.router.Router;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.a.b {
    private static a b = new a();
    private static final SparseArray<IApmPageActivityLifecycleListener> d = new SparseArray<>();
    private com.aimi.android.common.g.a c;

    private static boolean f() {
        if (Build.VERSION.SDK_INT < 16) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        super.onActivityCreated(activity, bundle);
        try {
            if (f() || bundle != null) {
                return;
            }
            Intent intent = activity.getIntent();
            if (intent != null && intent.hasExtra(BaseFragment.EXTRA_KEY_PROPS)) {
                Serializable serializableExtra = intent.getSerializableExtra(BaseFragment.EXTRA_KEY_PROPS);
                if (serializableExtra instanceof ForwardProps) {
                    ForwardProps forwardProps = (ForwardProps) serializableExtra;
                    String str = "apm_page_monitor_" + forwardProps.getType();
                    if (!Router.hasRoute(str)) {
                        return;
                    }
                    IApmPageActivityLifecycleListener iApmPageActivityLifecycleListener = (IApmPageActivityLifecycleListener) Router.build(str).getModuleService(IApmPageActivityLifecycleListener.class);
                    if (!iApmPageActivityLifecycleListener.isEnableDetect(activity, forwardProps)) {
                        return;
                    }
                    iApmPageActivityLifecycleListener.registerFragmentCallback(activity);
                    d.put(System.identityHashCode(activity), iApmPageActivityLifecycleListener);
                    iApmPageActivityLifecycleListener.onActivityCreated(activity, forwardProps);
                }
            }
            if (!p.f1125a && this.c == null) {
                com.aimi.android.common.g.a aVar = new com.aimi.android.common.g.a() { // from class: com.xunmeng.pinduoduo.app_apm_page.apm.page.a.1
                    @Override // com.aimi.android.common.g.a
                    public void onAppBackground() {
                        Activity g = com.xunmeng.pinduoduo.util.a.f().g();
                        if (g instanceof FragmentActivity) {
                            ((ApmPageViewModel) ViewModelProviders.of((FragmentActivity) g).get(ApmPageViewModel.class)).b();
                        }
                    }

                    @Override // com.aimi.android.common.g.a
                    public void onAppExit() {
                    }

                    @Override // com.aimi.android.common.g.a
                    public void onAppFront() {
                    }

                    @Override // com.aimi.android.common.g.a
                    public void onAppStart() {
                    }
                };
                this.c = aVar;
                com.aimi.android.common.g.c.h(aVar);
            }
        } catch (Exception e) {
            PLog.logE("ActivityLifecycleCallback", l.s(e), "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        super.onActivityDestroyed(activity);
        if (f()) {
            return;
        }
        int identityHashCode = System.identityHashCode(activity);
        SparseArray<IApmPageActivityLifecycleListener> sparseArray = d;
        IApmPageActivityLifecycleListener iApmPageActivityLifecycleListener = sparseArray.get(identityHashCode);
        if (iApmPageActivityLifecycleListener != null) {
            iApmPageActivityLifecycleListener.onActivityDestroyed(activity);
        }
        sparseArray.remove(identityHashCode);
    }

    @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        super.onActivityPaused(activity);
        if (f()) {
            return;
        }
        IApmPageActivityLifecycleListener iApmPageActivityLifecycleListener = d.get(System.identityHashCode(activity));
        if (iApmPageActivityLifecycleListener != null) {
            iApmPageActivityLifecycleListener.onActivityPaused(activity);
        }
    }

    @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        super.onActivityResumed(activity);
        if (f()) {
            return;
        }
        IApmPageActivityLifecycleListener iApmPageActivityLifecycleListener = d.get(System.identityHashCode(activity));
        if (iApmPageActivityLifecycleListener != null) {
            iApmPageActivityLifecycleListener.onActivityResumed(activity);
        }
    }

    a() {
    }

    public static a a() {
        return b;
    }

    @Override // com.xunmeng.pinduoduo.a.b
    public String e() {
        return "app_apm_page_ActivityLifecycleCallback";
    }
}
