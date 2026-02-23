package com.xunmeng.pinduoduo.login;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_login.entity.ResultAction;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.login.View.ProtocolView;
import com.xunmeng.pinduoduo.login.c.a;
import com.xunmeng.pinduoduo.login.entity.LoginChannel;
import com.xunmeng.pinduoduo.login.j;
import com.xunmeng.pinduoduo.number.api.PhoneNumberService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.PICCDialog;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.router.Router;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LoginFragment extends PDDFragment implements View.OnClickListener, a.InterfaceC0707a {
    public static com.android.efix.a b;
    @EventTrackInfo(key = "channel", value = com.pushsdk.a.d)
    private String channel;
    private com.xunmeng.pinduoduo.login.c.d i;
    private boolean l;
    @EventTrackInfo(key = "login_with_avatar_nickname", value = "0")
    private String loginWithAvatarNickName;
    private boolean m;
    private boolean n;
    private Activity p;
    @EventTrackInfo(key = "page_name", value = "login")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10169")
    private String pageSn;
    @EventTrackInfo(key = "pdd_id", value = com.pushsdk.a.d)
    private String pddId;
    private Bundle q;
    private int t;
    private String w;
    private PICCDialog x;
    private j y;
    private ProtocolView z;
    @EventTrackInfo(key = "login_scene", value = com.pushsdk.a.d)
    private String loginScene = com.pushsdk.a.d;
    @EventTrackInfo(key = "login_style", value = com.pushsdk.a.d)
    private String eventTrackLoginStyle = com.pushsdk.a.d;
    private long j = 0;
    private boolean k = false;
    private int o = 0;
    private long r = 0;
    private boolean s = false;
    private boolean u = false;
    private String v = com.pushsdk.a.d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void c();
    }

    private void B() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8824).f1422a) {
            return;
        }
        final View findViewById = this.rootView.findViewById(R.id.pdd_res_0x7f090fbe);
        View findViewById2 = this.rootView.findViewById(R.id.pdd_res_0x7f091c37);
        View findViewById3 = this.rootView.findViewById(R.id.pdd_res_0x7f091c36);
        View findViewById4 = this.rootView.findViewById(R.id.pdd_res_0x7f0908e9);
        this.rootView.findViewById(R.id.pdd_res_0x7f0917a5).setOnClickListener(this);
        this.rootView.findViewById(R.id.pdd_res_0x7f091b78).setOnClickListener(this);
        findViewById.setOnClickListener(this);
        if (com.xunmeng.pinduoduo.login.a.a.P()) {
            final Animation loadAnimation = AnimationUtils.loadAnimation(this.p, R.anim.pdd_res_0x7f01004a);
            HandlerBuilder.getMainHandler(ThreadBiz.Login).postDelayed("LoginFragment#initBaseView", new Runnable() { // from class: com.xunmeng.pinduoduo.login.LoginFragment.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f17014a;

                @Override // java.lang.Runnable
                public void run() {
                    if (!com.android.efix.d.c(new Object[0], this, f17014a, false, 8714).f1422a && !com.xunmeng.pinduoduo.util.a.d(LoginFragment.this.p) && !LoginFragment.this.isRemoving()) {
                        findViewById.startAnimation(loadAnimation);
                        HandlerBuilder.getMainHandler(ThreadBiz.Login).postDelayed("LoginFragment#initBaseView", this, 3000L);
                    }
                }
            }, 1000L);
        }
        findViewById3.setOnClickListener(this);
        findViewById4.setOnClickListener(this);
        this.rootView.findViewById(R.id.pdd_res_0x7f091c46).setOnClickListener(this);
        if (h.c()) {
            ProtocolView protocolView = (ProtocolView) this.rootView.findViewById(R.id.pdd_res_0x7f090fab);
            this.z = protocolView;
            protocolView.setVisibility(0);
        }
        if (this.o != 0) {
            E(findViewById2, this.rootView.findViewById(R.id.pdd_res_0x7f09179e), findViewById3);
        } else {
            if (com.xunmeng.pinduoduo.login.a.a.ab()) {
                View findViewById5 = this.rootView.findViewById(R.id.pdd_res_0x7f090b82);
                l.T(findViewById5, 0);
                l.T(this.rootView.findViewById(R.id.pdd_res_0x7f090b81), 8);
                double height = this.p.getWindowManager().getDefaultDisplay().getHeight();
                Double.isNaN(height);
                ((ViewGroup.MarginLayoutParams) findViewById5.getLayoutParams()).bottomMargin = (int) (height * 0.03d);
            } else {
                View findViewById6 = this.rootView.findViewById(R.id.pdd_res_0x7f090b81);
                double height2 = this.p.getWindowManager().getDefaultDisplay().getHeight();
                Double.isNaN(height2);
                ((ViewGroup.MarginLayoutParams) findViewById6.getLayoutParams()).topMargin = (int) (height2 * 0.18d);
            }
            E(findViewById2, null, findViewById3);
        }
        if (findViewById3.getVisibility() == 0) {
            NewEventTrackerUtils.with(getContext()).pageElSn(505610).impr().track();
        }
        if (this.i.r() instanceof ResultAction) {
            Bundle e = ((ResultAction) this.i.r()).e();
            F(com.xunmeng.pinduoduo.login.entity.b.a(e), e);
        } else {
            Bundle bundle = this.q;
            if (bundle != null) {
                F(bundle.getInt("login_type"), null);
            }
        }
        if (this.o == 6) {
            ImageView imageView = (ImageView) this.rootView.findViewById(R.id.pdd_res_0x7f0904e2);
            ImageView imageView2 = (ImageView) this.rootView.findViewById(R.id.pdd_res_0x7f0915c2);
            l.U(imageView, 0);
            l.U(imageView2, 0);
            GlideUtils.with(getFragment()).load("https://pinduoduoimg.yangkeduo.com/2020-03-26/e295a2c8-6ecc-467d-8ebd-8a1d6a1d25d8.gif").build().into(imageView);
            GlideUtils.with(getFragment()).load("https://pinduoduoimg.yangkeduo.com/2020-03-26/437af297-1255-4262-86f6-3b16d5432c72.gif").build().into(imageView2);
            if (com.xunmeng.pinduoduo.login.a.a.av() && this.rootView != null) {
                View findViewById7 = this.rootView.findViewById(R.id.pdd_res_0x7f090c21);
                if (findViewById7 != null) {
                    l.T(findViewById7, 8);
                }
                View findViewById8 = this.rootView.findViewById(R.id.pdd_res_0x7f090c22);
                if (findViewById8 != null) {
                    l.T(findViewById8, 0);
                }
                LinearLayout linearLayout = (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090f28);
                if (linearLayout != null) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
                    layoutParams.addRule(3, R.id.pdd_res_0x7f090c22);
                    linearLayout.setLayoutParams(layoutParams);
                }
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) findViewById.getLayoutParams();
                layoutParams2.addRule(3, R.id.pdd_res_0x7f090c22);
                findViewById.setLayoutParams(layoutParams2);
            }
        }
        if (this.o == 11) {
            C();
        }
        if (this.o == 12) {
            D();
        }
    }

    private void C() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8837).f1422a) {
            return;
        }
        if (this.s) {
            ImageView imageView = (ImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090bd0);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.height = BarUtils.l(this.p);
            imageView.setLayoutParams(layoutParams);
        }
        ((TextView) this.rootView.findViewById(R.id.pdd_res_0x7f0916d2)).getPaint().setFakeBoldText(true);
        if (!TextUtils.isEmpty(this.v)) {
            l.O((TextView) this.rootView.findViewById(R.id.pdd_res_0x7f09181e), this.v);
        }
        ((TextView) this.rootView.findViewById(R.id.pdd_res_0x7f09181e)).getPaint().setFakeBoldText(true);
        ((TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091c80)).getPaint().setFakeBoldText(true);
        if (com.xunmeng.pinduoduo.login.a.a.av()) {
            l.T(this.rootView.findViewById(R.id.pdd_res_0x7f09099f), 8);
            l.T(this.rootView.findViewById(R.id.pdd_res_0x7f09099e), 0);
            l.T(this.rootView.findViewById(R.id.pdd_res_0x7f090c50), 8);
            l.T(this.rootView.findViewById(R.id.pdd_res_0x7f090c55), 0);
            TextView textView = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f0916d2);
            if (textView != null) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) textView.getLayoutParams();
                layoutParams2.addRule(3, R.id.pdd_res_0x7f090c55);
                textView.setLayoutParams(layoutParams2);
            }
        }
    }

    private void D() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8842).f1422a) {
            return;
        }
        GlideUtils.with(getContext()).load("https://funimg.pddpic.com/pdd_app_login/aab4288c-1d7f-4263-bd5a-cbbe02a12103.png.slim.c1.png").into((ImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090c59));
        ImageView imageView = (ImageView) com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f090b48);
        if (TextUtils.isEmpty(this.w)) {
            this.w = "https://funimg.pddpic.com/pdd_app_login/dc1dac05-1045-4d68-8eef-8d5ce06a157e.png.slim.png";
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            marginLayoutParams.height = -2;
            marginLayoutParams.width = ScreenUtil.dip2px(120.0f);
            marginLayoutParams.topMargin = ScreenUtil.dip2px(11.0f);
            marginLayoutParams.bottomMargin = ScreenUtil.dip2px(-20.0f);
            imageView.setLayoutParams(marginLayoutParams);
        }
        GlideUtils.with(getContext()).load(this.w).into(imageView);
    }

    private void E(View view, View view2, View view3) {
        if (com.android.efix.d.c(new Object[]{view, view2, view3}, this, b, false, 8848).f1422a) {
            return;
        }
        l.O((TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091c37), this.i.az());
        int s = this.i.s();
        if (s != 1) {
            if (s == 2) {
                View findViewById = this.rootView.findViewById(R.id.pdd_res_0x7f090f28);
                l.T(findViewById, 0);
                NewEventTrackerUtils.with(this.p).append("page_el_sn", 1455244).impr().track();
                findViewById.setOnClickListener(this);
                return;
            }
            return;
        }
        l.T(view, 8);
        l.T(view3, 8);
        if (this.o != 0 && view2 != null) {
            ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).topMargin = ScreenUtil.dip2px(171.0f);
        }
    }

    private void F(int i, Bundle bundle) {
        boolean z;
        TextView textView;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{new Integer(i), bundle}, this, b, false, 8856).f1422a) {
            return;
        }
        if ((bundle != null && bundle.getBoolean("force_login", false)) || i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
        if ((bundle == null || !bundle.getBoolean("recommend_login", false)) && i != 1) {
            z2 = false;
        }
        this.m = z2;
        if (this.l) {
            l.T(this.rootView.findViewById(R.id.pdd_res_0x7f0917a5), 4);
        } else if (z2) {
            l.T(this.rootView.findViewById(R.id.pdd_res_0x7f0917a5), 4);
            l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091b78), 0);
            NewEventTrackerUtils.with(getContext()).append("page_el_sn", 519178).impr().track();
        }
        if ((this.l || this.m) && this.o != 0 && (textView = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f09179e)) != null) {
            textView.setText(R.string.app_login_welcome_to_use);
        }
    }

    private void G() {
        if (!com.android.efix.d.c(new Object[0], this, b, false, 8867).f1422a && com.xunmeng.pinduoduo.login.a.a.aA()) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "login_style", String.valueOf(this.o));
            l.I(hashMap, "login_channel", String.valueOf(this.channel));
            com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(69900).c(NewBaseApplication.getContext()).f("report login style").g(hashMap).l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8883).f1422a) {
            return;
        }
        this.i.A(false);
        this.i.H();
    }

    private void I() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8886).f1422a) {
            return;
        }
        this.k = true;
        this.i.D(com.pushsdk.a.d);
        this.p.onBackPressed();
    }

    private void J() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8888).f1422a) {
            return;
        }
        boolean z = true;
        if (this.n) {
            if (this.p instanceof LoginActivity) {
                showLoading(com.pushsdk.a.d, LoadingType.BLACK.name);
                L(com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("auth.to_phone_page_delay_new", "600"), 600L));
                return;
            }
            return;
        }
        P();
        if (this.z != null) {
            this.i.aI(new com.xunmeng.pinduoduo.arch.foundation.a.e<Boolean>() { // from class: com.xunmeng.pinduoduo.login.LoginFragment.11

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f17016a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
                /* renamed from: c */
                public Boolean get() {
                    boolean z2 = false;
                    com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17016a, false, 8722);
                    if (c.f1422a) {
                        return (Boolean) c.b;
                    }
                    return Boolean.valueOf((LoginFragment.this.z == null || LoginFragment.this.z.getProtocolSelected()) ? true : true);
                }
            });
        }
        Activity activity = this.p;
        if (this.i.s() != 2) {
            z = false;
        }
        j jVar = new j(activity, z, false);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.d_3");
        this.y = jVar;
        jVar.d(new j.a() { // from class: com.xunmeng.pinduoduo.login.LoginFragment.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17017a;

            @Override // com.xunmeng.pinduoduo.login.j.a
            public void c(LoginChannel loginChannel) {
                if (com.android.efix.d.c(new Object[]{loginChannel}, this, f17017a, false, 8715).f1422a) {
                    return;
                }
                int i = AnonymousClass5.f17020a[loginChannel.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            NewEventTrackerUtils.with(LoginFragment.this.getContext()).append("page_el_sn", 1455243).click().track();
                            LoginFragment.this.i.K();
                            return;
                        }
                        return;
                    }
                    NewEventTrackerUtils.with(LoginFragment.this.getContext()).append("page_el_sn", 505680).click().track();
                    LoginFragment.this.i.E();
                    return;
                }
                NewEventTrackerUtils.with(LoginFragment.this.getContext()).append("page_el_sn", 505679).click().track();
                if (LoginFragment.this.p instanceof LoginActivity) {
                    LoginFragment.this.showLoading(com.pushsdk.a.d, LoadingType.BLACK.name);
                    LoginFragment.this.L(com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("auth.to_phone_page_delay_new", "600"), 600L));
                }
            }
        });
        if (!this.p.isFinishing()) {
            this.y.show();
        }
    }

    private void K(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 8893).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073P8\u0005\u0007%s", "0", Integer.valueOf(i));
        NewEventTrackerUtils.with(getContext()).append("page_el_sn", 1630904).append(BaseFragment.EXTRA_KEY_SCENE, 1).append("step", "result").append(Consts.STATUS_CODE, i).append("period", (Object) Long.valueOf(System.currentTimeMillis() - this.r)).append("cellular_type", com.xunmeng.pinduoduo.number.api.a.a()).append("data_switch", com.xunmeng.pinduoduo.number.api.a.c() ? 1 : 0).impr().track();
    }

    private void M(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 8895).f1422a) {
            return;
        }
        if (z) {
            if (this.n) {
                ((LoginActivity) this.p).u(true, true);
                return;
            } else {
                ((LoginActivity) this.p).t(true);
                return;
            }
        }
        boolean z2 = this.i.k;
        long j = this.i.l;
        Logger.logI("LoginFragment", "is show international fragment,service ab:" + z2, "0");
        if (this.n) {
            ((LoginActivity) this.p).q(z2, true, j);
        } else {
            ((LoginActivity) this.p).p(z2, j);
        }
    }

    private void N(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, b, false, 8896).f1422a && Build.VERSION.SDK_INT >= 23 && !com.xunmeng.pinduoduo.util.a.d(this.p)) {
            Activity activity = this.p;
            if (!(activity instanceof LoginActivity) || ((LoginActivity) activity).x() || view.findViewById(R.id.pdd_res_0x7f0913e4) == null) {
                return;
            }
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913e4);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) relativeLayout.getLayoutParams();
            marginLayoutParams.topMargin = com.xunmeng.pinduoduo.util.l.f(relativeLayout);
            relativeLayout.setLayoutParams(marginLayoutParams);
        }
    }

    private void O() {
        PICCDialog pICCDialog;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 8897).f1422a && (pICCDialog = this.x) != null && pICCDialog.isShowing()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Qj", "0");
            this.x.dismiss();
        }
    }

    private void P() {
        j jVar;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 8898).f1422a && (jVar = this.y) != null && jVar.isShowing()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073QT", "0");
            this.y.dismiss();
        }
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void a(com.xunmeng.pinduoduo.login.entity.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, b, false, 8909).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.login.c.c.a(this, aVar);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public MvpBasePresenter createPresenter() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 8818);
        if (c.f1422a) {
            return (MvpBasePresenter) c.b;
        }
        com.xunmeng.pinduoduo.login.c.d dVar = new com.xunmeng.pinduoduo.login.c.d();
        this.i = dVar;
        return dVar;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, b, false, 8811);
        if (c.f1422a) {
            return (View) c.b;
        }
        this.rootView = layoutInflater.inflate(A(), viewGroup, false);
        this.i.P(this.rootView);
        this.channel = com.pushsdk.a.d + this.i.s();
        B();
        if (this.u) {
            N(this.rootView);
        }
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        Activity activity;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 8901);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!this.k && (this.l || this.m)) {
            if (System.currentTimeMillis() - this.j > 2000) {
                ToastUtil.showCustomToast(ImString.get(R.string.back_again_exit));
                this.j = System.currentTimeMillis();
                return true;
            } else if (isAdded() && (activity = this.p) != null) {
                try {
                    activity.moveTaskToBack(true);
                    return true;
                } catch (NullPointerException e) {
                    com.xunmeng.pinduoduo.apm.crash.core.a.l().v(e);
                    return false;
                }
            }
        }
        if (!this.i.t() && isAdded()) {
            Activity activity2 = this.p;
            if (activity2 instanceof com.xunmeng.pinduoduo.api_login.interfaces.b) {
                ((com.xunmeng.pinduoduo.api_login.interfaces.b) activity2).onLoginCallback(false, null, false);
            }
            int d = this.i.r() instanceof ResultAction ? ((ResultAction) this.i.r()).d() : 0;
            Message0 message0 = new Message0(BotMessageConstants.LOGIN_CANCEL);
            message0.put("what", Integer.valueOf(d));
            message0.put("extras", this.i.p());
            MessageCenter.getInstance().send(message0, true);
        }
        return super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, b, false, 8871).f1422a) {
            return;
        }
        if (!aa.a() && isAdded()) {
            int id = view.getId();
            if (id == R.id.pdd_res_0x7f090f28) {
                ProtocolView protocolView = this.z;
                if (protocolView != null && !protocolView.getProtocolSelected()) {
                    com.xunmeng.pinduoduo.login.e.a aVar = new com.xunmeng.pinduoduo.login.e.a(this.p, new Runnable() { // from class: com.xunmeng.pinduoduo.login.LoginFragment.6

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f17021a;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (com.android.efix.d.c(new Object[0], this, f17021a, false, 8718).f1422a) {
                                return;
                            }
                            LoginFragment.this.i.F();
                        }
                    }, new Runnable() { // from class: com.xunmeng.pinduoduo.login.LoginFragment.7

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f17022a;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (com.android.efix.d.c(new Object[0], this, f17022a, false, 8719).f1422a) {
                                return;
                            }
                            LoginFragment.this.i.aO(LoginFragment.this.p, false, false);
                        }
                    });
                    com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.e.a_3");
                    aVar.show();
                    return;
                }
                NewEventTrackerUtils.with(getContext()).append("page_el_sn", 1455244).click().track();
                this.i.F();
                return;
            } else if (id == R.id.pdd_res_0x7f090fbe) {
                ProtocolView protocolView2 = this.z;
                if (protocolView2 != null && !protocolView2.getProtocolSelected()) {
                    com.xunmeng.pinduoduo.login.e.a aVar2 = new com.xunmeng.pinduoduo.login.e.a(this.p, new Runnable() { // from class: com.xunmeng.pinduoduo.login.LoginFragment.8

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f17023a;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (com.android.efix.d.c(new Object[0], this, f17023a, false, 8720).f1422a) {
                                return;
                            }
                            LoginFragment.this.H();
                        }
                    }, new Runnable() { // from class: com.xunmeng.pinduoduo.login.LoginFragment.9

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f17024a;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (com.android.efix.d.c(new Object[0], this, f17024a, false, 8723).f1422a) {
                                return;
                            }
                            LoginFragment.this.i.aO(LoginFragment.this.p, false, false);
                        }
                    });
                    com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.e.a_3");
                    aVar2.show();
                    return;
                }
                NewEventTrackerUtils.with(getContext()).pageElSn(505424).click().track();
                H();
                return;
            } else if (id == R.id.pdd_res_0x7f091c36) {
                NewEventTrackerUtils.with(getContext()).append("page_el_sn", 505610).click().track();
                J();
                return;
            } else if (id == R.id.pdd_res_0x7f091c46) {
                NewEventTrackerUtils.with(getContext()).append("page_el_sn", 505683).click().track();
                this.i.O();
                return;
            } else if (id == R.id.pdd_res_0x7f0917a5) {
                NewEventTrackerUtils.with(getContext()).append("page_el_sn", 505425).click().track();
                I();
                return;
            } else if (id == R.id.pdd_res_0x7f091b78) {
                NewEventTrackerUtils.with(getContext()).append("page_el_sn", 519178).click().track();
                this.k = true;
                this.p.onBackPressed();
                return;
            } else if (id == R.id.pdd_res_0x7f0908e9) {
                boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("ab_login_picc_page_with_wx_login_5350", false);
                O();
                if (s && this.o == 0 && this.i.s() == -1) {
                    NewEventTrackerUtils.with(getContext()).append("page_el_sn", 4020613).impr().track();
                    i iVar = new i(this.p, R.style.pdd_res_0x7f11028a, new a() { // from class: com.xunmeng.pinduoduo.login.LoginFragment.10

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f17015a;

                        @Override // com.xunmeng.pinduoduo.login.LoginFragment.a
                        public void c() {
                            if (com.android.efix.d.c(new Object[0], this, f17015a, false, 8721).f1422a) {
                                return;
                            }
                            NewEventTrackerUtils.with(LoginFragment.this.getContext()).append("page_el_sn", 4020613).click().track();
                            LoginFragment.this.H();
                        }
                    });
                    com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.c_3");
                    this.x = iVar;
                    Window window = iVar.getWindow();
                    if (window != null) {
                        window.setDimAmount(0.8f);
                    }
                } else {
                    NewEventTrackerUtils.with(getContext()).append("page_el_sn", 505682).click().track();
                    PICCDialog pICCDialog = new PICCDialog(this.p, R.style.pdd_res_0x7f11028a);
                    com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.ui.widget.PICCDialog");
                    this.x = pICCDialog;
                }
                if (!this.p.isFinishing()) {
                    this.x.show();
                    return;
                }
                return;
            } else {
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073OB", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{bundle}, this, b, false, 8796).f1422a) {
            return;
        }
        super.onCreate(bundle);
        this.p = getActivity();
        this.q = getArguments();
        registerEvent("login_message", "PDD_ID_CONFIRM_4540", BotMessageConstants.LOGIN_VERIFY_RES, "unbind_login", "loginForceBindMobile");
        this.pddId = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = arguments.getInt("login_style");
            this.o = i;
            if (i == 0) {
                this.eventTrackLoginStyle = GalerieService.APPID_C;
            } else {
                this.eventTrackLoginStyle = String.valueOf(i);
            }
            this.t = arguments.getInt("login_page");
            this.s = arguments.getBoolean("login_can_change_status_bar");
            String string = arguments.getString("refer_page_sn");
            this.loginScene = arguments.getString("login_scene");
            this.u = arguments.getBoolean("is_from_add");
            this.v = arguments.getString("money", com.pushsdk.a.d);
            this.w = arguments.getString("money_url");
            this.i.aB(this.loginScene, string);
        }
        this.n = (!com.xunmeng.pinduoduo.login.a.a.K() || TextUtils.isEmpty(this.loginScene)) ? false : false;
        this.r = System.currentTimeMillis();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8903).f1422a) {
            return;
        }
        super.onDestroy();
        O();
        P();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onFailure(Exception exc) {
        if (com.android.efix.d.c(new Object[]{exc}, this, b, false, 8905).f1422a) {
            return;
        }
        this.i.at();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.b
    public void onLoginCallback(boolean z, String str, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, b, false, 8904).f1422a) {
            return;
        }
        ((com.xunmeng.pinduoduo.api_login.interfaces.b) this.p).onLoginCallback(z, str, z2);
        this.i.u(Boolean.valueOf(z));
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onPddIdChange() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8908).f1422a) {
            return;
        }
        this.pddId = com.xunmeng.pinduoduo.basekit.a.b.b().e();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, b, false, 8899).f1422a) {
            return;
        }
        this.i.ar(message0, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onResponseError(HttpError httpError, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{httpError, jSONObject}, this, b, false, 8906).f1422a) {
            return;
        }
        this.i.au(httpError, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8900).f1422a) {
            return;
        }
        super.onResume();
        if (this.i.i) {
            return;
        }
        this.i.aP();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, b, false, 8864).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        NewEventTrackerUtils.with(getContext()).append("page_el_sn", 505423).impr().track();
        this.i.aD();
        G();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.aimi.android.common.interfaces.TagFactory
    public synchronized Object requestTag() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 8805);
        if (c.f1422a) {
            return c.b;
        }
        return super.requestTag();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.login.LoginFragment$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17020a;

        static {
            int[] iArr = new int[LoginChannel.values().length];
            f17020a = iArr;
            try {
                iArr[LoginChannel.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17020a[LoginChannel.QQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17020a[LoginChannel.WEIBO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private int A() {
        int i = this.o;
        if (i == 6) {
            return R.layout.pdd_res_0x7f0c02bc;
        }
        if (i == 11) {
            return R.layout.pdd_res_0x7f0c02ba;
        }
        if (i == 12) {
            return R.layout.pdd_res_0x7f0c02bb;
        }
        return R.layout.pdd_res_0x7f0c02bd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(final long j) {
        boolean z;
        String str;
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, b, false, 8894).f1422a) {
            return;
        }
        PhoneNumberService phoneNumberService = (PhoneNumberService) Router.build("PhoneNumberService").getModuleService(PhoneNumberService.class);
        com.xunmeng.pinduoduo.number.api.c fuzzyNumber = phoneNumberService.getFuzzyNumber(1001);
        if (fuzzyNumber != null && fuzzyNumber.c && !TextUtils.isEmpty(fuzzyNumber.f18595a)) {
            z = true;
        } else {
            z = false;
        }
        if (j >= 100 && !z) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "LoginFragment#goToPhonePage", new Runnable() { // from class: com.xunmeng.pinduoduo.login.LoginFragment.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f17018a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f17018a, false, 8716).f1422a) {
                        return;
                    }
                    LoginFragment.this.L(j - 100);
                }
            }, 100L);
            return;
        }
        K(phoneNumberService.getStatus(1001).ordinal());
        if (fuzzyNumber != null) {
            str = fuzzyNumber.f18595a;
        } else {
            str = com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073PH\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), str);
        hideLoading();
        M(z);
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onResponseSuccess(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, b, false, 8907).f1422a) {
            return;
        }
        if (str.contains("link_url")) {
            try {
                String optString = com.xunmeng.pinduoduo.aop_defensor.k.a(str).optString("link_url");
                if (TextUtils.isEmpty(optString)) {
                    return;
                }
                String y = com.xunmeng.pinduoduo.apollo.a.l().y("personal.phone_binding_match", "psnl_phone_binding");
                if (!TextUtils.isEmpty(optString) && optString.contains(y)) {
                    Uri.Builder buildUpon = r.a(optString).buildUpon();
                    Uri.Builder appendQueryParameter = buildUpon.appendQueryParameter(Consts.STATUS_CODE, com.pushsdk.a.d + ((PhoneNumberService) Router.build("PhoneNumberService").getModuleService(PhoneNumberService.class)).getStatus(1001).ordinal());
                    optString = appendQueryParameter.appendQueryParameter(GestureAction.ACTION_START, com.pushsdk.a.d + this.r).toString();
                }
                RouterService.getInstance().go(getContext(), optString, null);
            } catch (JSONException e) {
                Logger.logI("LoginFragment", "Response JSONException:" + e, "0");
            }
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "LoginFragment#onResponseSuccess", new Runnable() { // from class: com.xunmeng.pinduoduo.login.LoginFragment.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17019a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f17019a, false, 8717).f1422a) {
                    return;
                }
                LoginFragment.this.finish();
            }
        }, p.c(this.i.U()));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV() {
        int i = 0;
        if (com.android.efix.d.c(new Object[0], this, b, false, 8902).f1422a) {
            return;
        }
        try {
            HashMap hashMap = new HashMap();
            hashMap.putAll(getPageContext());
            int i2 = this.o;
            if (i2 == 0) {
                i2 = 3;
            }
            hashMap.put("login_style", com.pushsdk.a.d + i2);
            if (this.i.r() instanceof ResultAction) {
                i = com.xunmeng.pinduoduo.login.entity.b.a(((ResultAction) this.i.r()).e());
            } else {
                Bundle bundle = this.q;
                if (bundle != null) {
                    i = bundle.getInt("login_type");
                }
            }
            hashMap.put("login_type", com.pushsdk.a.d + i);
            if (this.t == 2) {
                hashMap.put("login_with_avatar_nickname", "0");
                if (TextUtils.equals(this.loginScene, "4")) {
                    hashMap.put("login_from_homepage", "1");
                } else {
                    hashMap.put("login_from_homepage", "0");
                }
            }
            super.statPV(hashMap);
        } catch (Throwable th) {
            PLog.e("LoginFragment", th);
        }
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public boolean onAcceptPhoneService(String str) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onLoadSwitchAccountInfo(String str) {
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onSendsmsCodeSuccess(JSONObject jSONObject) {
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public PDDFragment getFragment() {
        return this;
    }
}
