package com.xunmeng.pinduoduo.prerender;

import android.support.v4.app.Fragment;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface a {
    void a(BaseFragment baseFragment);

    boolean b(String str, ForwardProps forwardProps, boolean z);

    Fragment c();

    void d(BaseActivity baseActivity, String str);

    Fragment e(BaseActivity baseActivity, ForwardProps forwardProps);
}
