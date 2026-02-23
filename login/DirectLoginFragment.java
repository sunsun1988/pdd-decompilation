package com.xunmeng.pinduoduo.login;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.api_login.entity.ResultAction;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.login.DirectLoginFragment;
import com.xunmeng.pinduoduo.login.View.ProtocolView;
import com.xunmeng.pinduoduo.login.c.a;
import com.xunmeng.pinduoduo.login.entity.LoginChannel;
import com.xunmeng.pinduoduo.login.j;
import com.xunmeng.pinduoduo.number.api.PhoneNumberService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.PICCDialog;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DirectLoginFragment extends PDDFragment implements View.OnClickListener, a.InterfaceC0707a {
    public static com.android.efix.a b;
    private Bundle A;
    private boolean D;
    private IconSVGView E;
    private boolean F;
    private ProtocolView G;
    private LinearLayout H;
    @EventTrackInfo(key = "channel", value = com.pushsdk.a.d)
    private String channel;
    @EventTrackInfo(key = "login_scene", value = com.pushsdk.a.d)
    private String loginScene;
    @EventTrackInfo(key = "page_name", value = "direct_login")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "30352")
    private String pageSn;
    @EventTrackInfo(key = "pdd_id", value = com.pushsdk.a.d)
    private String pddId;
    private com.xunmeng.pinduoduo.login.c.d q;
    @EventTrackInfo(key = BaseFragment.EXTRA_KEY_SCENE, value = com.pushsdk.a.d)
    private String scene;
    private boolean t;
    private boolean u;
    private boolean v;
    private String w;
    private String x;
    private Activity z;
    private long r = 0;
    private boolean s = false;
    private boolean y = false;
    private boolean B = true;
    String c = ImString.get(R.string.app_login_privacy_toast_2);
    private final PhoneNumberService C = (PhoneNumberService) Router.build("PhoneNumberService").getModuleService(PhoneNumberService.class);
    private boolean I = com.xunmeng.pinduoduo.login.a.a.aq();
    private long J = 0;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.login.DirectLoginFragment$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass5 implements com.xunmeng.pinduoduo.number.api.b<Map<String, String>> {
        AnonymousClass5() {
        }

        @Override // com.xunmeng.pinduoduo.number.api.b
        /* renamed from: b */
        public void accept(final Map<String, String> map) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Login, "DirectLoginFragment#tryLoginByCode", new Runnable(this, map) { // from class: com.xunmeng.pinduoduo.login.b

                /* renamed from: a  reason: collision with root package name */
                private final DirectLoginFragment.AnonymousClass5 f17044a;
                private final Map b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17044a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17044a = this;
                    this.b = map;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(Map map) {
            if (map != null && !map.isEmpty()) {
                String str = (String) l.h(map, "login_credit");
                String str2 = (String) l.h(map, "send_credit");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Op\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", (String) l.h(map, "fuzzy_mobile"), str, str2, Integer.valueOf(l.M(map)));
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(DirectLoginFragment.this.w)) {
                    DirectLoginFragment directLoginFragment = DirectLoginFragment.this;
                    directLoginFragment.T(str, directLoginFragment.w);
                    return;
                } else if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(DirectLoginFragment.this.w)) {
                    DirectLoginFragment.this.q.S(DirectLoginFragment.this.w, str2);
                    DirectLoginFragment.this.q.ag(DirectLoginFragment.this.w, 0);
                    return;
                } else {
                    ToastUtil.showCustomToast(ImString.getStringForAop(DirectLoginFragment.this, R.string.app_login_login_request_fail_toast_direct));
                    DirectLoginFragment.this.S();
                    return;
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073O8", "0");
            DirectLoginFragment.this.S();
            DirectLoginFragment.this.q.aw();
            ToastUtil.showCustomToast(ImString.getStringForAop(DirectLoginFragment.this, R.string.app_login_login_request_fail_toast_direct));
        }
    }

    private void K() {
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, b, false, 8730).f1422a) {
            return;
        }
        Activity activity = this.z;
        if (this.q.s() != -1 && this.q.s() != 2) {
            z = true;
        }
        j jVar = new j(activity, z, true);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.d_3");
        jVar.d(new j.a() { // from class: com.xunmeng.pinduoduo.login.DirectLoginFragment.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16998a;

            @Override // com.xunmeng.pinduoduo.login.j.a
            public void c(LoginChannel loginChannel) {
                if (!com.android.efix.d.c(new Object[]{loginChannel}, this, f16998a, false, 8713).f1422a && DirectLoginFragment.this.q != null && DirectLoginFragment.this.isAdded()) {
                    int i = AnonymousClass7.f17004a[loginChannel.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    DirectLoginFragment.this.q.H();
                                    return;
                                }
                                return;
                            }
                            DirectLoginFragment.this.q.L();
                            return;
                        }
                        NewEventTrackerUtils.with(DirectLoginFragment.this.z).append("page_el_sn", 1141909).click().track();
                        DirectLoginFragment.this.q.F();
                    } else if (DirectLoginFragment.this.L()) {
                    } else {
                        DirectLoginFragment.this.q.aL(new Bundle());
                    }
                }
            }
        });
        if (!this.z.isFinishing()) {
            jVar.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean L() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 8731);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.z instanceof LoginActivity) {
            boolean z = this.q.k;
            long j = this.q.l;
            Logger.logI("Pdd.DirectLoginFragment", "is show international fragment,service ab:" + z, "0");
            ((LoginActivity) this.z).p(z, j);
            return true;
        }
        return false;
    }

    private void M() {
        int i;
        int i2;
        IconSVGView iconSVGView;
        if (com.android.efix.d.c(new Object[0], this, b, false, 8734).f1422a) {
            return;
        }
        this.D = h.c();
        if (this.I) {
            this.D = false;
            ProtocolView protocolView = (ProtocolView) com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f090243);
            this.G = protocolView;
            protocolView.setVisibility(0);
            this.G.c(1);
            LinearLayout linearLayout = (LinearLayout) com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f0908e9);
            this.H = linearLayout;
            ((RelativeLayout.LayoutParams) linearLayout.getLayoutParams()).bottomMargin = ScreenUtil.dip2px(43.0f);
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091ec2), 8);
        }
        if (this.D) {
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091ec2), 0);
        } else if (!this.I) {
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091e9d), 0);
        }
        int[] iArr = {R.id.pdd_res_0x7f090e3b, R.id.pdd_res_0x7f091bcf, R.id.pdd_res_0x7f091c36, R.id.pdd_res_0x7f091c46, R.id.pdd_res_0x7f091c4a, R.id.pdd_res_0x7f091c44, R.id.pdd_res_0x7f091c45, R.id.pdd_res_0x7f090dd7, R.id.pdd_res_0x7f0917a5, R.id.pdd_res_0x7f091b78, R.id.pdd_res_0x7f0908e9};
        if (this.I) {
            iArr = new int[]{R.id.pdd_res_0x7f090e3b, R.id.pdd_res_0x7f091bcf, R.id.pdd_res_0x7f091c36, R.id.pdd_res_0x7f090dd7, R.id.pdd_res_0x7f0917a5, R.id.pdd_res_0x7f091b78, R.id.pdd_res_0x7f0908e9};
        }
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            com.xunmeng.pinduoduo.login.util.b.f(this.rootView, l.b(iArr, i3)).setOnClickListener(this);
        }
        String string = ImString.getString((int) R.string.app_login_privacy_new);
        String string2 = ImString.getString((int) R.string.app_login_service_contract);
        String string3 = ImString.getString((int) R.string.app_login_privacy_policy);
        int indexOf = string.indexOf(string2);
        int m = l.m(string2) + indexOf;
        int indexOf2 = string.indexOf(string3);
        int m2 = l.m(string3) + indexOf2;
        if (!this.I) {
            SpannableString spannableString = new SpannableString(ImString.getStringForAop(this, R.string.app_login_privacy_new));
            spannableString.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#076FFF")), indexOf, m, 33);
            spannableString.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#076FFF")), indexOf2, m2, 33);
            l.O((TextView) com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091c46), spannableString);
        }
        h.b(this.z, this.rootView);
        l.O((TextView) com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091c84), this.w);
        TextView textView = (TextView) com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091c37);
        l.O(textView, this.q.az());
        if (this.y || this.q.s() == 3) {
            textView.setVisibility(4);
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091c36), 4);
        }
        if (this.v) {
            textView.setVisibility(4);
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091c36), 4);
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091e01), 0);
            NewEventTrackerUtils.with(getContext()).append("page_el_sn", 5883199).impr().track();
            NewEventTrackerUtils.with(getContext()).append("page_el_sn", 5883200).impr().track();
            com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f090c88).setOnClickListener(this);
            com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f090bb6).setOnClickListener(this);
        }
        if (this.q.r() instanceof ResultAction) {
            Bundle e = ((ResultAction) this.q.r()).e();
            N(com.xunmeng.pinduoduo.login.entity.b.a(e), e);
        } else {
            Bundle bundle = this.A;
            if (bundle != null) {
                N(bundle.getInt("login_type"), null);
            }
        }
        View f = com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f090f9b);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) f.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        }
        layoutParams.setMargins(0, ScreenUtil.dip2px(this.y ? 162.0f : 136.0f), 0, 0);
        f.setLayoutParams(layoutParams);
        if (!this.y) {
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f09051a), 8);
        } else {
            l.O((TextView) this.rootView.findViewById(R.id.tv_title), ImString.getStringForAop(this, R.string.app_login_phone_title));
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f0917a5), 4);
            l.T(this.rootView.findViewById(R.id.pdd_res_0x7f090afc), 0);
        }
        TextView textView2 = (TextView) com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f0905bf);
        textView2.setVisibility(8);
        if (l.R("CU", this.x)) {
            i = R.string.app_login_phone_support_CU;
            i2 = R.string.app_login_user_privacy_cu;
        } else if (l.R("CT", this.x)) {
            i = R.string.app_login_phone_support_CT;
            i2 = R.string.app_login_user_privacy_ct;
        } else if (l.R("CM", this.x)) {
            i = R.string.app_login_phone_support_CM;
            i2 = R.string.app_login_user_privacy_cm;
        } else {
            i = -1;
            i2 = -1;
        }
        NewEventTrackerUtils.with(this.z).append("page_el_sn", 1141904).append("cellular_type", com.xunmeng.pinduoduo.number.api.a.a()).append("data_switch", com.xunmeng.pinduoduo.number.api.a.c() ? 1 : 0).impr().track();
        if (i == -1) {
            textView2.setVisibility(8);
            return;
        }
        textView2.setVisibility(0);
        l.O(textView2, ImString.getString(i));
        NewEventTrackerUtils.with(getContext()).append("page_el_sn", 1411541).impr().track();
        if (!this.I) {
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091c46), 8);
            if (AbTest.instance().isFlowControl("ab_app_login_direct_show_protocol_operator_6390", true)) {
                l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f090fad), 0);
            }
            l.O((TextView) com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091c45), ImString.getString(i2));
        } else {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams2.addRule(3, R.id.pdd_res_0x7f090243);
            layoutParams2.topMargin = ScreenUtil.dip2px(32.0f);
        }
        if (this.D) {
            TextView textView3 = (TextView) com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091c49);
            textView3.setVisibility(0);
            l.O(textView3, ImString.get(R.string.app_login_privacy_check) + ImString.getString(i2));
            IconSVGView iconSVGView2 = (IconSVGView) com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f09125d);
            this.E = iconSVGView2;
            iconSVGView2.setVisibility(0);
            this.E.setOnClickListener(this);
            if (com.xunmeng.pinduoduo.login.a.a.Z() && com.aimi.android.common.build.a.l && (iconSVGView = this.E) != null) {
                this.F = true;
                iconSVGView.setTextAndColor(ImString.getString((int) R.string.app_login_icon_font_protocol_selected), "#E02E24");
            }
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091966), 8);
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091c45), 8);
            LinearLayout linearLayout2 = (LinearLayout) com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f090fab);
            linearLayout2.setPadding(ScreenUtil.dip2px(38.0f), 0, ScreenUtil.dip2px(38.0f), 0);
            linearLayout2.setGravity(48);
            View f2 = com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f090e3b);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) f2.getLayoutParams();
            marginLayoutParams.topMargin = ScreenUtil.dip2px(100.0f);
            f2.setLayoutParams(marginLayoutParams);
        }
    }

    private void N(int i, Bundle bundle) {
        boolean z;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{new Integer(i), bundle}, this, b, false, 8741).f1422a) {
            return;
        }
        if ((bundle != null && bundle.getBoolean("force_login", false)) || i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.t = z;
        if ((bundle == null || !bundle.getBoolean("recommend_login", false)) && i != 1) {
            z2 = false;
        }
        this.u = z2;
        if (this.t) {
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f0917a5), 4);
        } else if (z2) {
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f0917a5), 4);
            l.T(com.xunmeng.pinduoduo.login.util.b.f(this.rootView, R.id.pdd_res_0x7f091b78), 0);
            NewEventTrackerUtils.with(this.z).append("page_el_sn", 519178).impr().track();
        }
    }

    private boolean O(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, b, false, 8744);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            boolean z = this.F;
            if (TextUtils.isEmpty(str)) {
                str = ImString.get(R.string.app_login_privacy_toast);
            }
            IconSVGView iconSVGView = this.E;
            if (iconSVGView != null && iconSVGView.getVisibility() == 0 && !z) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073OX", "0");
                ToastUtil.showCustomToast(str);
            }
        } catch (Exception unused) {
        }
        return true;
    }

    private void P(boolean z) {
        IconSVGView iconSVGView;
        int i;
        String str;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 8753).f1422a && (iconSVGView = this.E) != null) {
            boolean z2 = true ^ this.F;
            this.F = z2;
            if (z2) {
                i = R.string.app_login_icon_font_protocol_selected;
            } else {
                i = R.string.app_login_icon_font_protocol_normal;
            }
            String string = ImString.getString(i);
            if (this.F) {
                str = "#E02E24";
            } else {
                str = "#9C9C9C";
            }
            iconSVGView.setTextAndColor(string, str);
            Activity activity = this.z;
            if ((activity instanceof LoginActivity) && z) {
                ((LoginActivity) activity).w(this.E, this.F);
            }
        }
    }

    private void Q(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, b, false, 8773).f1422a) {
            return;
        }
        RouterService.getInstance().go(this.z, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8776).f1422a) {
            return;
        }
        this.C.oneKeyLogin(1001, 10001, new AnonymousClass5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8778).f1422a || L()) {
            return;
        }
        this.q.aL(new Bundle());
    }

    private void U(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 8799).f1422a) {
            return;
        }
        if (z) {
            ActivityToastUtil.showActivityToast(getActivity(), ImString.getString((int) R.string.app_login_login_request_fail_toast_direct));
        }
        this.q.aw();
        ThreadPool.getInstance().uiTask(ThreadBiz.Login, "DirectLoginFragment#dealWithError", new Runnable(this) { // from class: com.xunmeng.pinduoduo.login.a

            /* renamed from: a  reason: collision with root package name */
            private final DirectLoginFragment f17042a;

            @Override // java.lang.Runnable
            public void run() {
                this.f17042a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17042a = this;
            }
        });
    }

    private void V(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, b, false, 8819).f1422a && Build.VERSION.SDK_INT >= 23 && !com.xunmeng.pinduoduo.util.a.d(this.z)) {
            Activity activity = this.z;
            if (!(activity instanceof LoginActivity) || ((LoginActivity) activity).x()) {
                return;
            }
            RelativeLayout relativeLayout = (RelativeLayout) com.xunmeng.pinduoduo.login.util.b.f(view, R.id.pdd_res_0x7f0907c6);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) relativeLayout.getLayoutParams();
            marginLayoutParams.topMargin = com.xunmeng.pinduoduo.util.l.f(relativeLayout);
            relativeLayout.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void a(com.xunmeng.pinduoduo.login.entity.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, b, false, 8826).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.login.c.c.a(this, aVar);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public MvpBasePresenter createPresenter() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 8812);
        if (c.f1422a) {
            return (MvpBasePresenter) c.b;
        }
        com.xunmeng.pinduoduo.login.c.d dVar = new com.xunmeng.pinduoduo.login.c.d();
        this.q = dVar;
        return dVar;
    }

    public void d() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8760).f1422a) {
            return;
        }
        Q("user_agreement.html?refer_page_name=terms_list&refer_page_id=10151_1574686858096_V44Ol2PGIx&refer_page_sn=10151");
    }

    public void e() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8766).f1422a) {
            return;
        }
        Q("private_policy.html?refer_page_name=terms_list&refer_page_id=10151_1574686896629_xyoJoUypze&refer_page_sn=10151");
    }

    public void f() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8769).f1422a) {
            return;
        }
        String str = null;
        if (l.R("CU", this.x)) {
            str = "service_agreement_unicom.html";
        } else if (l.R("CT", this.x)) {
            str = "service_agreement_telecom.html";
        } else if (l.R("CM", this.x)) {
            str = "service_agreement_cmcc.html";
        }
        if (!TextUtils.isEmpty(str)) {
            Q(str);
        }
    }

    public void g(View view, boolean z) {
        IconSVGView iconSVGView;
        if (!com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 8822).f1422a && (iconSVGView = this.E) != null && view != iconSVGView && this.F != z) {
            P(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, b, false, 8732);
        if (c.f1422a) {
            return (View) c.b;
        }
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c02b8, viewGroup, false);
        this.q.P(this.rootView);
        this.channel = com.pushsdk.a.d + this.q.s();
        M();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073OL\u0005\u0007%s", "0", Boolean.valueOf(this.y));
        if (this.B) {
            V(this.rootView);
        }
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 8785);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!this.s && (this.t || this.u)) {
            if (System.currentTimeMillis() - this.r > 2000) {
                ToastUtil.showCustomToast(ImString.get(R.string.back_again_exit));
                this.r = System.currentTimeMillis();
                return true;
            }
            this.z.moveTaskToBack(true);
            return true;
        }
        if (!this.q.t() && isAdded()) {
            Activity activity = this.z;
            if (activity instanceof com.xunmeng.pinduoduo.api_login.interfaces.b) {
                ((com.xunmeng.pinduoduo.api_login.interfaces.b) activity).onLoginCallback(false, null, false);
            }
            int d = this.q.r() instanceof ResultAction ? ((ResultAction) this.q.r()).d() : 0;
            Message0 message0 = new Message0(BotMessageConstants.LOGIN_CANCEL);
            message0.put("what", Integer.valueOf(d));
            message0.put("extras", this.q.p());
            MessageCenter.getInstance().send(message0, true);
        }
        return super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ProtocolView protocolView;
        Runnable runnable;
        if (com.android.efix.d.c(new Object[]{view}, this, b, false, 8747).f1422a) {
            return;
        }
        if (aa.a()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Pj", "0");
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090e3b) {
            if ((this.D && !this.F) || (this.I && (protocolView = this.G) != null && !protocolView.b)) {
                Activity activity = this.z;
                Runnable runnable2 = new Runnable() { // from class: com.xunmeng.pinduoduo.login.DirectLoginFragment.2
                    @Override // java.lang.Runnable
                    public void run() {
                        NewEventTrackerUtils.with(DirectLoginFragment.this.z).append("page_el_sn", 1141904).click().track();
                        DirectLoginFragment.this.R();
                    }
                };
                Runnable runnable3 = new Runnable() { // from class: com.xunmeng.pinduoduo.login.DirectLoginFragment.3
                    @Override // java.lang.Runnable
                    public void run() {
                        DirectLoginFragment.this.q.aO(DirectLoginFragment.this.z, false, true);
                    }
                };
                if (this.I) {
                    runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.login.DirectLoginFragment.4
                        @Override // java.lang.Runnable
                        public void run() {
                        }
                    };
                } else {
                    runnable = null;
                }
                com.xunmeng.pinduoduo.login.e.a aVar = new com.xunmeng.pinduoduo.login.e.a(activity, runnable2, runnable3, runnable, 1);
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.e.a_3");
                aVar.show();
            } else if (O(this.c)) {
                NewEventTrackerUtils.with(this.z).append("page_el_sn", 1141904).click().track();
                R();
            }
        } else if (id == R.id.pdd_res_0x7f091bcf) {
            NewEventTrackerUtils.with(this.z).append("page_el_sn", 1141905).click().track();
            if (L()) {
                return;
            }
            this.q.aL(new Bundle());
        } else if (id == R.id.pdd_res_0x7f091c36) {
            NewEventTrackerUtils.with(this.z).append("page_el_sn", 1141907).click().track();
            K();
        } else if (id == R.id.pdd_res_0x7f091c46) {
            this.q.O();
        } else if (id == R.id.pdd_res_0x7f091c4a) {
            d();
        } else if (id == R.id.pdd_res_0x7f091c44) {
            e();
        } else if (id == R.id.pdd_res_0x7f091c45) {
            f();
        } else if (id != R.id.pdd_res_0x7f0917a5 && id != R.id.pdd_res_0x7f090dd7) {
            if (id == R.id.pdd_res_0x7f091b78) {
                this.s = true;
                this.z.onBackPressed();
            } else if (id == R.id.pdd_res_0x7f0908e9) {
                PICCDialog pICCDialog = new PICCDialog(this.z, R.style.pdd_res_0x7f11028a);
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.ui.widget.PICCDialog");
                pICCDialog.show();
            } else if (id == R.id.pdd_res_0x7f090c88) {
                NewEventTrackerUtils.with(getContext()).append("page_el_sn", 5883199).click().track();
                this.q.H();
            } else if (id == R.id.pdd_res_0x7f090bb6) {
                NewEventTrackerUtils.with(getContext()).append("page_el_sn", 5883200).click().track();
                this.q.F();
            } else if (id == R.id.pdd_res_0x7f09125d) {
                P(true);
            }
        } else {
            this.s = true;
            this.z.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        if (com.android.efix.d.c(new Object[]{bundle}, this, b, false, 8725).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073O9\u0005\u0007%s", "0", Integer.valueOf(hashCode()));
        super.onCreate(bundle);
        this.z = getActivity();
        registerEvent("login_message", "PDD_ID_CONFIRM_4540", BotMessageConstants.LOGIN_VERIFY_RES, BotMessageConstants.CAPTCHA_AUTH_VERIFY_RES, "unbind_login", "loginForceBindMobile");
        Bundle arguments = getArguments();
        this.A = arguments;
        if (arguments != null) {
            this.y = arguments.getBoolean("is_from_other_login");
            this.B = this.A.getBoolean("init_status_bar", true);
            this.loginScene = this.A.getString("login_scene");
            this.q.aB(this.loginScene, this.A.getString("refer_page_sn"));
            this.v = this.A.getBoolean("show_qq_wx_icon", false);
        }
        if (!this.y) {
            str = "0";
        } else {
            str = "1";
        }
        this.scene = str;
        this.pddId = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        com.xunmeng.pinduoduo.number.api.c fuzzyNumber = this.C.getFuzzyNumber(1001);
        if (fuzzyNumber != null) {
            this.x = fuzzyNumber.b;
            String str2 = fuzzyNumber.f18595a;
            this.w = str2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Oo\u0005\u0007%s\u0005\u0007%s", "0", str2, this.x);
        }
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onFailure(Exception exc) {
        if (com.android.efix.d.c(new Object[]{exc}, this, b, false, 8793).f1422a) {
            return;
        }
        Logger.i("Pdd.DirectLoginFragment", "onFailure Exception %s", exc);
        U(true);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.b
    public void onLoginCallback(boolean z, String str, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, b, false, 8809).f1422a) {
            return;
        }
        ((com.xunmeng.pinduoduo.api_login.interfaces.b) this.z).onLoginCallback(z, str, z2);
        this.q.u(Boolean.valueOf(z));
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onPddIdChange() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8807).f1422a) {
            return;
        }
        this.pddId = com.xunmeng.pinduoduo.basekit.a.b.b().e();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, b, false, 8790).f1422a) {
            return;
        }
        this.q.ar(message0, this.w);
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onResponseError(HttpError httpError, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{httpError, jSONObject}, this, b, false, 8795).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Pv\u0005\u0007%s", "0", httpError);
        if (httpError.getError_code() == 43021) {
            U(false);
            this.q.au(httpError, jSONObject);
        } else if (httpError.getError_code() == -999) {
            if (this.y) {
                U(true);
            }
        } else {
            U(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onResponseSuccess(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, b, false, 8801).f1422a) {
            return;
        }
        this.q.aw();
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "DirectLoginFragment#onResponseSuccess", new Runnable() { // from class: com.xunmeng.pinduoduo.login.DirectLoginFragment.6
            @Override // java.lang.Runnable
            public void run() {
                DirectLoginFragment.this.finish();
            }
        }, p.c(this.q.U()));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8728).f1422a) {
            return;
        }
        super.onResume();
        if (this.q.i) {
            return;
        }
        this.q.aP();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onSendsmsCodeSuccess(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, b, false, 8803).f1422a) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("phone_number", this.w);
        bundle.putString("send_credit", this.q.q());
        bundle.putBoolean("from_direct_login", true);
        if (jSONObject != null && !com.xunmeng.pinduoduo.login.a.a.U()) {
            bundle.putLong("count_down_remaining_time", jSONObject.optLong("count_down_remaining_time"));
        }
        ((LoginActivity) this.z).r(bundle);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, b, false, 8733).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        this.q.aD();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8816).f1422a) {
            return;
        }
        try {
            super.statPV(getPageContext());
        } catch (Throwable th) {
            PLog.e("Pdd.DirectLoginFragment", th);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.login.DirectLoginFragment$7  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass7 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17004a;

        static {
            int[] iArr = new int[LoginChannel.values().length];
            f17004a = iArr;
            try {
                iArr[LoginChannel.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17004a[LoginChannel.QQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17004a[LoginChannel.WEIBO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17004a[LoginChannel.WX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, b, false, 8781).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ticket", str);
            jSONObject.put("device_id", MD5Utils.digest(com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.login.DirectLoginFragment")));
            jSONObject.put("fuzzy_mobile", str2);
            PLog.logI("Pdd.DirectLoginFragment", jSONObject.toString(), "0");
        } catch (JSONException e) {
            PLog.logE("Pdd.DirectLoginFragment", e.getMessage(), "0");
        }
        com.xunmeng.pinduoduo.login.util.a.o(LoginInfo.LoginType.Phone.app_id);
        this.q.W(ImString.getString((int) R.string.app_login_login_loading), LoadingType.BLACK.name);
        this.q.w(jSONObject, com.xunmeng.pinduoduo.login.a.a.r());
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        FragmentActivity activity;
        FragmentActivity activity2;
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.J;
        if (j != 0 && currentTimeMillis - j <= 500) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073PU", "0");
            return;
        }
        this.J = currentTimeMillis;
        if (L()) {
            if (this.y && (activity2 = getActivity()) != null && activity2.getSupportFragmentManager() != null) {
                activity2.getSupportFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
                return;
            }
            return;
        }
        this.q.aL(new Bundle());
        if (this.y && (activity = getActivity()) != null && activity.getSupportFragmentManager() != null) {
            activity.getSupportFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
        }
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public boolean onAcceptPhoneService(String str) {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onLoadSwitchAccountInfo(String str) {
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public PDDFragment getFragment() {
        return this;
    }
}
