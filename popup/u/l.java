package com.xunmeng.pinduoduo.popup.u;

import android.net.Uri;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.util.ae;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l {
    public static String a(com.xunmeng.pinduoduo.popup.s.c cVar) {
        if (!(cVar.getHostFragment() instanceof BaseFragment)) {
            return null;
        }
        BaseFragment baseFragment = (BaseFragment) cVar.getHostFragment();
        ForwardProps forwardProps = baseFragment.getForwardProps();
        if (forwardProps == null && ae.a(baseFragment)) {
            Fragment parentFragment = baseFragment.getParentFragment();
            if (parentFragment instanceof BaseFragment) {
                forwardProps = ((BaseFragment) parentFragment).getForwardProps();
            }
        }
        if (forwardProps == null) {
            return null;
        }
        String url = forwardProps.getUrl();
        if (!TextUtils.isEmpty(url)) {
            Uri a2 = r.a(url);
            if (a2.isHierarchical()) {
                for (String str : a2.getQueryParameterNames()) {
                    if (TextUtils.equals(str, "_autotest_popup_mockid")) {
                        return q.a(a2, str);
                    }
                }
            }
        }
        return null;
    }
}
