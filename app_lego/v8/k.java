package com.xunmeng.pinduoduo.app_lego.v8;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.AbsErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorState;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.app_base_ui.widget.NetworkOffErrorView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView;
import com.xunmeng.pinduoduo.lego.v8.view.LegoTitleBarView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k {
    private FrameLayout g;
    private InternalLegoView h;
    private View i;
    private LegoTitleBarView j;
    private Context k;

    private void l(boolean z, boolean z2) {
        InternalLegoView internalLegoView = new InternalLegoView(this.k, z2);
        this.h = internalLegoView;
        internalLegoView.setId(R.id.pdd_res_0x7f090cf2);
        this.g.addView(this.h, new FrameLayout.LayoutParams(-1, -1));
        if (z) {
            LegoTitleBarView legoTitleBarView = new LegoTitleBarView(this.k);
            this.j = legoTitleBarView;
            this.i = legoTitleBarView;
            legoTitleBarView.setId(R.id.pdd_res_0x7f091656);
            this.j.setVisibility(8);
            this.g.addView(this.i, new FrameLayout.LayoutParams(-1, com.xunmeng.pinduoduo.lego.v8.utils.b.n(this.k, 44.0f)));
        }
    }

    private void m(boolean z) {
        LinearLayout linearLayout = new LinearLayout(this.k);
        linearLayout.setOrientation(1);
        LegoTitleBarView legoTitleBarView = new LegoTitleBarView(this.k);
        this.j = legoTitleBarView;
        this.i = legoTitleBarView;
        legoTitleBarView.setId(R.id.pdd_res_0x7f091656);
        this.j.setVisibility(8);
        linearLayout.addView(this.i, new LinearLayout.LayoutParams(-1, com.xunmeng.pinduoduo.lego.v8.utils.b.n(this.k, 44.0f)));
        InternalLegoView internalLegoView = new InternalLegoView(this.k, z);
        this.h = internalLegoView;
        internalLegoView.setId(R.id.pdd_res_0x7f090cf2);
        linearLayout.addView(this.h, new LinearLayout.LayoutParams(-1, -1));
        this.g.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
    }

    public void e(ErrorStateView errorStateView) {
        errorStateView.updateState(ErrorState.NETWORK_OFF);
        AbsErrorStateView errorStateView2 = errorStateView.getErrorStateView(ErrorState.NETWORK_OFF, "com.xunmeng.pinduoduo:app_lego");
        if (errorStateView2 instanceof NetworkOffErrorView) {
            NetworkOffErrorView networkOffErrorView = (NetworkOffErrorView) errorStateView2;
            ViewGroup container = networkOffErrorView.getContainer();
            if (container != null) {
                container.setBackgroundColor(-15395562);
            }
            IconView hintIconView = networkOffErrorView.getHintIconView();
            if (hintIconView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hintIconView.getLayoutParams();
                int displayHeight = (int) (ScreenUtil.getDisplayHeight(this.k) * 0.3f);
                if (displayHeight > 0) {
                    marginLayoutParams.topMargin = displayHeight;
                }
                hintIconView.setTextColor(-6684673);
            }
            TextView hintTextView = networkOffErrorView.getHintTextView();
            if (hintTextView != null) {
                hintTextView.setTextColor(-1);
            }
        }
    }

    public ErrorStateView f(boolean z) {
        ErrorStateView errorStateView = new ErrorStateView(this.k);
        errorStateView.setId(R.id.pdd_res_0x7f09011d);
        if (z) {
            e(errorStateView);
        }
        this.g.addView(errorStateView, 1, new FrameLayout.LayoutParams(-1, -1));
        return errorStateView;
    }

    public k(Context context, boolean z, boolean z2, boolean z3) {
        this.k = context;
        FrameLayout frameLayout = new FrameLayout(context);
        this.g = frameLayout;
        frameLayout.setFocusableInTouchMode(true);
        this.g.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (!z && z2) {
            m(z3);
        } else {
            l(z2, z3);
        }
    }

    public ViewGroup a() {
        return this.g;
    }

    public InternalLegoView b() {
        return this.h;
    }

    public View c() {
        return this.i;
    }

    public LegoTitleBarView d() {
        return this.j;
    }
}
