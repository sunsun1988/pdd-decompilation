package com.xunmeng.pinduoduo.wallet;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.ai;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.widget.loading.MessageDialogFragment;
import com.xunmeng.pinduoduo.wallet.widget.SilentCheckSwitch;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PaySettingFragment extends WalletBaseFragment implements View.OnClickListener {
    private boolean n;
    private boolean o = false;
    private View p;
    @EventTrackInfo(key = "page_name", value = "payment_manager")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "48264")
    private String pageSn;
    private View q;
    private View r;
    private View s;
    private TextView t;
    private TextView u;
    private Space v;
    private TextView w;
    private com.xunmeng.pinduoduo.wallet.b.a x;
    private com.xunmeng.pinduoduo.wallet.b.h y;
    private ai z;

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075zM", "0");
        loadingWithDelay(com.pushsdk.a.d);
        com.xunmeng.pinduoduo.wallet.common.util.n.h(null, new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100036), new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.PaySettingFragment.1
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                if (!PaySettingFragment.this.isAdded()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075zt", "0");
                    return;
                }
                PaySettingFragment.this.hideLoading();
                if (PaySettingFragment.this.x != null) {
                    PaySettingFragment.this.x.b(false);
                }
                if (PaySettingFragment.this.y != null) {
                    PaySettingFragment.this.y.a();
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                boolean z;
                int i2;
                boolean z2;
                int i3;
                int i4;
                int i5;
                String str = "0";
                if (!PaySettingFragment.this.isAdded()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075zt", "0");
                    return;
                }
                PaySettingFragment.this.hideLoading();
                boolean z3 = true;
                int i6 = 0;
                if (jSONObject != null && jSONObject.optInt("real_name", 0) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (PaySettingFragment.this.u != null) {
                    TextView textView = PaySettingFragment.this.u;
                    if (z) {
                        i5 = R.string.app_wallet_auth_pass;
                    } else {
                        i5 = R.string.app_wallet_auth_not_pass;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(i5));
                }
                if (PaySettingFragment.this.s != null) {
                    View view = PaySettingFragment.this.s;
                    if (z) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.T(view, i4);
                }
                if (jSONObject != null) {
                    i2 = jSONObject.optInt("pay_pass_word_status", 0);
                } else {
                    i2 = 0;
                }
                PaySettingFragment paySettingFragment = PaySettingFragment.this;
                if (i2 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                paySettingFragment.n = z2;
                PaySettingFragment paySettingFragment2 = PaySettingFragment.this;
                paySettingFragment2.a(paySettingFragment2.n);
                int i7 = -1;
                if (jSONObject != null) {
                    i7 = jSONObject.optInt("biom_contract_status", -1);
                }
                if (i2 == 1 && PaySettingFragment.this.x != null) {
                    PaySettingFragment.this.x.c(i7);
                }
                if (i2 == 1 && PaySettingFragment.this.y != null) {
                    PaySettingFragment.this.y.b(jSONObject);
                }
                PaySettingFragment.this.o = (jSONObject == null || !jSONObject.optBoolean("only_bind_foreign_card", false)) ? false : false;
                if (PaySettingFragment.this.w != null) {
                    TextView textView2 = PaySettingFragment.this.w;
                    if (PaySettingFragment.this.o) {
                        i6 = 8;
                    }
                    textView2.setVisibility(i6);
                }
                if (PaySettingFragment.this.t != null) {
                    TextView textView3 = PaySettingFragment.this.t;
                    if (PaySettingFragment.this.o) {
                        i3 = R.string.app_wallet_picc_sub_tips_only_foreign_card;
                    } else {
                        i3 = R.string.app_wallet_picc_sub_tips;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, ImString.get(i3));
                }
                Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(4027194);
                if (PaySettingFragment.this.n) {
                    str = "1";
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "password_set", str);
                EventTrackSafetyUtils.trackEvent(PaySettingFragment.this, EventWrapper.wrap(EventStat.Op.IMPR), pageMap);
                if (PaySettingFragment.this.q != null && PaySettingFragment.this.q.getVisibility() == 0) {
                    EventTrackSafetyUtils.trackEvent(PaySettingFragment.this, EventWrapper.wrap(EventStat.Op.IMPR), NewEventTrackerUtils.getPageMap(2478284));
                }
            }
        });
    }

    private void D() {
        ai aiVar = new ai(this, new Runnable() { // from class: com.xunmeng.pinduoduo.wallet.PaySettingFragment.2
            @Override // java.lang.Runnable
            public void run() {
                PaySettingFragment.this.B();
            }
        });
        this.z = aiVar;
        aiVar.b();
    }

    public void a(boolean z) {
        if (!z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.r, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.q, 8);
            this.v.setVisibility(8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.r, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.q, 0);
        this.v.setVisibility(0);
    }

    private void A(View view) {
        initPddTitleBar((PddTitleBar) view.findViewById(R.id.pdd_res_0x7f091656), ImString.get(R.string.app_wallet_title_pay_setting));
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f09172d), ImString.get(R.string.app_wallet_auth));
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091731);
        this.u = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_wallet_auth_pass));
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f091794), ImString.get(R.string.app_wallet_change_password));
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f091aeb), ImString.get(R.string.app_wallet_reset_password));
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f091a4f), ImString.get(R.string.app_wallet_picc));
        this.s = view.findViewById(R.id.pdd_res_0x7f091d68);
        this.t = (TextView) view.findViewById(R.id.tv_picc_desc);
        this.p = view.findViewById(R.id.pdd_res_0x7f091d6e);
        this.r = view.findViewById(R.id.pdd_res_0x7f091d84);
        this.q = view.findViewById(R.id.pdd_res_0x7f091d98);
        this.v = (Space) view.findViewById(R.id.pdd_res_0x7f09112b);
        this.w = (TextView) view.findViewById(R.id.pdd_res_0x7f091b46);
        com.xunmeng.pinduoduo.wallet.b.a aVar = new com.xunmeng.pinduoduo.wallet.b.a(this, view.findViewById(R.id.pdd_res_0x7f090cb4), (SilentCheckSwitch) view.findViewById(R.id.pdd_res_0x7f0915f7));
        this.x = aVar;
        aVar.b(false);
        com.xunmeng.pinduoduo.wallet.b.h hVar = new com.xunmeng.pinduoduo.wallet.b.h(this, view.findViewById(R.id.pdd_res_0x7f090cd6));
        this.y = hVar;
        hVar.a();
        View view2 = this.s;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        view.findViewById(R.id.pdd_res_0x7f091d96).setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.q.setOnClickListener(this);
        TextView textView2 = this.w;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        view.findViewById(R.id.pdd_res_0x7f091d22).setOnClickListener(this);
        JSONObject g = com.xunmeng.pinduoduo.wallet.common.util.n.g(this);
        if (g != null) {
            boolean optBoolean = g.optBoolean("has_set_password");
            this.n = optBoolean;
            a(optBoolean);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075zu", "0");
        finish();
    }

    private void C() {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            com.xunmeng.pinduoduo.wallet.common.util.a.d(null, "1").A(activity);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c06eb, viewGroup, false);
        A(inflate);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        D();
        registerEvent("onWalletPaymentSettingStatusChanged");
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        com.xunmeng.pinduoduo.wallet.b.a aVar;
        boolean z;
        super.onActivityResult(i, i2, intent);
        if (i == 2 && (aVar = this.x) != null) {
            if (i2 == -1) {
                z = true;
            } else {
                z = false;
            }
            aVar.f(z);
            if (i2 == -1) {
                showDialogFragment(MessageDialogFragment.a(2000L, ImString.getStringForAop(getResources(), R.string.app_wallet_enable_fingerprint_success)), ErrorPayload.STYLE_TOAST);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        FragmentActivity activity = getActivity();
        if (activity != null && !aa.a()) {
            if (id == R.id.pdd_res_0x7f091d68) {
                t.a(2);
                RouterService.getInstance().go(getContext(), com.xunmeng.pinduoduo.aop_defensor.r.a(com.xunmeng.pinduoduo.wallet.c.b.a()).buildUpon().toString(), null);
            } else if (id == R.id.pdd_res_0x7f091d6e) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", 3);
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(activity, "wallet_passwd.html").s(jSONObject));
            } else if (id == R.id.pdd_res_0x7f091d98) {
                EventTrackSafetyUtils.trackEvent(this, EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap(2478283));
                Intent intent = new Intent();
                intent.setClass(activity, activity.getClass());
                intent.addFlags(603979776);
                com.xunmeng.pinduoduo.wallet.common.card.j.h(activity).l(intent).o().e();
            } else if (id == R.id.pdd_res_0x7f091d22) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("only_bind_foreign_card", this.o);
                } catch (JSONException e2) {
                    Logger.w("DDPay.PaySettingFragment", e2);
                }
                RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(activity, "transac_wallet_safety_setting.html").s(jSONObject2));
                EventTrackSafetyUtils.trackEvent(this, EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap(4614243));
            } else if (id == R.id.pdd_res_0x7f091d96) {
                RouterService.getInstance().go(getContext(), ImString.get(R.string.app_wallet_common_problem_url), null);
            } else if (id == R.id.pdd_res_0x7f091b46) {
                C();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unRegisterEvent("onWalletPaymentSettingStatusChanged");
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        super.onReceive(message0);
        ai aiVar = this.z;
        if (aiVar != null) {
            aiVar.a(message0);
        }
        if (message0 != null && com.xunmeng.pinduoduo.aop_defensor.l.R("onWalletPaymentSettingStatusChanged", message0.name)) {
            B();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        com.xunmeng.pinduoduo.wallet.b.a aVar = this.x;
        if (aVar != null) {
            aVar.e();
        }
    }
}
