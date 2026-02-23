package com.xunmeng.pinduoduo.favbase.apm;

import android.app.Activity;
import android.arch.lifecycle.ViewModelProviders;
import android.support.v4.app.FragmentActivity;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.app_apm_page.apm.a;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.AbsActivityLifecycleListener;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FavoriteActivityLifecycleListener extends AbsActivityLifecycleListener {
    private static final String TAG = "FavoriteActivityLifecycleListener";

    @Override // com.xunmeng.pinduoduo.app_apm_page.apm.page.AbsActivityLifecycleListener, com.xunmeng.pinduoduo.app_apm_page.apm.page.IApmPageActivityLifecycleListener
    public void onActivityCreated(Activity activity, ForwardProps forwardProps) {
        super.onActivityCreated(activity, forwardProps);
        FavApmViewModel favApmViewModel = (FavApmViewModel) ViewModelProviders.of((FragmentActivity) activity).get(FavApmViewModel.class);
        favApmViewModel.setRouterTimeTimeMills(a.b(activity));
        favApmViewModel.setBeforeStartActivityTimeMills(a.c(activity));
        favApmViewModel.setActivityCreatedTimeMills();
    }

    @Override // com.xunmeng.pinduoduo.app_apm_page.apm.page.AbsActivityLifecycleListener, com.xunmeng.pinduoduo.app_apm_page.apm.page.IApmPageActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        super.onActivityResumed(activity);
        ((FavApmViewModel) ViewModelProviders.of((FragmentActivity) activity).get(FavApmViewModel.class)).setActivityResumedTimeMills();
    }

    @Override // com.xunmeng.pinduoduo.app_apm_page.apm.page.AbsActivityLifecycleListener, com.xunmeng.pinduoduo.app_apm_page.apm.page.IApmPageActivityLifecycleListener
    public boolean isEnableDetect(Activity activity, ForwardProps forwardProps) {
        return true;
    }
}
