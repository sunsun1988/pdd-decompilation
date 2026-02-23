package com.xunmeng.pinduoduo.login;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_login.entity.RelayAction;
import com.xunmeng.pinduoduo.api_login.entity.ResultAction;
import com.xunmeng.pinduoduo.api_login.interfaces.ILoginAction;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.login.login_saved_account.LoginSavedAccountFragment;
import com.xunmeng.pinduoduo.login.other_login.OtherLoginAlert;
import com.xunmeng.pinduoduo.login.other_login.OtherLoginNotify;
import com.xunmeng.pinduoduo.login.switch_account.SwitchAccountTabFragment;
import com.xunmeng.pinduoduo.number.api.PhoneNumberService;
import com.xunmeng.pinduoduo.popup.local.NativePopupData;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LoginActivity extends BaseActivity implements com.xunmeng.pinduoduo.api_login.interfaces.a {
    private ILoginAction A;
    private ILoginAction B;
    private com.xunmeng.pinduoduo.login.helper.e D;
    private String aA;
    private long aC;
    private boolean aD;
    private Fragment as;
    private Fragment at;
    private boolean au;
    private Bundle av;
    private Fragment ax;
    private com.xunmeng.pinduoduo.popup.v.a ay;
    private boolean C = com.xunmeng.pinduoduo.login.util.a.g(false);
    private int E = 0;

    /* renamed from: a  reason: collision with root package name */
    protected int f17013a = 0;
    private int F = 0;
    private int G = 0;
    private int H = 0;
    private String I = com.pushsdk.a.d;
    private boolean J = false;
    private int K = 0;
    private boolean ar = false;
    private String aw = com.pushsdk.a.d;
    private com.xunmeng.pinduoduo.login.b.a az = new com.xunmeng.pinduoduo.login.b.a();
    private String aB = com.pushsdk.a.d;

    private boolean aJ() {
        try {
            return AppUtils.b(this) == 1;
        } catch (Exception e) {
            Logger.logE("Pdd.LoginActivity", "isSingleTop " + Log.getStackTraceString(e), "0");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        updatePageStack(0, "login");
        updatePageStack(4, "login.html");
        super.onCreate(bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073O6\u0005\u0007%s", "0", Integer.valueOf(this.S));
        setPageStackRoutePath("LoginActivity");
        n(getIntent());
        aG();
        registerEvent(BotMessageConstants.LOGIN_STATUS_CHANGED, "login_message");
        v(true);
        this.au = isMatexMulti();
        if (com.xunmeng.pinduoduo.login.a.a.S()) {
            b(this);
        } else {
            OtherLoginNotify.b(this.am.getContext());
        }
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    public void p(boolean z, long j) {
        q(z, false, j);
    }

    public void t(boolean z) {
        u(z, false);
    }

    private void aF() {
        ((PhoneNumberService) Router.build("PhoneNumberService").getModuleService(PhoneNumberService.class)).init(1001);
    }

    private void aG() {
        if (this.am == null && getSupportFragmentManager() != null) {
            this.am = getSupportFragmentManager().findFragmentByTag(m());
        }
        if (this.av == null) {
            this.av = new Bundle();
        }
        if (this.am == null) {
            aH();
        }
        if (this.am != null) {
            this.av.putParcelable(BaseFragment.EXTRA_ACTION, this.A);
            this.av.putInt("login_type", this.E);
            this.av.putInt("login_style", this.F);
            this.av.putBoolean("login_can_change_status_bar", this.ar);
            this.av.putString("login_scene", this.aB);
            this.av.putString("refer_page_sn", this.aA);
            this.av.putInt("login_page", this.G);
            this.av.putString("money", this.aw);
            this.av.putString("money_url", this.az.f17045a);
            if (!TextUtils.isEmpty(com.pushsdk.a.d)) {
                this.av.putString("number_display", com.pushsdk.a.d);
            }
            this.am.setArguments(this.av);
        }
        if (this.am != null) {
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            if (!this.am.isAdded()) {
                beginTransaction.add(16908290, this.am, m());
            } else {
                beginTransaction.show(this.am);
            }
            beginTransaction.commitAllowingStateLoss();
            return;
        }
        ActivityToastUtil.showActivityToast(this, ImString.getString((int) R.string.app_login_jump_error));
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073Q9", "0");
    }

    private void aH() {
        if (this.J) {
            this.am = new SwitchAccountTabFragment();
            return;
        }
        boolean z = false;
        int k = com.xunmeng.pinduoduo.login.entity.b.k(this.av, "add_fragment", 0);
        this.K = k;
        if (k != 0) {
            if (k != 1) {
                if (k != 2) {
                    if (k != 3) {
                        aF();
                        this.am = new LoginFragment();
                        return;
                    }
                    this.am = new DirectLoginFragment();
                    return;
                }
                this.am = new ReceiveYzmFragment();
                return;
            }
            Bundle bundle = this.av;
            long j = -1;
            if (bundle != null) {
                z = bundle.getBoolean("is_international_phone", false);
                j = this.av.getLong("is_international_country_id", -1L);
            }
            this.am = new InternationalPhoneLoginFragment();
            ((InternationalPhoneLoginFragment) this.am).d(z, j);
        } else if (this.G == 2 && l.u(com.xunmeng.pinduoduo.login.login_saved_account.c.d().e()) > 0) {
            aF();
            this.am = new LoginSavedAccountFragment();
        } else if (!this.C && this.G != 1) {
            aF();
            this.am = new LoginFragment();
        } else {
            this.am = new NewLoginFragment();
        }
    }

    private void aK(Intent intent) {
        Map<String, String> map;
        Serializable i;
        Serializable i2;
        Map<String, String> map2 = null;
        if (intent.hasExtra("_x_") && (i2 = com.xunmeng.pinduoduo.aop_defensor.j.i(getIntent(), "_x_")) != null) {
            map = (Map) i2;
        } else {
            map = null;
        }
        if (intent.hasExtra("_ex_") && (i = com.xunmeng.pinduoduo.aop_defensor.j.i(getIntent(), "_ex_")) != null) {
            map2 = (Map) i;
        }
        if (map != null && !map.isEmpty()) {
            setPassThroughContext(map);
        }
        if (map2 != null && !map2.isEmpty()) {
            injectChannelContext(map2);
            setExPassThroughContext(map2);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity
    public Fragment currentFragment() {
        Fragment fragment = this.at;
        if (fragment != null && fragment.isAdded()) {
            return this.at;
        }
        Fragment fragment2 = this.as;
        if (fragment2 != null && fragment2.isAdded()) {
            return this.as;
        }
        Fragment fragment3 = this.ax;
        if (fragment3 != null && fragment3.isAdded()) {
            return this.ax;
        }
        return super.currentFragment();
    }

    protected void n(Intent intent) {
        if (intent != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073P0\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.j.n(intent));
            ILoginAction iLoginAction = (ILoginAction) com.xunmeng.pinduoduo.aop_defensor.j.g(intent, BaseFragment.EXTRA_ACTION);
            this.B = iLoginAction;
            this.G = 2;
            if (iLoginAction instanceof RelayAction) {
                this.A = new RelayAction(((RelayAction) this.B).a(), ((RelayAction) this.B).b()) { // from class: com.xunmeng.pinduoduo.login.LoginActivity.1
                    @Override // com.xunmeng.pinduoduo.api_login.entity.RelayAction, com.xunmeng.pinduoduo.api_login.interfaces.ILoginAction
                    public void c(Activity activity, boolean z, String str) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073O5", "0");
                        LoginActivity.this.B.c(activity, z, str);
                        LoginActivity.this.finish();
                        LoginActivity.this.overridePendingTransition(0, 0);
                    }
                };
            } else if (iLoginAction instanceof ResultAction) {
                this.A = new ResultAction(((ResultAction) this.B).d(), ((ResultAction) this.B).e()) { // from class: com.xunmeng.pinduoduo.login.LoginActivity.2
                    @Override // com.xunmeng.pinduoduo.api_login.entity.ResultAction, com.xunmeng.pinduoduo.api_login.interfaces.ILoginAction
                    public void c(Activity activity, boolean z, String str) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073O3", "0");
                        if (LoginActivity.this.B != null) {
                            LoginActivity.this.B.c(activity, z, str);
                        }
                        LoginActivity.this.finish();
                        LoginActivity.this.overridePendingTransition(0, 0);
                    }
                };
            } else {
                this.D = new com.xunmeng.pinduoduo.login.helper.e(getIntent(), this);
                aE();
            }
            Map<String, String> map = (Map) com.xunmeng.pinduoduo.aop_defensor.j.i(intent, BaseFragment.EXTRA_KEY_REFERER);
            if (map != null) {
                if (l.R("true", l.h(map, BaseFragment.EXTRA_REUSE_PAGE_CONTEXT))) {
                    if (this.ag == null) {
                        this.ag = new HashMap();
                    }
                    this.ag.clear();
                    map.remove(BaseFragment.EXTRA_REUSE_PAGE_CONTEXT);
                    this.ag.putAll(map);
                } else {
                    initReferPageContext(map);
                }
            }
            aK(intent);
            if (map != null) {
                this.aA = (String) l.h(map, "page_sn");
            }
        }
    }

    public void r(Bundle bundle) {
        bundle.putParcelable(BaseFragment.EXTRA_ACTION, this.A);
        bundle.putString("login_scene", this.aB);
        bundle.putString("refer_page_sn", this.aA);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        ReceiveYzmFragment receiveYzmFragment = new ReceiveYzmFragment();
        this.at = receiveYzmFragment;
        receiveYzmFragment.setArguments(bundle);
        beginTransaction.add(16908290, this.at).addToBackStack(null).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void setStatusBar() {
        int i = this.F;
        if (i != 6 && i != 11) {
            super.setStatusBar();
        } else {
            BarUtils.m(getWindow());
        }
    }

    protected void v(boolean z) {
        Message0 message0 = new Message0();
        message0.name = BotMessageConstants.LOGIN_PAGE_CHANGED;
        message0.put("enter", Boolean.valueOf(z));
        MessageCenter.getInstance().send(message0);
    }

    public void w(View view, boolean z) {
        this.aD = z;
        Fragment fragment = this.as;
        if (fragment instanceof InternationalPhoneLoginFragment) {
            ((InternationalPhoneLoginFragment) fragment).e(view, z);
        }
        Fragment fragment2 = this.ax;
        if (fragment2 instanceof DirectLoginFragment) {
            ((DirectLoginFragment) fragment2).g(view, z);
        }
        if (this.am instanceof LoginSavedAccountFragment) {
            ((LoginSavedAccountFragment) this.am).e(view, z);
        }
    }

    private void aE() {
        ForwardProps forwardProps;
        boolean z;
        int i;
        boolean z2;
        String url;
        Bundle n = com.xunmeng.pinduoduo.aop_defensor.j.n(getIntent());
        this.av = n;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = com.pushsdk.a.d;
        this.J = false;
        this.aw = com.pushsdk.a.d;
        if (n != null && n.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) this.av.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && !TextUtils.isEmpty(forwardProps.getUrl())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Pg\u0005\u0007%s", "0", forwardProps.getUrl());
            this.E = com.xunmeng.pinduoduo.login.entity.b.b(forwardProps.getUrl());
            this.F = com.xunmeng.pinduoduo.login.entity.b.d(forwardProps.getUrl());
            if (1 == com.xunmeng.pinduoduo.login.entity.b.i(forwardProps.getUrl())) {
                z = true;
            } else {
                z = false;
            }
            this.J = z;
            this.f17013a = com.xunmeng.pinduoduo.login.entity.b.h(forwardProps.getUrl());
            this.aw = com.xunmeng.pinduoduo.login.entity.b.j(forwardProps.getUrl(), "money", com.pushsdk.a.d);
            this.G = com.xunmeng.pinduoduo.login.entity.b.e(forwardProps.getUrl());
            this.az.b(forwardProps);
            if (this.E == 0) {
                i = com.xunmeng.pinduoduo.login.entity.b.g(forwardProps.getUrl());
            } else {
                i = 0;
            }
            this.H = i;
            String props = forwardProps.getProps();
            this.I = props;
            if (props == null) {
                props = com.pushsdk.a.d;
            }
            this.I = props;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Px\u0005\u0007%s", "0", props);
            if (isChangeStatusBarColor() && isSuitForDarkMode()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.ar = z2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Py\u0005\u0007%s", "0", Boolean.valueOf(z2));
            if (TextUtils.isEmpty(this.D.a()) || TextUtils.equals(com.xunmeng.pinduoduo.login.entity.b.c(forwardProps.getUrl()), "4")) {
                this.aB = com.xunmeng.pinduoduo.login.entity.b.c(forwardProps.getUrl());
            }
            if (!TextUtils.equals(this.aB, "4") && (url = forwardProps.getUrl()) != null && !url.contains("login_style")) {
                this.G = 2;
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073PS\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.E), Integer.valueOf(this.F), Integer.valueOf(this.G), this.aB);
    }

    private boolean aI() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.aC;
        if (0 < j && j < 500) {
            return true;
        }
        this.aC = currentTimeMillis;
        return false;
    }

    public void b(final Context context) {
        String str;
        Intent intent = getIntent();
        if (intent != null) {
            str = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "other_login_notify_body");
        } else {
            str = null;
        }
        if (str != null && l.m(str) != 0) {
            Logger.logI("Pdd.LoginActivity", "checkShowAlert now show dlg\n" + str, "0");
            ITracker.event().with(context).pageElSn(3159400).impr().track();
            NativePopupData nativePopupData = new NativePopupData();
            nativePopupData.setCompleteCallback(new ICommonCallBack(this, context) { // from class: com.xunmeng.pinduoduo.login.e

                /* renamed from: a  reason: collision with root package name */
                private final LoginActivity f17096a;
                private final Context b;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f17096a.y(this.b, i, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17096a = this;
                    this.b = context;
                }
            });
            nativePopupData.setData(str);
            nativePopupData.setPriority(Integer.MAX_VALUE);
            nativePopupData.setDisplayType(0);
            if (context instanceof Activity) {
                this.ay = com.xunmeng.pinduoduo.popup.j.y((Activity) context, OtherLoginAlert.class, nativePopupData);
            }
        }
    }

    public void o(Bundle bundle) {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        this.am = new LoginFragment();
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putParcelable(BaseFragment.EXTRA_ACTION, this.A);
        bundle.putBoolean("is_from_add", true);
        this.am.setArguments(bundle);
        beginTransaction.replace(16908290, this.am).commitAllowingStateLoss();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (aI()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Qt", "0");
            return;
        }
        Fragment fragment = this.at;
        if (fragment != null && fragment.isAdded()) {
            if (AbTest.instance().isFlowControl("ab_login_fix_back_crash_6150", true) && getSupportFragmentManager().isStateSaved()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073QI", "0");
                return;
            } else {
                getSupportFragmentManager().beginTransaction().remove(this.at).commit();
                return;
            }
        }
        Fragment fragment2 = this.as;
        if (fragment2 != null && fragment2.isAdded()) {
            if (AbTest.instance().isFlowControl("ab_login_fix_back_crash_6150", true) && getSupportFragmentManager().isStateSaved()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073QI", "0");
                return;
            } else {
                getSupportFragmentManager().beginTransaction().remove(this.as).commit();
                return;
            }
        }
        Fragment fragment3 = this.ax;
        if (fragment3 != null && fragment3.isAdded()) {
            if (AbTest.instance().isFlowControl("ab_login_fix_back_crash_6150", true) && getSupportFragmentManager().isStateSaved()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073QI", "0");
                return;
            } else {
                getSupportFragmentManager().beginTransaction().remove(this.ax).commit();
                return;
            }
        }
        if (this.am instanceof BaseFragment) {
            com.xunmeng.pinduoduo.login.util.b.b(com.pushsdk.a.d);
            if (((BaseFragment) this.am).onBackPressed()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Rj", "0");
                return;
            }
        }
        try {
            if (aJ() && this.H != 1) {
                Router.build("MainFrameActivity").with(new Bundle()).addFlags(603979776).go(this);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Rk", "0");
            }
            setResult(-1);
        } catch (Exception e) {
            Logger.logE("Pdd.LoginActivity", "onBackPressed " + Log.getStackTraceString(e), "0");
        }
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unRegisterEvent(BotMessageConstants.LOGIN_STATUS_CHANGED);
        v(false);
        com.xunmeng.pinduoduo.popup.v.a aVar = this.ay;
        if (aVar != null) {
            aVar.dismiss();
            this.ay = null;
        }
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073OJ\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "isRouteRefresh", false)), Integer.valueOf(this.S));
        n(intent);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        com.xunmeng.pinduoduo.login.helper.e eVar;
        String b;
        if (isFinishing() && !com.aimi.android.common.auth.b.K() && (eVar = this.D) != null && eVar.c()) {
            com.xunmeng.pinduoduo.login.helper.e eVar2 = this.D;
            if (com.aimi.android.common.auth.b.K()) {
                b = this.D.a();
            } else {
                b = this.D.b();
            }
            eVar2.d(this, b, getPageContext());
        }
        super.onPause();
        com.xunmeng.pinduoduo.api_router.a.a.a().g(this.Q);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void onReceive(Message0 message0) {
        String b;
        super.onReceive(message0);
        if (l.R(BotMessageConstants.LOGIN_STATUS_CHANGED, message0.name) && message0.payload.optInt("type") == 0) {
            com.xunmeng.pinduoduo.login.helper.e eVar = this.D;
            if (eVar != null && eVar.c()) {
                com.xunmeng.pinduoduo.login.helper.e eVar2 = this.D;
                if (com.aimi.android.common.auth.b.K()) {
                    b = this.D.a();
                } else {
                    b = this.D.b();
                }
                eVar2.d(this, b, getPageContext());
            }
            finish();
            overridePendingTransition(0, 0);
        }
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ot", "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.xunmeng.pinduoduo.api_router.a.a.a().f(this.Q);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ou", "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    public void q(boolean z, boolean z2, long j) {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        this.as = new InternationalPhoneLoginFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(BaseFragment.EXTRA_ACTION, this.A);
        bundle.putString("login_scene", this.aB);
        bundle.putString("refer_page_sn", this.aA);
        bundle.putBoolean("show_qq_wx_icon", z2);
        this.as.setArguments(bundle);
        ((InternationalPhoneLoginFragment) this.as).d(z, j);
        beginTransaction.add(16908290, this.as).addToBackStack(null).commitAllowingStateLoss();
    }

    public void s() {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        this.as = new NewLoginFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(BaseFragment.EXTRA_ACTION, this.A);
        bundle.putBoolean("is_from_add", true);
        bundle.putString("login_scene", this.aB);
        bundle.putString("refer_page_sn", this.aA);
        this.as.setArguments(bundle);
        beginTransaction.add(16908290, this.as).addToBackStack(null).commitAllowingStateLoss();
    }

    public void u(boolean z, boolean z2) {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        this.ax = new DirectLoginFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(BaseFragment.EXTRA_ACTION, this.A);
        bundle.putBoolean("is_from_other_login", z);
        bundle.putString("login_scene", this.aB);
        bundle.putString("refer_page_sn", this.aA);
        bundle.putBoolean("show_qq_wx_icon", z2);
        this.ax.setArguments(bundle);
        beginTransaction.add(16908290, this.ax).addToBackStack(null).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(Context context, int i, Object obj) {
        ITracker.event().with(context).pageElSn(3159400).click().track();
        this.ay = null;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    protected int getStatusBarColor() {
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    protected boolean isChangeStatusBarColor() {
        return true;
    }

    protected String m() {
        return "login";
    }

    public boolean x() {
        return this.au;
    }
}
