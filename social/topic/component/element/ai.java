package com.xunmeng.pinduoduo.social.topic.component.element;

import android.support.v4.app.FragmentActivity;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* loaded from: classes6.dex */
public final /* synthetic */ class ai implements com.xunmeng.pinduoduo.arch.foundation.a.a {
    static final com.xunmeng.pinduoduo.arch.foundation.a.a b = new ai();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    public void a(Object obj) {
        ActivityToastUtil.showActivityToast((FragmentActivity) obj, ImString.get(R.string.app_social_topic_network_error));
    }

    private ai() {
    }
}
