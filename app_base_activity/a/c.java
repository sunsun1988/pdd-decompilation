package com.xunmeng.pinduoduo.app_base_activity.a;

import android.support.v4.app.Fragment;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    public static boolean a(Fragment fragment) {
        if (fragment != null && fragment.getParentFragment() != null) {
            return true;
        }
        return false;
    }

    public static BaseFragment b(BaseFragment baseFragment) {
        if (a(baseFragment)) {
            Fragment parentFragment = baseFragment.getParentFragment();
            while (parentFragment != null && parentFragment.getParentFragment() != null) {
                parentFragment = parentFragment.getParentFragment();
            }
            if (parentFragment instanceof BaseFragment) {
                return (BaseFragment) parentFragment;
            }
            if (NewAppConfig.debuggable()) {
                ToastUtil.showCustomToast("container fragment must extends BaseFragment");
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071ZS", "0");
            }
        }
        return baseFragment;
    }
}
