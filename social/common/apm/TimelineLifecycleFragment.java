package com.xunmeng.pinduoduo.social.common.apm;

import android.arch.lifecycle.ViewModelProviders;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class TimelineLifecycleFragment extends PDDFragment {
    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean F_() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            TimelineApmViewModel timelineApmViewModel = (TimelineApmViewModel) ViewModelProviders.of(activity).get(TimelineApmViewModel.class);
            String str = null;
            if ((activity instanceof BaseActivity) && (((BaseActivity) activity).currentFragment() instanceof TimelineLifecycleFragment)) {
                str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getPageContext()).h(b.f21773a).j(com.pushsdk.a.d);
            }
            if (!TextUtils.equals(str, "10104") || !f.b().f21777a) {
                timelineApmViewModel.b(str);
                timelineApmViewModel.setRenderEndTimeMills();
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler(this) { // from class: com.xunmeng.pinduoduo.social.common.apm.a

            /* renamed from: a  reason: collision with root package name */
            private final TimelineLifecycleFragment f21772a;

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                return this.f21772a.F_();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21772a = this;
            }
        });
    }
}
