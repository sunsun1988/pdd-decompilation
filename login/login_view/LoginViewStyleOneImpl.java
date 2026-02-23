package com.xunmeng.pinduoduo.login.login_view;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.api_login.interfaces.i;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LoginViewStyleOneImpl extends LoginView implements i {
    private final int TYPE_HISTORY_ACCOUNT;
    private final int TYPE_WECHAT;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showSavedAccountLogin$1$LoginViewStyleOneImpl(com.xunmeng.pinduoduo.api_login.entity.b bVar, View view) {
        trackClick(2);
        this.loginMethods.startLoginSavedAccountByLastLoginType(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showWechatLogin$0$LoginViewStyleOneImpl(View view) {
        trackClick(1);
        this.loginMethods.startWxLogin();
    }

    void showWechatLogin() {
        trackImpr(1);
        View findViewById = this.rootView.findViewById(R.id.pdd_res_0x7f091e14);
        if (findViewById != null) {
            l.T(findViewById, 8);
        }
        View findViewById2 = this.rootView.findViewById(R.id.pdd_res_0x7f091e32);
        if (findViewById2 == null) {
            return;
        }
        l.T(findViewById2, 0);
        this.rootView.findViewById(R.id.pdd_res_0x7f090392).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.login.login_view.a

            /* renamed from: a  reason: collision with root package name */
            private final LoginViewStyleOneImpl f17172a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17172a.lambda$showWechatLogin$0$LoginViewStyleOneImpl(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17172a = this;
            }
        });
    }

    void showSavedAccountLogin(final com.xunmeng.pinduoduo.api_login.entity.b bVar) {
        if (bVar == null) {
            return;
        }
        trackImpr(2);
        View findViewById = this.rootView.findViewById(R.id.pdd_res_0x7f091e32);
        if (findViewById != null) {
            l.T(findViewById, 8);
        }
        View findViewById2 = this.rootView.findViewById(R.id.pdd_res_0x7f091e14);
        if (findViewById2 == null) {
            return;
        }
        l.T(findViewById2, 0);
        if (bVar.m() == LoginInfo.LoginType.WX.app_id) {
            GlideUtils.with(NewBaseApplication.getContext()).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into((RoundedImageView) this.rootView.findViewById(R.id.pdd_res_0x7f0909c6));
            ((RoundedImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090b1e)).setImageResource(R.drawable.pdd_res_0x7f070256);
        } else if (bVar.m() == LoginInfo.LoginType.QQ.app_id) {
            GlideUtils.with(NewBaseApplication.getContext()).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into((RoundedImageView) this.rootView.findViewById(R.id.pdd_res_0x7f0909c6));
            ((RoundedImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090b1e)).setImageResource(R.drawable.pdd_res_0x7f070253);
        } else {
            GlideUtils.with(NewBaseApplication.getContext()).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into((RoundedImageView) this.rootView.findViewById(R.id.pdd_res_0x7f0909c6));
            ((RoundedImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090b1e)).setImageResource(R.drawable.pdd_res_0x7f07024c);
        }
        l.O((TextView) this.rootView.findViewById(R.id.pdd_res_0x7f0919c9), bVar.j());
        ((TextView) this.rootView.findViewById(R.id.pdd_res_0x7f090394)).setOnClickListener(new View.OnClickListener(this, bVar) { // from class: com.xunmeng.pinduoduo.login.login_view.b

            /* renamed from: a  reason: collision with root package name */
            private final LoginViewStyleOneImpl f17173a;
            private final com.xunmeng.pinduoduo.api_login.entity.b b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17173a.lambda$showSavedAccountLogin$1$LoginViewStyleOneImpl(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17173a = this;
                this.b = bVar;
            }
        });
    }

    public LoginViewStyleOneImpl(Fragment fragment, ViewGroup viewGroup, String str) {
        super(fragment, viewGroup, str);
        this.TYPE_WECHAT = 1;
        this.TYPE_HISTORY_ACCOUNT = 2;
    }

    private void trackClick(int i) {
        NewEventTrackerUtils.with(NewBaseApplication.getContext()).append("page_sn", 10169).append("page_el_sn", 4908726).append("home_login_type", i).append("login_scene", this.loginScene).click().track();
    }

    private void trackImpr(int i) {
        NewEventTrackerUtils.with(NewBaseApplication.getContext()).append("page_sn", 10169).append("page_el_sn", 4908726).append("home_login_type", i).append("login_scene", this.loginScene).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.i
    public void hide() {
        finish();
        if (this.isViewAdded && this.parentViewGroup != null && this.rootView != null) {
            this.parentViewGroup.removeView(this.rootView);
            this.isViewAdded = false;
        }
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.i
    public void show() {
        init();
        if (!this.isViewAdded) {
            this.rootView = LayoutInflater.from(this.mActivity).inflate(R.layout.pdd_res_0x7f0c02c4, this.parentViewGroup, false);
            this.parentViewGroup.addView(this.rootView);
            FrameLayout frameLayout = (FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090733);
            if (frameLayout != null) {
                frameLayout.setClickable(true);
            }
            this.isViewAdded = true;
        }
        List<com.xunmeng.pinduoduo.api_login.entity.b> allLoginSavedAccountItems = this.loginMethods.getAllLoginSavedAccountItems();
        if (l.u(allLoginSavedAccountItems) > 0) {
            showSavedAccountLogin((com.xunmeng.pinduoduo.api_login.entity.b) l.y(allLoginSavedAccountItems, 0));
        } else {
            showWechatLogin();
        }
    }
}
