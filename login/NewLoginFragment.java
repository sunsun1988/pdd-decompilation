package com.xunmeng.pinduoduo.login;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.api_login.entity.ResultAction;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.login.View.ProtocolView;
import com.xunmeng.pinduoduo.login.c.a;
import com.xunmeng.pinduoduo.login.entity.LoginChannel;
import com.xunmeng.pinduoduo.login.j;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.PICCDialog;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.af;
import com.xunmeng.pinduoduo.util.l;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NewLoginFragment extends PDDFragment implements View.OnClickListener, a.InterfaceC0707a {
    public static com.android.efix.a b;
    private static HashMap<String, Long> t = new HashMap<>(1, 1.0f);
    @EventTrackInfo(key = "channel", value = com.pushsdk.a.d)
    private String channel;
    private com.xunmeng.pinduoduo.login.c.d h;
    private EditText i;
    private EditText j;
    private TextView k;
    @EventTrackInfo(key = "login_scene", value = com.pushsdk.a.d)
    private String loginScene;
    private InputMethodManager n;
    private boolean o;
    private boolean p;
    @EventTrackInfo(key = "page_name", value = "login")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10169")
    private String pageSn;
    @EventTrackInfo(key = "pdd_id", value = com.pushsdk.a.d)
    private String pddId;
    private Activity q;
    private Bundle r;
    private com.xunmeng.pinduoduo.login.util.c u;
    private ProtocolView v;
    private com.xunmeng.pinduoduo.login.e.a w;
    private boolean l = false;
    private long m = 0;
    private HashMap<String, Long> s = new HashMap<>();

    private void A() {
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, b, false, 8813).f1422a) {
            return;
        }
        Activity activity = this.q;
        if (this.h.s() != -1 && this.h.s() != 2) {
            z = true;
        }
        j jVar = new j(activity, z, true);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.d_3");
        jVar.d(new j.a() { // from class: com.xunmeng.pinduoduo.login.NewLoginFragment.6
            @Override // com.xunmeng.pinduoduo.login.j.a
            public void c(LoginChannel loginChannel) {
                int i = AnonymousClass8.f17032a[loginChannel.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                NewEventTrackerUtils.with(NewLoginFragment.this.getContext()).append("page_el_sn", 508528).click().track();
                                NewLoginFragment.this.h.A(false);
                                NewLoginFragment.this.h.G();
                            }
                        } else {
                            NewEventTrackerUtils.with(NewLoginFragment.this.getContext()).append("page_el_sn", 1455206).click().track();
                            NewLoginFragment.this.h.K();
                        }
                    } else {
                        NewEventTrackerUtils.with(NewLoginFragment.this.getContext()).append("page_el_sn", 508529).click().track();
                        NewLoginFragment.this.h.E();
                    }
                } else {
                    NewLoginFragment.this.h.aL(null);
                }
                if (NewLoginFragment.this.w != null) {
                    NewLoginFragment.this.w.dismiss();
                }
            }
        });
        jVar.show();
    }

    private void B(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, b, false, 8854).f1422a && Build.VERSION.SDK_INT >= 23 && !com.xunmeng.pinduoduo.util.a.d(this.q)) {
            Activity activity = this.q;
            if (!(activity instanceof LoginActivity) || ((LoginActivity) activity).x()) {
                return;
            }
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0907c8);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) relativeLayout.getLayoutParams();
            marginLayoutParams.topMargin = l.f(relativeLayout);
            relativeLayout.setLayoutParams(marginLayoutParams);
        }
    }

    private void x() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8783).f1422a) {
            return;
        }
        int[] iArr = {R.id.pdd_res_0x7f091c36, R.id.pdd_res_0x7f0908e9, R.id.pdd_res_0x7f091c46, R.id.pdd_res_0x7f0917a5, R.id.pdd_res_0x7f091b78, R.id.pdd_res_0x7f090fd1};
        this.i = (EditText) this.rootView.findViewById(R.id.pdd_res_0x7f09061f);
        this.j = (EditText) this.rootView.findViewById(R.id.pdd_res_0x7f090627);
        this.k = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091c37);
        for (int i = 0; i < 6; i++) {
            this.rootView.findViewById(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i)).setOnClickListener(this);
        }
        this.rootView.setOnClickListener(this);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, this.h.az());
        if (this.h.s() == 3) {
            this.k.setVisibility(4);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091c36), 4);
        } else {
            NewEventTrackerUtils.with(getContext()).pageElSn(508527).impr().track();
        }
        this.u.g();
        y();
        if (this.h.r() instanceof ResultAction) {
            Bundle e = ((ResultAction) this.h.r()).e();
            z(com.xunmeng.pinduoduo.login.entity.b.a(e), e);
        } else {
            Bundle bundle = this.r;
            if (bundle != null) {
                z(bundle.getInt("login_type"), null);
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091969), ImString.getString((int) R.string.app_login_phone_title));
        String string = ImString.getString((int) R.string.app_login_privacy_new);
        String string2 = ImString.getString((int) R.string.app_login_service_contract);
        String string3 = ImString.getString((int) R.string.app_login_privacy_policy);
        int indexOf = string.indexOf(string2);
        int indexOf2 = string.indexOf(string3);
        SpannableString spannableString = new SpannableString(ImString.getStringForAop(this, R.string.app_login_privacy_new));
        spannableString.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#076FFF")), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(string2) + indexOf, 33);
        spannableString.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#076FFF")), indexOf2, com.xunmeng.pinduoduo.aop_defensor.l.m(string3) + indexOf2, 33);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091c46), spannableString);
    }

    private void y() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8787).f1422a) {
            return;
        }
        this.rootView.findViewById(R.id.pdd_res_0x7f090fae).setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.login.NewLoginFragment.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        this.rootView.findViewById(R.id.pdd_res_0x7f090f11).setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.login.NewLoginFragment.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
    }

    private void z(int i, Bundle bundle) {
        boolean z;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{new Integer(i), bundle}, this, b, false, 8791).f1422a) {
            return;
        }
        if ((bundle != null && bundle.getBoolean("force_login", false)) || i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.o = z;
        if ((bundle == null || !bundle.getBoolean("recommend_login", false)) && i != 1) {
            z2 = false;
        }
        this.p = z2;
        if (this.o) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.rootView.findViewById(R.id.pdd_res_0x7f0917a5), 4);
        } else if (z2) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.rootView.findViewById(R.id.pdd_res_0x7f0917a5), 4);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091b78), 0);
            NewEventTrackerUtils.with(getContext()).append("page_el_sn", 519178).impr().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void a(com.xunmeng.pinduoduo.login.entity.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, b, false, 8858).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.login.c.c.a(this, aVar);
    }

    public void c() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8808).f1422a) {
            return;
        }
        String l = com.xunmeng.pinduoduo.aop_defensor.l.l(this.i.getText().toString());
        String l2 = com.xunmeng.pinduoduo.aop_defensor.l.l(this.j.getText().toString());
        String ay = this.h.ay();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mobile", l);
            jSONObject.put("code", l2);
            if (!TextUtils.isEmpty(ay)) {
                jSONObject.put("touchevent", ay);
            }
        } catch (JSONException e) {
            PLog.logE("NewLoginFragment", e.getMessage(), "0");
        }
        com.xunmeng.pinduoduo.login.util.a.o(LoginInfo.LoginType.Phone.app_id);
        this.h.W(ImString.getString((int) R.string.app_login_login_loading), LoadingType.BLACK.name);
        this.h.v(jSONObject, 2);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public MvpBasePresenter createPresenter() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 8774);
        if (c.f1422a) {
            return (MvpBasePresenter) c.b;
        }
        com.xunmeng.pinduoduo.login.c.d dVar = new com.xunmeng.pinduoduo.login.c.d();
        this.h = dVar;
        return dVar;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, b, false, 8768);
        if (c.f1422a) {
            return (View) c.b;
        }
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c02b9, viewGroup, false);
        this.h.P(this.rootView);
        this.channel = com.pushsdk.a.d + this.h.s();
        this.u = new com.xunmeng.pinduoduo.login.util.c(this.rootView, this.h, this);
        x();
        this.h.R();
        Bundle bundle2 = this.r;
        if (bundle2 != null && bundle2.getBoolean("is_from_add")) {
            B(this.rootView);
        }
        if (com.xunmeng.pinduoduo.login.a.a.W() && af.h(getContext())) {
            B(this.rootView);
        }
        if (com.xunmeng.pinduoduo.login.a.a.ai()) {
            ProtocolView protocolView = (ProtocolView) this.rootView.findViewById(R.id.pdd_res_0x7f090244);
            this.v = protocolView;
            protocolView.c(2);
            this.v.setVisibility(0);
        } else if (h.c()) {
            this.v = (ProtocolView) this.rootView.findViewById(R.id.pdd_res_0x7f090fab);
        }
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public boolean onAcceptPhoneService(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, b, false, 8849);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.aop_defensor.l.l(this.i.getText().toString()))) {
            return false;
        }
        this.i.setText(str);
        this.j.requestFocus();
        return true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 8827);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!this.l && (this.o || this.p)) {
            if (System.currentTimeMillis() - this.m > 2000) {
                ToastUtil.showCustomToast(ImString.get(R.string.back_again_exit));
                this.m = System.currentTimeMillis();
                return true;
            }
            this.q.moveTaskToBack(true);
            return true;
        }
        if (!this.h.t() && isAdded()) {
            Activity activity = this.q;
            if (activity instanceof com.xunmeng.pinduoduo.api_login.interfaces.b) {
                ((com.xunmeng.pinduoduo.api_login.interfaces.b) activity).onLoginCallback(false, null, false);
            }
            int d = this.h.r() instanceof ResultAction ? ((ResultAction) this.h.r()).d() : 0;
            Message0 message0 = new Message0(BotMessageConstants.LOGIN_CANCEL);
            message0.put("what", Integer.valueOf(d));
            message0.put("extras", this.h.p());
            MessageCenter.getInstance().send(message0, true);
        }
        return super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(final View view) {
        Runnable runnable;
        if (com.android.efix.d.c(new Object[]{view}, this, b, false, 8798).f1422a) {
            return;
        }
        if (aa.a()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073OO", "0");
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091c36) {
            NewEventTrackerUtils.with(getContext()).append("page_el_sn", 508527).click().track();
            hideSoftInputFromWindow(this.q, view);
            A();
        } else if (id == R.id.pdd_res_0x7f091c46) {
            this.h.O();
        } else if (id == R.id.pdd_res_0x7f0917a5) {
            NewEventTrackerUtils.with(getContext()).append("page_el_sn", 508949).click().track();
            this.l = true;
            this.q.onBackPressed();
        } else if (id == R.id.pdd_res_0x7f091b78) {
            NewEventTrackerUtils.with(getContext()).append("page_el_sn", 519178).click().track();
            this.l = true;
            this.q.onBackPressed();
        } else if (id == R.id.pdd_res_0x7f0908e9) {
            PICCDialog pICCDialog = new PICCDialog(this.q, R.style.pdd_res_0x7f11028a);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.ui.widget.PICCDialog");
            pICCDialog.show();
        } else if (id == R.id.pdd_res_0x7f090fd1) {
            String k = this.u.k();
            if (!TextUtils.isEmpty(k)) {
                ActivityToastUtil.showActivityToast(this.q, k);
                return;
            }
            NewEventTrackerUtils.with(getContext()).append("page_el_sn", 508525).click().track();
            ProtocolView protocolView = this.v;
            if (protocolView != null && !protocolView.getProtocolSelected()) {
                Context context = getContext();
                Runnable runnable2 = new Runnable() { // from class: com.xunmeng.pinduoduo.login.NewLoginFragment.3
                    @Override // java.lang.Runnable
                    public void run() {
                        NewLoginFragment.this.c();
                        NewLoginFragment newLoginFragment = NewLoginFragment.this;
                        newLoginFragment.hideSoftInputFromWindow(newLoginFragment.q, view);
                    }
                };
                Runnable runnable3 = new Runnable() { // from class: com.xunmeng.pinduoduo.login.NewLoginFragment.4
                    @Override // java.lang.Runnable
                    public void run() {
                        NewLoginFragment.this.h.aO(NewLoginFragment.this.q, false, false);
                    }
                };
                if (com.xunmeng.pinduoduo.login.a.a.ai()) {
                    runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.login.NewLoginFragment.5
                        @Override // java.lang.Runnable
                        public void run() {
                        }
                    };
                } else {
                    runnable = null;
                }
                com.xunmeng.pinduoduo.login.e.a aVar = new com.xunmeng.pinduoduo.login.e.a(context, runnable2, runnable3, runnable, 2);
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.e.a_3");
                this.w = aVar;
                aVar.show();
                return;
            }
            c();
            hideSoftInputFromWindow(this.q, view);
        } else {
            this.n.hideSoftInputFromWindow(view.getWindowToken(), 2);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, b, false, 8758).f1422a) {
            return;
        }
        super.onCreate(bundle);
        this.q = getActivity();
        Bundle arguments = getArguments();
        this.r = arguments;
        if (arguments != null) {
            this.loginScene = arguments.getString("login_scene");
            this.h.aB(this.loginScene, this.r.getString("refer_page_sn"));
        }
        registerEvent(BotMessageConstants.REGISTER_START_COUNT_DOWN, BotMessageConstants.CAPTCHA_AUTH_VERIFY_RES, "login_message", BotMessageConstants.LOGIN_VERIFY_RES, "PDD_ID_CONFIRM_4540", "unbind_login", "loginForceBindMobile");
        this.n = (InputMethodManager) this.q.getSystemService("input_method");
        this.pddId = com.xunmeng.pinduoduo.basekit.a.b.b().e();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8765).f1422a) {
            return;
        }
        this.u.l();
        this.h.ax();
        super.onDestroyView();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onFailure(Exception exc) {
        if (com.android.efix.d.c(new Object[]{exc}, this, b, false, 8835).f1422a) {
            return;
        }
        this.h.at();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.b
    public void onLoginCallback(boolean z, String str, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, b, false, 8833).f1422a) {
            return;
        }
        ((com.xunmeng.pinduoduo.api_login.interfaces.b) this.q).onLoginCallback(z, str, z2);
        this.h.u(Boolean.valueOf(z));
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onPddIdChange() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8852).f1422a) {
            return;
        }
        this.pddId = com.xunmeng.pinduoduo.basekit.a.b.b().e();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, b, false, 8821).f1422a) {
            return;
        }
        this.h.ar(message0, com.xunmeng.pinduoduo.aop_defensor.l.l(this.i.getText().toString()));
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onResponseError(HttpError httpError, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{httpError, jSONObject}, this, b, false, 8838).f1422a) {
            return;
        }
        this.h.au(httpError, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onResponseSuccess(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, b, false, 8840).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "NewLoginFragmentOnResponseSuccess", new Runnable() { // from class: com.xunmeng.pinduoduo.login.NewLoginFragment.7
            @Override // java.lang.Runnable
            public void run() {
                NewLoginFragment.this.finish();
            }
        }, p.c(this.h.U()));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8777).f1422a) {
            return;
        }
        super.onResume();
        this.h.aP();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onSendsmsCodeSuccess(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, b, false, 8846).f1422a) {
            return;
        }
        this.u.j(0L);
        this.j.requestFocus();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, b, false, 8780).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        NewEventTrackerUtils.with(getContext()).append("page_el_sn", 508458).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 8830).f1422a) {
            return;
        }
        try {
            super.statPV(getPageContext());
        } catch (Throwable th) {
            PLog.e("NewLoginFragment", th);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.login.NewLoginFragment$8  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass8 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17032a;

        static {
            int[] iArr = new int[LoginChannel.values().length];
            f17032a = iArr;
            try {
                iArr[LoginChannel.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17032a[LoginChannel.QQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17032a[LoginChannel.WEIBO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17032a[LoginChannel.WX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onLoadSwitchAccountInfo(String str) {
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public PDDFragment getFragment() {
        return this;
    }
}
