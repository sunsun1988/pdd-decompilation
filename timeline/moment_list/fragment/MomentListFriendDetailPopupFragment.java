package com.xunmeng.pinduoduo.timeline.moment_list.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.ManualPV;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.moment_list.base.AbstractMomentPopupContainerFragment;
import com.xunmeng.pinduoduo.timeline.moment_list.base.BaseMomentListChildFragment;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@ManualPV
/* loaded from: classes6.dex */
public class MomentListFriendDetailPopupFragment extends AbstractMomentPopupContainerFragment {
    private Fragment q;

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.AbstractMomentPopupContainerFragment, com.xunmeng.pinduoduo.timeline.widget.AbstractFragmentFadePopup
    protected View b() {
        if (this.rootView != null) {
            return this.rootView.findViewById(R.id.pdd_res_0x7f090739);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.timeline.widget.AbstractFragmentFadePopup
    protected Animator.AnimatorListener c() {
        return new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.timeline.moment_list.fragment.MomentListFriendDetailPopupFragment.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (MomentListFriendDetailPopupFragment.this.isAdded() && (MomentListFriendDetailPopupFragment.this.q instanceof BaseMomentListChildFragment)) {
                    ((BaseMomentListChildFragment) MomentListFriendDetailPopupFragment.this.q).K();
                }
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.AbstractMomentPopupContainerFragment
    protected Fragment h() {
        ForwardProps forwardProps = new ForwardProps("pdd_moments_group_ranks_page.html");
        forwardProps.setType("pdd_moments_group_ranks_page_v2");
        try {
            this.e.put("page_controller_tag", 6);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        forwardProps.setProps(this.e.toString());
        return RouterService.getInstance().createFragment(getContext(), forwardProps);
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.AbstractMomentPopupContainerFragment
    protected void g() {
        Fragment h = h();
        this.q = h;
        if (h != null) {
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            beginTransaction.replace(R.id.pdd_res_0x7f090739, this.q);
            beginTransaction.commitAllowingStateLoss();
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00075hl", "0");
        o();
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.AbstractMomentPopupContainerFragment
    protected void i() {
        ThreadPool.getInstance().addMainIdleHandler(new MainIdleTask(ThreadBiz.PXQ, "MomentListFriendDetailPopupFragment#handleGuideInfo") { // from class: com.xunmeng.pinduoduo.timeline.moment_list.fragment.MomentListFriendDetailPopupFragment.2
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                if (MomentListFriendDetailPopupFragment.this.isAdded() && !com.xunmeng.pinduoduo.util.a.d(MomentListFriendDetailPopupFragment.this.getActivity())) {
                    MomentListFriendDetailPopupFragment.this.n();
                    return false;
                }
                return false;
            }
        }, com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.friend_detail_popup_timeout", "1000"), 1000L));
    }
}
