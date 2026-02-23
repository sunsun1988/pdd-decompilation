package com.xunmeng.pinduoduo.timeline.remindlist.service;

import android.os.Bundle;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.router.preload.IPreloadListener;
import com.xunmeng.pinduoduo.social.common.util.b;
import com.xunmeng.pinduoduo.social.common.util.n;
import com.xunmeng.pinduoduo.timeline.remindlist.presenter.RemindListPresenter;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class InteractionPreloadListener implements IPreloadListener {
    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public void preload(Bundle bundle) {
        ForwardProps forwardProps;
        if (bundle != null) {
            forwardProps = (ForwardProps) bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
        } else {
            forwardProps = null;
        }
        if (forwardProps != null && forwardProps.getProps() != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                int optInt = jSONObject.optInt(BaseFragment.EXTRA_KEY_SCENE, 3);
                int optInt2 = jSONObject.optInt(Consts.PAGE_SOURCE, 0);
                RemindListPresenter remindListPresenter = new RemindListPresenter();
                boolean c = b.c(com.xunmeng.pinduoduo.util.a.f().g());
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("contact_permission", c);
                    jSONObject2.put("new_red_detail_page", true);
                    jSONObject2.put("show_open_notice_auth", n.c());
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
                remindListPresenter.requestRemindList(com.xunmeng.pinduoduo.social.common.e.a.b.j(), true, optInt, com.pushsdk.a.d, com.pushsdk.a.d, "0", jSONObject2, bundle, optInt2);
            } catch (Exception e2) {
                ThrowableExtension.printStackTrace(e2);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean csEnable() {
        return com.xunmeng.pinduoduo.router.preload.a.c(this);
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean radical() {
        return com.xunmeng.pinduoduo.router.preload.a.b(this);
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean enable() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public String owner() {
        return "pdd_moments_interaction";
    }
}
