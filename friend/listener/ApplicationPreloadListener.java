package com.xunmeng.pinduoduo.friend.listener;

import android.os.Bundle;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.friend.f.h;
import com.xunmeng.pinduoduo.router.preload.IPreloadListener;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ApplicationPreloadListener implements IPreloadListener {
    private boolean isNewApplicationPage;
    String mCategory = null;
    private h mFriendPresenter;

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
                this.mCategory = new JSONObject(forwardProps.getProps()).optString("category");
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        this.mFriendPresenter = new com.xunmeng.pinduoduo.friend.f.b();
        if (isActiveCategory()) {
            this.mFriendPresenter.k(null, null, bundle);
            return;
        }
        boolean isTrue = AbTest.isTrue("ab_timeline_new_application_page_6640", true);
        this.isNewApplicationPage = isTrue;
        if (isTrue) {
            this.mFriendPresenter.m(null, bundle);
        } else {
            this.mFriendPresenter.j(null, null, bundle);
        }
    }

    private boolean isActiveCategory() {
        return com.xunmeng.pinduoduo.friend.i.e.a(this.mCategory);
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean csEnable() {
        return com.xunmeng.pinduoduo.router.preload.a.c(this);
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean enable() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public String owner() {
        return "pdd_requesting_friends";
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean radical() {
        return true;
    }
}
