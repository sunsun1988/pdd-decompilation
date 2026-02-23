package com.xunmeng.pinduoduo.wallet.pay.internal.opensdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.ai;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper;
import com.xunmeng.pinduoduo.wallet.common.widget.dialog.e;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayInfoResult;
import com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.a.b;
import com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.entity.PayResultArgs;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.j;
import com.xunmeng.pinduoduo.wallet_api.entity.PayReq;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class DDPayEntryFragment extends WalletBaseFragment implements View.OnClickListener, b.a {
    private View g;
    private TextView h;
    private TextView i;
    private TextView j;
    private TextView k;
    private View l;
    private PddTitleBarHelper m;
    private ai n;
    private PayReq o;
    private PayInfoResult p;
    private boolean q = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        y(-2);
    }

    public static DDPayEntryFragment a(PayReq payReq) {
        DDPayEntryFragment dDPayEntryFragment = new DDPayEntryFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("__ddp_pay_req__", payReq);
        dDPayEntryFragment.setArguments(bundle);
        return dDPayEntryFragment;
    }

    private void s() {
        if (this.o != null) {
            Context w = w();
            if (w != null && !this.q) {
                j.g(w);
            }
            new com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.a.b(this).a(this.o);
            return;
        }
        WalletMarmot.d(WalletMarmot.MarmotError.OPEN_SDK_FRAGMENT_ARGS_ERROR).g(t()).l();
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075Md", "0");
        y(-1);
    }

    private Map<String, String> t() {
        HashMap hashMap = new HashMap();
        PayReq payReq = this.o;
        if (payReq != null) {
            l.I(hashMap, "sdk_version", payReq.sdkVersion);
        }
        return hashMap;
    }

    private void u(int i) {
        if (this.rootView == null) {
            return;
        }
        l.T(this.rootView, i);
        if (i == 0) {
            FragmentActivity activity = getActivity();
            if (activity instanceof BaseActivity) {
                BaseActivity baseActivity = (BaseActivity) activity;
                baseActivity.changeStatusBarColor(-1, baseActivity.getIsInDarkMode());
            }
            if (this.q) {
                this.q = false;
                Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.pdd_res_0x7f0100b6);
                this.rootView.setAnimation(loadAnimation);
                loadAnimation.start();
            }
        }
    }

    private void y(int i) {
        com.xunmeng.pinduoduo.wallet_api.entity.a aVar = new com.xunmeng.pinduoduo.wallet_api.entity.a();
        aVar.f18616a = i;
        if (i == -2) {
            aVar.b = ImString.getString((int) R.string.wallet_pay_user_cancel_pay_result_msg);
        }
        PayReq payReq = this.o;
        if (payReq != null) {
            aVar.e = payReq.prepayId;
        }
        Bundle bundle = new Bundle();
        aVar.d(bundle);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075Np", "0");
        }
        finish();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075MS", "0");
        x();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void f() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            WalletMarmot.d(WalletMarmot.MarmotError.OPEN_SDK_FRAGMENT_ARGS_ERROR).l();
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075Mb", "0");
            y(-1);
            return;
        }
        Serializable serializable = arguments.getSerializable("__ddp_pay_req__");
        if (!(serializable instanceof PayReq)) {
            WalletMarmot.d(WalletMarmot.MarmotError.OPEN_SDK_FRAGMENT_ARGS_ERROR).l();
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075Mc", "0");
            y(-1);
            return;
        }
        this.o = (PayReq) serializable;
        s();
    }

    private void v(PayResultArgs payResultArgs) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            y(-1);
            return;
        }
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        if (supportFragmentManager == null) {
            return;
        }
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag("RESULT_FRAGMENT");
        if (findFragmentByTag != null) {
            beginTransaction.remove(findFragmentByTag);
        }
        beginTransaction.setCustomAnimations(R.anim.pdd_res_0x7f0100b6, R.anim.pdd_res_0x7f0100b7).replace(R.id.pdd_res_0x7f0907c4, DDPayResultFragment.a(payResultArgs), "RESULT_FRAGMENT").commitAllowingStateLoss();
    }

    private Context w() {
        Context context = getContext();
        if (!isAdded() || !(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return null;
        }
        return context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (w() != null) {
            e.a(getContext()).title(ImString.getString((int) R.string.wallet_pay_pay_landing_cancel_dialog_title)).cancel(ImString.getString((int) R.string.wallet_pay_pay_landing_cancel_dialog_cancel)).confirm(ImString.getString((int) R.string.wallet_pay_pay_landing_cancel_dialog_confirm)).showCloseBtn(true).onCancel(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.b

                /* renamed from: a  reason: collision with root package name */
                private final DDPayEntryFragment f25866a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25866a.d(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25866a = this;
                }
            }).show();
        } else {
            y(-2);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.a.b.a
    public void b(PayInfoResult payInfoResult) {
        j.f();
        dismissErrorStateView();
        u(0);
        this.p = payInfoResult;
        l.T(this.g, 0);
        this.m.show(true);
        String str = payInfoResult.tradeDesc;
        if (!TextUtils.isEmpty(str)) {
            l.O(this.h, str);
        }
        String str2 = payInfoResult.orderAmount;
        if (!TextUtils.isEmpty(str2)) {
            this.i.setVisibility(0);
            this.j.setVisibility(0);
            l.O(this.j, str2);
        } else {
            this.i.setVisibility(4);
            this.j.setVisibility(4);
        }
        String str3 = payInfoResult.merchantName;
        if (!TextUtils.isEmpty(str3)) {
            l.O(this.k, str3);
            l.T(this.l, 0);
            return;
        }
        l.T(this.l, 4);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.a.b.a
    public void c(boolean z) {
        j.f();
        if (z) {
            u(0);
            showErrorStateView(-1);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075MM", "0");
        y(-1);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ai aiVar = new ai(this, new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.a

            /* renamed from: a  reason: collision with root package name */
            private final DDPayEntryFragment f25865a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25865a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25865a = this;
            }
        });
        this.n = aiVar;
        aiVar.b();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        String str;
        super.onActivityResult(i, i2, intent);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075MT\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        if (i == 1 && i2 == -1 && intent != null) {
            com.xunmeng.pinduoduo.walletapi.a.b bVar = new com.xunmeng.pinduoduo.walletapi.a.b();
            bVar.d(com.xunmeng.pinduoduo.aop_defensor.j.n(intent));
            int i3 = bVar.f25922a;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Nj\u0005\u0007%s", "0", Integer.valueOf(i3));
            if (i3 == 1) {
                if (this.p != null) {
                    PayResultArgs payResultArgs = new PayResultArgs();
                    payResultArgs.orderAmount = this.p.orderAmount;
                    payResultArgs.merchantName = this.p.merchantName;
                    PayReq payReq = this.o;
                    if (payReq != null) {
                        str = payReq.prepayId;
                    } else {
                        str = null;
                    }
                    payResultArgs.prepayId = str;
                    v(payResultArgs);
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Nk", "0");
                WalletMarmot.d(WalletMarmot.MarmotError.OPEN_SDK_PAY_SUCCESS_BUT_INFO_ERROR).l();
                y(0);
                return;
            } else if (i3 != 3) {
                y(-1);
                return;
            } else {
                return;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075Nl", "0");
        y(-1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PayInfoResult payInfoResult;
        if (!aa.a() && view.getId() == R.id.pdd_res_0x7f090ca0) {
            Context w = w();
            if (w != null && (payInfoResult = this.p) != null && !TextUtils.isEmpty(payInfoResult.merchantId) && !TextUtils.isEmpty(this.p.prepayId)) {
                com.xunmeng.pinduoduo.wallet.pay.internal.b.f(this, w, this.p);
            } else {
                y(-1);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        super.onReceive(message0);
        ai aiVar = this.n;
        if (aiVar != null) {
            aiVar.a(message0);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        u(8);
        TextView textView = new TextView(view.getContext());
        textView.setText(R.string.wallet_pay_pay_lading_cancel);
        textView.setTextColor(getResources().getColorStateList(R.color.pdd_res_0x7f0603a3));
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setWidth(getResources().getDimensionPixelOffset(R.dimen.pdd_res_0x7f0800e2));
        textView.setHeight(getResources().getDimensionPixelOffset(R.dimen.pdd_res_0x7f0800e2));
        PddTitleBarHelper initPddTitleBar = initPddTitleBar((PddTitleBar) view.findViewById(R.id.pdd_res_0x7f090c9f), new PddTitleBarHelper.TitleBarListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.DDPayEntryFragment.1
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper.TitleBarListenerAdapter, com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onBack(View view2) {
                DDPayEntryFragment.this.x();
            }
        });
        this.m = initPddTitleBar;
        initPddTitleBar.setLeftView(textView);
        this.m.setTitleText(ImString.getString((int) R.string.wallet_pay_pay_landing_title));
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090ca0);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        this.g = view.findViewById(R.id.pdd_res_0x7f090c99);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f090ca1);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f090c9e);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f090c9d);
        this.l = view.findViewById(R.id.pdd_res_0x7f090c9b);
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f090c9c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void showErrorStateView(int i) {
        super.showErrorStateView(i);
        this.m.show(false);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment
    protected int getPageLayoutResourceId() {
        return R.layout.pdd_res_0x7f0c094d;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        s();
    }
}
