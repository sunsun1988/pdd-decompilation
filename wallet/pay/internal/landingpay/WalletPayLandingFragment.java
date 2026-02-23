package com.xunmeng.pinduoduo.wallet.pay.internal.landingpay;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ai;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.util.n;
import com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper;
import com.xunmeng.pinduoduo.wallet.pay.internal.landingpay.c;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WalletPayLandingFragment extends WalletBaseFragment implements c.b {
    private static boolean s;
    private ai j;
    private c.a k;
    private d l;
    private View m;
    private TextView n;
    private TextView o;
    private TextView p;
    private View q;
    private PddTitleBarHelper r;
    private boolean t;
    private final View.OnClickListener u = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.landingpay.a

        /* renamed from: a  reason: collision with root package name */
        private final WalletPayLandingFragment f25860a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f25860a.f(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25860a = this;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void y(int i) {
        int i2 = 1;
        if (i != 1) {
            if (i == 3) {
                i2 = 2;
            }
        } else {
            i2 = 0;
        }
        if (this.l.c != null && !TextUtils.isEmpty(this.l.c)) {
            Uri build = r.a(this.l.c).buildUpon().appendQueryParameter("ret", String.valueOf(i2)).appendQueryParameter("merchant_id", this.l.b).appendQueryParameter("prepay_id", this.l.f25862a).build();
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setFlags(805306368);
            intent.setData(build);
            Context context = getContext();
            if (context != null) {
                List<ResolveInfo> c = com.xunmeng.pinduoduo.sensitive_api.d.c(context.getPackageManager(), intent, 64, "com.xunmeng.pinduoduo.wallet.pay.internal.landingpay.WalletPayLandingFragment");
                if (c != null && !c.isEmpty()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Mx", "0");
                    startActivity(intent);
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075My", "0");
                }
            }
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).directFinish();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.landingpay.c.b
    public void d() {
        showErrorStateView(-1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        y(3);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        y(3);
        return true;
    }

    private void A() {
        if (this.k.b()) {
            B();
        } else {
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075LU", "0");
        this.k.a();
    }

    private boolean x() {
        if (TextUtils.isEmpty(this.l.b)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Mp", "0");
            return false;
        } else if (TextUtils.isEmpty(this.l.f25862a)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Mq", "0");
            return false;
        } else if (TextUtils.isEmpty(this.l.c)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Mr", "0");
            return false;
        } else {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.landingpay.c.b
    public void a(boolean z) {
        if (z) {
            loadingWithDelay(com.pushsdk.a.d);
        } else {
            showLoading(com.pushsdk.a.d, true, LoadingType.TRANSPARENT.name);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.landingpay.c.b
    public void c() {
        if (this.l.e != null) {
            l.T(this.m, 0);
            PddTitleBarHelper pddTitleBarHelper = this.r;
            if (pddTitleBarHelper != null) {
                pddTitleBarHelper.show(true);
            }
            l.O(this.n, this.l.e.tradeDesc);
            l.O(this.p, this.l.e.merchantName);
            l.O(this.o, this.l.e.orderAmount);
            return;
        }
        showErrorStateView(-1);
    }

    private void B() {
        Context context = getContext();
        if (isAdded() && context != null) {
            com.xunmeng.pinduoduo.wallet.pay.internal.b.d(this, context, this.l.b, this.l.f25862a, this.l.e);
        }
    }

    private boolean w() {
        JSONObject g;
        ForwardProps forwardProps = getForwardProps();
        if (forwardProps == null) {
            return false;
        }
        String url = forwardProps.getUrl();
        if (TextUtils.isEmpty(url) && (g = n.g(this)) != null) {
            url = g.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        }
        Map<String, String> b = com.xunmeng.pinduoduo.basekit.util.r.b(url);
        this.l.b = (String) l.h(b, "merchant_id");
        this.l.f25862a = (String) l.h(b, "prepay_id");
        this.l.c = (String) l.h(b, "callback_url");
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : b.keySet()) {
                jSONObject.put(str, l.h(b, str));
            }
            this.l.d = jSONObject.toString();
            return true;
        } catch (JSONException e) {
            Logger.e("DDPay.WalletPayLandingFragment", e);
            return true;
        }
    }

    private boolean z() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return true;
        }
        if (com.xunmeng.pinduoduo.util.a.f().k(activity) && AppUtils.b(activity) == 1) {
            return true;
        }
        return false;
    }

    public void b() {
        Context context = getContext();
        if (isAdded() && context != null) {
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(ImString.getStringForAop(this, R.string.wallet_pay_landing_not_auth_tip)).confirm(ImString.getStringForAop(this, R.string.wallet_common_confirm)).onConfirm(this.u).setOnCloseBtnClickListener(this.u).show();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.landingpay.c.b
    public void e(int i, HttpError httpError) {
        String stringForAop;
        Context context = getContext();
        if (httpError != null) {
            stringForAop = httpError.getError_msg();
        } else {
            stringForAop = ImString.getStringForAop(this, R.string.wallet_common_err_network);
        }
        if (isAdded() && context != null) {
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(stringForAop).confirm(ImString.getStringForAop(this, R.string.wallet_common_confirm)).onConfirm(this.u).setOnCloseBtnClickListener(this.u).show();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c0951, viewGroup, false);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (!this.t) {
            ai aiVar = new ai(this, new Runnable() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.landingpay.WalletPayLandingFragment.2
                @Override // java.lang.Runnable
                public void run() {
                    WalletPayLandingFragment.this.v();
                }
            });
            this.j = aiVar;
            aiVar.b();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1 && intent != null) {
            com.xunmeng.pinduoduo.walletapi.a.b bVar = new com.xunmeng.pinduoduo.walletapi.a.b();
            bVar.d(j.n(intent));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075LR\u0005\u0007%s", "0", bVar);
            if (3 == bVar.f25922a) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075LS", "0");
                v();
                return;
            }
            y(bVar.f25922a);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075LT", "0");
        y(2);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (s && z()) {
            this.t = true;
            finish();
            return;
        }
        s = true;
        this.l = new d();
        com.xunmeng.pinduoduo.wallet.pay.internal.a.d a2 = com.xunmeng.pinduoduo.wallet.pay.internal.b.b.c().a();
        a2.a(this);
        e eVar = new e(this.l, a2);
        this.k = eVar;
        eVar.r(this);
        if (!w() || !x()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075LQ", "0");
            ToastUtil.showSafeToast(getActivity(), ImString.getStringForAop(this, R.string.wallet_pay_landing_data_incomplete_tip));
            y(2);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (!this.t) {
            this.k.q(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        super.onReceive(message0);
        ai aiVar = this.j;
        if (aiVar != null) {
            aiVar.a(message0);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.m = view.findViewById(R.id.pdd_res_0x7f090cb0);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f09192f);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f091a72);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f091ab9);
        this.q = view.findViewById(R.id.pdd_res_0x7f0903ad);
        this.r = initPddTitleBar((PddTitleBar) view.findViewById(R.id.pdd_res_0x7f091d4a), new PddTitleBarHelper.TitleBarListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.landingpay.WalletPayLandingFragment.1
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper.TitleBarListenerAdapter, com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onBack(View view2) {
                WalletPayLandingFragment.this.y(3);
            }
        });
        this.q.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.landingpay.b

            /* renamed from: a  reason: collision with root package name */
            private final WalletPayLandingFragment f25861a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f25861a.g(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25861a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void showErrorStateView(int i) {
        super.showErrorStateView(i);
        PddTitleBarHelper pddTitleBarHelper = this.r;
        if (pddTitleBarHelper != null) {
            pddTitleBarHelper.show(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        A();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        v();
    }
}
