package com.xunmeng.pinduoduo.app_search_common.widgets;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.meepo.core.base.d;
import com.xunmeng.pinduoduo.web.WebFragment;
import com.xunmeng.router.Router;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CommonSearchWebView extends FrameLayout {
    private FragmentManager c;
    private WebFragment d;
    private int e;
    private d f;

    public CommonSearchWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void g(String str) {
        JSONObject jSONObject = new JSONObject();
        boolean z = true;
        try {
            jSONObject.put("activity_style_", 3);
            jSONObject.put("never_pull_refresh", true);
            jSONObject.put("background_color", this.e);
        } catch (JSONException e) {
            PLog.e("Pdd.SearchResultWebView", e);
        }
        ForwardProps forwardProps = new ForwardProps(str);
        forwardProps.setProps(jSONObject.toString());
        forwardProps.setType("web");
        Bundle bundle = new Bundle();
        bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
        if (this.d == null) {
            Object fragment = Router.build("web").getFragment(getContext());
            if (fragment instanceof WebFragment) {
                WebFragment webFragment = (WebFragment) fragment;
                this.d = webFragment;
                if (this.f != null) {
                    webFragment.c().K(this.f);
                }
                this.d.setArguments(bundle);
            }
        }
        WebFragment webFragment2 = this.d;
        if (webFragment2 != null && this.c != null) {
            if (getVisibility() != 0) {
                z = false;
            }
            webFragment2.setUserVisibleHint(z);
            FragmentTransaction beginTransaction = this.c.beginTransaction();
            if (!this.d.isAdded()) {
                beginTransaction.add(getId(), this.d, "web");
            } else {
                this.d.q().g(com.xunmeng.pinduoduo.web.j.b.a(bundle, forwardProps, com.xunmeng.pinduoduo.web.j.c.a(forwardProps.getUrl())));
                this.d.J();
                beginTransaction.show(this.d);
            }
            beginTransaction.commitNowAllowingStateLoss();
        }
    }

    public CommonSearchWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = 0;
    }

    public void a(BaseFragment baseFragment, d dVar) {
        this.c = baseFragment.getChildFragmentManager();
        this.f = dVar;
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        g(str);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        FragmentManager fragmentManager;
        boolean z;
        if (i == getVisibility()) {
            return;
        }
        WebFragment webFragment = this.d;
        if (webFragment != null && webFragment.isAdded() && (fragmentManager = this.c) != null) {
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            if (i == 0) {
                beginTransaction.show(this.d);
            } else {
                beginTransaction.hide(this.d);
            }
            beginTransaction.commitNowAllowingStateLoss();
            WebFragment webFragment2 = this.d;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            webFragment2.setUserVisibleHint(z);
        }
        super.setVisibility(i);
    }

    public void setWebBackgroundColor(int i) {
        this.e = i;
    }

    public WebFragment getWebFragment() {
        return this.d;
    }
}
