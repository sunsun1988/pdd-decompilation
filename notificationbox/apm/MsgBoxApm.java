package com.xunmeng.pinduoduo.notificationbox.apm;

import android.app.Activity;
import android.arch.lifecycle.ViewModelProviders;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.apollo.a;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.AbsActivityLifecycleListener;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.ApmViewModel;
import com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MsgBoxApm extends AbsActivityLifecycleListener {
    @Override // com.xunmeng.pinduoduo.app_apm_page.apm.page.AbsActivityLifecycleListener
    public ApmViewModel getApmViewModel(Activity activity) {
        return (ApmViewModel) ViewModelProviders.of((FragmentActivity) activity).get(MsgBoxApmViewModel.class);
    }

    @Override // com.xunmeng.pinduoduo.app_apm_page.apm.page.AbsActivityLifecycleListener, com.xunmeng.pinduoduo.app_apm_page.apm.page.IApmPageActivityLifecycleListener
    public boolean isEnableDetect(Activity activity, ForwardProps forwardProps) {
        return a.l().s("ab_msg_box_apm_enable_5300", true);
    }

    @Override // com.xunmeng.pinduoduo.app_apm_page.apm.page.AbsActivityLifecycleListener
    public boolean isTargetMonitorFragment(Fragment fragment) {
        return fragment instanceof NotificationBoxFragment;
    }
}
