package com.xunmeng.pinduoduo.timeline.moment_list.fragment;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsRecHistoryFragment extends PDDFragment {

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f23759a = new JSONObject();
    @EventTrackInfo(key = "page_sn", value = "131255")
    private String pageSn;

    private void c() {
        ForwardProps forwardProps = new ForwardProps("pdd_moments_group_ranks_page.html");
        forwardProps.setType("pdd_moments_group_ranks_page_v2");
        try {
            this.f23759a.put("page_controller_tag", 9);
        } catch (Exception e) {
            PLog.e("MomentsRecHistoryFragment", "loadFragment", e);
        }
        forwardProps.setProps(this.f23759a.toString());
        Fragment createFragment = RouterService.getInstance().createFragment(getContext(), forwardProps);
        if (createFragment != null) {
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            beginTransaction.add(R.id.pdd_res_0x7f090739, createFragment);
            beginTransaction.commitAllowingStateLoss();
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00075hP", "0");
        finish();
    }

    private void b(View view) {
        PddTitleBar pddTitleBar = (PddTitleBar) view.findViewById(R.id.pdd_res_0x7f09051a);
        if (pddTitleBar != null) {
            pddTitleBar.setTitle(ImString.getString((int) R.string.app_timeline_moments_rec_history_title));
            pddTitleBar.setTitleVisibility(true);
            pddTitleBar.setOnTitleBarListener(new com.xunmeng.pinduoduo.social.common.k.c() { // from class: com.xunmeng.pinduoduo.timeline.moment_list.fragment.MomentsRecHistoryFragment.1
                @Override // com.xunmeng.pinduoduo.social.common.k.c, com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
                public void onBack(View view2) {
                    if (MomentsRecHistoryFragment.this.isAdded()) {
                        com.xunmeng.pinduoduo.arch.foundation.b.f.c(MomentsRecHistoryFragment.this.getActivity()).f(k.b);
                    }
                }
            });
        }
        c();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c064a, viewGroup, false);
        b(inflate);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && forwardProps.getProps() != null) {
            try {
                this.f23759a = new JSONObject(forwardProps.getProps());
            } catch (Exception e) {
                PLog.e("MomentsRecHistoryFragment", "onCreate", e);
            }
        }
    }
}
