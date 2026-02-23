package com.xunmeng.pinduoduo.login.login_view;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.api_login.interfaces.j;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LoginViewStyleThreeImpl extends LoginView implements View.OnClickListener, j {
    private int showType;

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtherLogin() {
        if (l.u(this.loginSavedAccountItemList) > 1) {
            showSavedAccountLoginDialog();
        } else {
            showThirdPartyLoginDialog(null);
        }
    }

    private void showSavedAvatarLogin(com.xunmeng.pinduoduo.api_login.entity.b bVar) {
        this.loginViewStyleEventTracker.a();
        l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091e32), 8);
        l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091e05), 8);
        l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091dbf), 0);
        if (bVar.m() == LoginInfo.LoginType.WX.app_id) {
            GlideUtils.with(NewBaseApplication.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into((RoundedImageView) this.rootView.findViewById(R.id.pdd_res_0x7f0909c6));
            ((RoundedImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090b1e)).setImageResource(R.drawable.pdd_res_0x7f070256);
        } else if (bVar.m() == LoginInfo.LoginType.QQ.app_id) {
            GlideUtils.with(NewBaseApplication.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into((RoundedImageView) this.rootView.findViewById(R.id.pdd_res_0x7f0909c6));
            ((RoundedImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090b1e)).setImageResource(R.drawable.pdd_res_0x7f070253);
        } else {
            GlideUtils.with(NewBaseApplication.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into((RoundedImageView) this.rootView.findViewById(R.id.pdd_res_0x7f0909c6));
            ((RoundedImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090b1e)).setImageResource(R.drawable.pdd_res_0x7f07024c);
        }
        this.rootView.findViewById(R.id.pdd_res_0x7f090395).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_view.LoginViewStyleThreeImpl.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LoginViewStyleThreeImpl.this.loginViewStyleEventTracker.b();
                LoginViewStyleThreeImpl.this.loginMethods.startLoginSavedAccountByLastLoginType((com.xunmeng.pinduoduo.api_login.entity.b) l.y(LoginViewStyleThreeImpl.this.loginSavedAccountItemList, 0));
            }
        });
        this.rootView.findViewById(R.id.pdd_res_0x7f091736).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_view.LoginViewStyleThreeImpl.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LoginViewStyleThreeImpl.this.showOtherLogin();
            }
        });
    }

    private void showSavedPhoneLogin(com.xunmeng.pinduoduo.api_login.entity.b bVar) {
        this.loginViewStyleEventTracker.a();
        l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091e32), 8);
        l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091e05), 0);
        l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091dbf), 8);
        l.O((TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091a48), bVar.r());
        this.rootView.findViewById(R.id.pdd_res_0x7f090396).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_view.LoginViewStyleThreeImpl.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LoginViewStyleThreeImpl.this.loginViewStyleEventTracker.b();
                LoginViewStyleThreeImpl.this.loginMethods.startLoginSavedAccountByLastLoginType((com.xunmeng.pinduoduo.api_login.entity.b) l.y(LoginViewStyleThreeImpl.this.loginSavedAccountItemList, 0));
            }
        });
        this.rootView.findViewById(R.id.pdd_res_0x7f091a4e).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_view.LoginViewStyleThreeImpl.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LoginViewStyleThreeImpl.this.showOtherLogin();
            }
        });
    }

    private void showWechatLogin() {
        l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091e32), 0);
        l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091e05), 8);
        l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091dbf), 8);
        this.rootView.findViewById(R.id.pdd_res_0x7f090fbe).setOnClickListener(this);
        this.rootView.findViewById(R.id.pdd_res_0x7f090b8a).setOnClickListener(this);
        this.rootView.findViewById(R.id.pdd_res_0x7f090bb6).setOnClickListener(this);
        this.loginViewStyleEventTracker.c();
        this.loginViewStyleEventTracker.e();
        this.loginViewStyleEventTracker.g();
    }

    public int getViewHeight() {
        int i = this.showType;
        if (i == 1) {
            return 156;
        }
        if (i == 2) {
            return ErrorCode.EVENT_NETWORK_NO_CALLBACK;
        }
        if (i == 0) {
            return 45;
        }
        return 0;
    }

    public LoginViewStyleThreeImpl(Fragment fragment, ViewGroup viewGroup, String str) {
        super(fragment, viewGroup, str);
        this.showType = -1;
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.j
    public void hide() {
        finish();
        if (this.isViewAdded && this.parentViewGroup != null && this.rootView != null) {
            this.parentViewGroup.removeView(this.rootView);
            this.isViewAdded = false;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090fbe) {
            this.loginViewStyleEventTracker.d();
            this.loginMethods.startWxLogin();
        } else if (id == R.id.pdd_res_0x7f090b8a) {
            this.loginViewStyleEventTracker.f();
            this.loginMethods.goToPhoneLoginPage();
        } else if (id == R.id.pdd_res_0x7f090bb6) {
            this.loginViewStyleEventTracker.h();
            this.loginMethods.startQQLogin();
        }
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.j
    public boolean shouldShow() {
        return com.xunmeng.pinduoduo.api_login.b.a.a().b().q().b().a(this.loginScene);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.j
    public void show() {
        init();
        if (!this.isViewAdded) {
            this.rootView = LayoutInflater.from(this.mFragment.getContext()).inflate(R.layout.pdd_res_0x7f0c02c7, this.parentViewGroup, false);
            this.parentViewGroup.addView(this.rootView);
            this.isViewAdded = true;
        }
        if (l.u(this.loginSavedAccountItemList) > 0) {
            if (((com.xunmeng.pinduoduo.api_login.entity.b) l.y(this.loginSavedAccountItemList, 0)).m() == LoginInfo.LoginType.Phone.app_id) {
                showSavedPhoneLogin((com.xunmeng.pinduoduo.api_login.entity.b) l.y(this.loginSavedAccountItemList, 0));
                this.showType = 2;
                return;
            }
            showSavedAvatarLogin((com.xunmeng.pinduoduo.api_login.entity.b) l.y(this.loginSavedAccountItemList, 0));
            this.showType = 1;
            return;
        }
        showWechatLogin();
        this.showType = 0;
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.j
    public int getViewType() {
        return this.showType;
    }
}
