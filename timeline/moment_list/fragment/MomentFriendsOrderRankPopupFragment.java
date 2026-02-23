package com.xunmeng.pinduoduo.timeline.moment_list.fragment;

import android.support.v4.app.Fragment;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.ManualPV;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.timeline.moment_list.base.AbstractMomentPopupContainerFragment;

/* compiled from: Pdd */
@ManualPV
/* loaded from: classes6.dex */
public class MomentFriendsOrderRankPopupFragment extends AbstractMomentPopupContainerFragment {
    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.AbstractMomentPopupContainerFragment
    protected Fragment h() {
        ForwardProps forwardProps = new ForwardProps("pdd_moments_group_ranks_page.html");
        forwardProps.setType("pdd_moments_group_ranks_page_v2");
        try {
            this.e.put("page_controller_tag", 1);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        forwardProps.setProps(this.e.toString());
        return RouterService.getInstance().createFragment(getContext(), forwardProps);
    }
}
