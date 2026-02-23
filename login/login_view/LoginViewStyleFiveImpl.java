package com.xunmeng.pinduoduo.login.login_view;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.api_login.interfaces.h;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.login.entity.LoginChannel;
import com.xunmeng.pinduoduo.login.j;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LoginViewStyleFiveImpl extends LoginView implements View.OnClickListener, h {
    public static String TAG = "Pdd.LoginViewStyleFiveImpl";
    private ViewGroup avatarUiView;
    private final int darkMode;
    private final int lightMode;
    private ViewGroup noSavedAccountsView;
    private ViewGroup phoneUiView;
    private ViewGroup savedAccountsListView;
    private int showMode;
    private int showType;

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.h
    public h setDarkMode() {
        this.showMode = 1;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.h
    public h setLightMode() {
        this.showMode = 0;
        return this;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.login.login_view.LoginViewStyleFiveImpl$7  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass7 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17167a;

        static {
            int[] iArr = new int[LoginChannel.values().length];
            f17167a = iArr;
            try {
                iArr[LoginChannel.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17167a[LoginChannel.QQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17167a[LoginChannel.WX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17167a[LoginChannel.WEIBO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void showNoSavedAccount() {
        this.loginViewStyleEventTracker.c();
        this.loginViewStyleEventTracker.g();
        this.loginViewStyleEventTracker.e();
        this.noSavedAccountsView.setVisibility(0);
        this.phoneUiView.setVisibility(8);
        this.avatarUiView.setVisibility(8);
        this.savedAccountsListView.setVisibility(8);
        this.noSavedAccountsView.findViewById(R.id.pdd_res_0x7f090fbe).setOnClickListener(this);
        this.noSavedAccountsView.findViewById(R.id.pdd_res_0x7f090b8a).setOnClickListener(this);
        this.noSavedAccountsView.findViewById(R.id.pdd_res_0x7f090bb6).setOnClickListener(this);
        TextView textView = (TextView) this.noSavedAccountsView.findViewById(R.id.pdd_res_0x7f091a45);
        TextView textView2 = (TextView) this.noSavedAccountsView.findViewById(R.id.pdd_res_0x7f091aa1);
        int i = this.showMode;
        if (i == 0) {
            textView.setTextColor(this.mActivity.getResources().getColor(R.color.pdd_res_0x7f060156));
            textView2.setTextColor(this.mActivity.getResources().getColor(R.color.pdd_res_0x7f060156));
        } else if (i == 1) {
            textView.setTextColor(this.mActivity.getResources().getColor(R.color.pdd_res_0x7f060086));
            textView2.setTextColor(this.mActivity.getResources().getColor(R.color.pdd_res_0x7f060086));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtherLoginDialog() {
        if (this.mFragment != null && this.mActivity != null) {
            j jVar = new j(this.mActivity, false, false);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.d_3");
            jVar.c = true;
            jVar.d(new j.a() { // from class: com.xunmeng.pinduoduo.login.login_view.LoginViewStyleFiveImpl.6
                @Override // com.xunmeng.pinduoduo.login.j.a
                public void c(LoginChannel loginChannel) {
                    int i = AnonymousClass7.f17167a[loginChannel.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    LoginViewStyleFiveImpl.this.loginMethods.startWeiBoLogin();
                                    return;
                                }
                                return;
                            }
                            LoginViewStyleFiveImpl.this.loginViewStyleEventTracker.d();
                            LoginViewStyleFiveImpl.this.loginMethods.startWxLogin();
                            return;
                        }
                        LoginViewStyleFiveImpl.this.loginViewStyleEventTracker.h();
                        LoginViewStyleFiveImpl.this.loginMethods.startQQLogin();
                        return;
                    }
                    LoginViewStyleFiveImpl.this.loginViewStyleEventTracker.f();
                    LoginViewStyleFiveImpl.this.loginMethods.goToPhoneLoginPage();
                }
            });
            if (this.mActivity != null && !this.mActivity.isFinishing()) {
                this.loginViewStyleEventTracker.e();
                this.loginViewStyleEventTracker.g();
                this.loginViewStyleEventTracker.c();
                jVar.show();
            }
        }
    }

    private void showSavedAccountsList() {
        this.loginViewStyleEventTracker.a();
        this.noSavedAccountsView.setVisibility(8);
        this.phoneUiView.setVisibility(8);
        this.avatarUiView.setVisibility(8);
        this.savedAccountsListView.setVisibility(0);
        Iterator V = l.V(this.loginSavedAccountItemList);
        while (V.hasNext()) {
            Logger.logI(TAG, "\u0005\u00073Qf\u0005\u0007%s", "0", ((com.xunmeng.pinduoduo.api_login.entity.b) V.next()).e());
        }
        this.savedAccountsListView.findViewById(R.id.pdd_res_0x7f091c36).setOnClickListener(this);
        ViewGroup viewGroup = (ViewGroup) this.savedAccountsListView.findViewById(R.id.pdd_res_0x7f090f4c);
        viewGroup.removeAllViews();
        for (int i = 0; i < l.u(this.loginSavedAccountItemList); i++) {
            View inflate = LayoutInflater.from(this.mActivity).inflate(R.layout.pdd_res_0x7f0c02c1, viewGroup, false);
            if (i == l.u(this.loginSavedAccountItemList) - 1) {
                l.T(inflate.findViewById(R.id.pdd_res_0x7f091dcc), 0);
            }
            setLoginSavedAccountItem((com.xunmeng.pinduoduo.api_login.entity.b) l.y(this.loginSavedAccountItemList, i), inflate);
            viewGroup.addView(inflate);
        }
    }

    private void showSingleAccountAvatarUI(com.xunmeng.pinduoduo.api_login.entity.b bVar) {
        this.loginViewStyleEventTracker.a();
        this.noSavedAccountsView.setVisibility(8);
        this.phoneUiView.setVisibility(8);
        this.avatarUiView.setVisibility(0);
        this.savedAccountsListView.setVisibility(8);
        if (bVar.m() == LoginInfo.LoginType.WX.app_id) {
            GlideUtils.with(NewBaseApplication.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into((RoundedImageView) this.avatarUiView.findViewById(R.id.pdd_res_0x7f0909c6));
            ((RoundedImageView) this.avatarUiView.findViewById(R.id.pdd_res_0x7f090b1e)).setImageResource(R.drawable.pdd_res_0x7f070256);
        } else if (bVar.m() == LoginInfo.LoginType.QQ.app_id) {
            GlideUtils.with(NewBaseApplication.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into((RoundedImageView) this.avatarUiView.findViewById(R.id.pdd_res_0x7f0909c6));
            ((RoundedImageView) this.avatarUiView.findViewById(R.id.pdd_res_0x7f090b1e)).setImageResource(R.drawable.pdd_res_0x7f070253);
        } else {
            GlideUtils.with(NewBaseApplication.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into((RoundedImageView) this.avatarUiView.findViewById(R.id.pdd_res_0x7f0909c6));
            ((RoundedImageView) this.avatarUiView.findViewById(R.id.pdd_res_0x7f090b1e)).setImageResource(R.drawable.pdd_res_0x7f07024c);
        }
        this.avatarUiView.findViewById(R.id.pdd_res_0x7f090395).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_view.LoginViewStyleFiveImpl.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LoginViewStyleFiveImpl.this.loginViewStyleEventTracker.b();
                LoginViewStyleFiveImpl.this.loginMethods.startLoginSavedAccountByLastLoginType((com.xunmeng.pinduoduo.api_login.entity.b) l.y(LoginViewStyleFiveImpl.this.loginSavedAccountItemList, 0));
            }
        });
        this.avatarUiView.findViewById(R.id.pdd_res_0x7f091736).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_view.LoginViewStyleFiveImpl.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LoginViewStyleFiveImpl.this.showOtherLoginDialog();
            }
        });
    }

    private void showSingleAccountPhoneUI(final com.xunmeng.pinduoduo.api_login.entity.b bVar) {
        this.loginViewStyleEventTracker.a();
        this.noSavedAccountsView.setVisibility(8);
        this.phoneUiView.setVisibility(0);
        this.avatarUiView.setVisibility(8);
        this.savedAccountsListView.setVisibility(8);
        TextView textView = (TextView) this.phoneUiView.findViewById(R.id.pdd_res_0x7f091a48);
        l.O(textView, bVar.r());
        int i = this.showMode;
        if (i == 0) {
            textView.setTextColor(this.mActivity.getResources().getColor(R.color.pdd_res_0x7f06001e));
        } else if (i == 1) {
            textView.setTextColor(this.mActivity.getResources().getColor(R.color.pdd_res_0x7f060086));
        }
        this.phoneUiView.findViewById(R.id.pdd_res_0x7f090396).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_view.LoginViewStyleFiveImpl.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LoginViewStyleFiveImpl.this.loginViewStyleEventTracker.b();
                LoginViewStyleFiveImpl.this.loginMethods.startLoginSavedAccountByLastLoginType(bVar);
            }
        });
        this.phoneUiView.findViewById(R.id.pdd_res_0x7f091a4e).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_view.LoginViewStyleFiveImpl.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LoginViewStyleFiveImpl.this.showOtherLoginDialog();
            }
        });
    }

    public LoginViewStyleFiveImpl(Fragment fragment, ViewGroup viewGroup, String str) {
        super(fragment, viewGroup, str);
        this.showType = -1;
        this.showMode = 0;
        this.lightMode = 0;
        this.darkMode = 1;
    }

    private void setLoginSavedAccountItem(final com.xunmeng.pinduoduo.api_login.entity.b bVar, View view) {
        if (bVar.m() == LoginInfo.LoginType.WX.app_id) {
            GlideUtils.with(NewBaseApplication.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into((RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6));
            ((RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090b1e)).setImageResource(R.drawable.pdd_res_0x7f070256);
        } else if (bVar.m() == LoginInfo.LoginType.QQ.app_id) {
            GlideUtils.with(NewBaseApplication.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into((RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6));
            ((RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090b1e)).setImageResource(R.drawable.pdd_res_0x7f070253);
        } else {
            GlideUtils.with(NewBaseApplication.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into((RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6));
            ((RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090b1e)).setImageResource(R.drawable.pdd_res_0x7f07024c);
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f091e29);
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f091dcc);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c9);
        l.O(textView, bVar.j());
        int i = this.showMode;
        if (i == 0) {
            textView.setTextColor(this.mActivity.getResources().getColor(R.color.pdd_res_0x7f060156));
            findViewById.setBackgroundColor(this.mActivity.getResources().getColor(R.color.pdd_res_0x7f060159));
            findViewById2.setBackgroundColor(this.mActivity.getResources().getColor(R.color.pdd_res_0x7f060159));
        } else if (i == 1) {
            textView.setTextColor(this.mActivity.getResources().getColor(R.color.pdd_res_0x7f060086));
            findViewById.setBackgroundColor(this.mActivity.getResources().getColor(R.color.pdd_res_0x7f06015a));
            findViewById2.setBackgroundColor(this.mActivity.getResources().getColor(R.color.pdd_res_0x7f06015a));
        }
        view.findViewById(R.id.pdd_res_0x7f090392).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_view.LoginViewStyleFiveImpl.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                LoginViewStyleFiveImpl.this.loginMethods.startLoginSavedAccountByLastLoginType(bVar);
                LoginViewStyleFiveImpl.this.loginViewStyleEventTracker.b();
            }
        });
    }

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
        } else if (id == R.id.pdd_res_0x7f091c36) {
            showOtherLoginDialog();
        }
    }

    public boolean shouldShow() {
        return com.xunmeng.pinduoduo.api_login.b.a.a().b().q().b().a(this.loginScene);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.h
    public void show() {
        init();
        if (!this.isViewAdded) {
            this.rootView = LayoutInflater.from(this.mActivity).inflate(R.layout.pdd_res_0x7f0c02d7, this.parentViewGroup, false);
            this.parentViewGroup.addView(this.rootView);
            this.noSavedAccountsView = (ViewGroup) this.rootView.findViewById(R.id.pdd_res_0x7f091dfd);
            this.phoneUiView = (ViewGroup) this.rootView.findViewById(R.id.pdd_res_0x7f091e05);
            this.avatarUiView = (ViewGroup) this.rootView.findViewById(R.id.pdd_res_0x7f091dbf);
            this.savedAccountsListView = (ViewGroup) this.rootView.findViewById(R.id.pdd_res_0x7f091e15);
            this.isViewAdded = true;
        }
        if (l.u(this.loginSavedAccountItemList) == 0) {
            showNoSavedAccount();
            this.showType = 0;
        } else if (l.u(this.loginSavedAccountItemList) == 1) {
            com.xunmeng.pinduoduo.api_login.entity.b bVar = (com.xunmeng.pinduoduo.api_login.entity.b) l.y(this.loginSavedAccountItemList, 0);
            if (bVar.m() == LoginInfo.LoginType.Phone.app_id) {
                showSingleAccountPhoneUI(bVar);
                this.showType = 3;
                return;
            }
            showSingleAccountAvatarUI(bVar);
            this.showType = 2;
        } else {
            showSavedAccountsList();
            this.showType = 4;
        }
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.h
    public int getViewType() {
        return this.showType;
    }
}
