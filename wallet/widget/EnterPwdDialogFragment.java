package com.xunmeng.pinduoduo.wallet.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.u;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.b.a;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import com.xunmeng.pinduoduo.wallet.common.keyboard.a.b;
import com.xunmeng.pinduoduo.wallet.common.keyboard.m;
import com.xunmeng.pinduoduo.wallet.common.util.q;
import com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment;
import com.xunmeng.pinduoduo.wallet.common.widget.i;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class EnterPwdDialogFragment extends BaseDialogFragment {
    private TextView A;
    private TextView B;
    private ImageView C;
    private TextView D;
    private TextView E;
    private a F;
    private View t;
    private TextView u;
    private b v;
    private View w;
    private View x;
    private View y;
    private View z;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class UiParams implements Serializable {
        public String amountDesc;
        public CardInfo cardInfo;
        public String commissionChargeAmount;
        public String commissionChargeIntro;
        public boolean isRecharge;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void d();

        void e(String str);
    }

    private void G(View view) {
        new a.C0932a().h(view).k(ImString.getString((int) R.string.app_wallet_enter_pwd_title)).l(new a.b() { // from class: com.xunmeng.pinduoduo.wallet.widget.EnterPwdDialogFragment.2
            @Override // com.xunmeng.pinduoduo.wallet.common.b.a.b
            public void a() {
                EnterPwdDialogFragment.this.v.e();
                EnterPwdDialogFragment.this.dismissAllowingStateLoss();
                if (EnterPwdDialogFragment.this.F != null) {
                    EnterPwdDialogFragment.this.F.d();
                }
            }
        }).m();
    }

    private void H() {
        this.v.b = new com.xunmeng.pinduoduo.wallet.common.keyboard.a.a() { // from class: com.xunmeng.pinduoduo.wallet.widget.EnterPwdDialogFragment.3
            @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.a.a
            public void c(final String str) {
                EnterPwdDialogFragment.this.v.e();
                q.b("DDPay.PayEntryDialogFragment#onResult", new Runnable() { // from class: com.xunmeng.pinduoduo.wallet.widget.EnterPwdDialogFragment.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        EnterPwdDialogFragment.this.dismissAllowingStateLoss();
                        if (EnterPwdDialogFragment.this.F != null) {
                            EnterPwdDialogFragment.this.F.e(str);
                        }
                    }
                }, 100L);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.a.a
            public void d(int i) {
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.a.a
            public boolean b() {
                return true;
            }
        };
    }

    public static EnterPwdDialogFragment a(UiParams uiParams) {
        EnterPwdDialogFragment enterPwdDialogFragment = new EnterPwdDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("extra_ui_params", uiParams);
        enterPwdDialogFragment.setArguments(bundle);
        return enterPwdDialogFragment;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    public View b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c06e7, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    public void d() {
        super.d();
        dismissAllowingStateLoss();
        this.v.e();
        a aVar = this.F;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m.c("DDPay.PayEntryDialogFragment");
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        UiParams uiParams;
        int i;
        this.t = view.findViewById(R.id.pdd_res_0x7f091d73);
        super.onViewCreated(view, bundle);
        setCancelable(false);
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f091a72);
        this.A = (TextView) view.findViewById(R.id.pdd_res_0x7f0917db);
        this.B = (TextView) view.findViewById(R.id.pdd_res_0x7f0917dc);
        this.w = view.findViewById(R.id.pdd_res_0x7f090caf);
        this.x = view.findViewById(R.id.pdd_res_0x7f090cdd);
        this.y = view.findViewById(R.id.pdd_res_0x7f091d41);
        this.z = view.findViewById(R.id.pdd_res_0x7f090cde);
        this.C = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909de);
        this.D = (TextView) view.findViewById(R.id.pdd_res_0x7f091c76);
        this.E = (TextView) view.findViewById(R.id.pdd_res_0x7f091c77);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091a82);
        u.p(view.findViewById(R.id.pdd_res_0x7f091a83), 2);
        m.b("DDPay.PayEntryDialogFragment", new WeakReference(view.findViewById(R.id.pdd_res_0x7f090c91)));
        this.v = new b((i) view.findViewById(R.id.pdd_res_0x7f091d1a));
        this.j = new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.widget.EnterPwdDialogFragment.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                FragmentActivity activity = EnterPwdDialogFragment.this.getActivity();
                if (EnterPwdDialogFragment.this.v != null && activity != null && !activity.isFinishing()) {
                    EnterPwdDialogFragment.this.v.d(activity);
                }
            }
        };
        G(view.findViewById(R.id.pdd_res_0x7f091662));
        Bundle arguments = getArguments();
        if (arguments == null) {
            uiParams = null;
        } else {
            uiParams = (UiParams) arguments.getSerializable("extra_ui_params");
        }
        if (uiParams != null) {
            l.O(this.u, uiParams.amountDesc);
            boolean z = true;
            this.u.setContentDescription(ImString.getStringForAop(this, R.string.wallet_common_access_money, uiParams.amountDesc));
            textView.setVisibility(0);
            if (uiParams.isRecharge) {
                i = R.string.app_wallet_recharge_subtitle;
            } else {
                i = R.string.app_wallet_withdraw_subtitle;
            }
            l.O(textView, ImString.getString(i));
            if (!uiParams.isRecharge) {
                if (!TextUtils.isEmpty(uiParams.commissionChargeAmount) && !TextUtils.isEmpty(uiParams.commissionChargeIntro)) {
                    l.O(this.A, uiParams.commissionChargeIntro);
                    l.O(this.B, uiParams.commissionChargeAmount);
                    l.T(this.w, 0);
                    z = false;
                } else {
                    l.T(this.w, 8);
                }
                if (uiParams.cardInfo != null) {
                    String iconUrl = uiParams.cardInfo.getIconUrl();
                    if (iconUrl != null) {
                        GlideUtils.with(this).load(iconUrl).placeholder(R.drawable.pdd_res_0x7f070706).build().into(this.C);
                    }
                    String str = uiParams.cardInfo.bankShort;
                    String str2 = uiParams.cardInfo.cardEnc;
                    if (!TextUtils.isEmpty(iconUrl) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        l.O(this.D, com.xunmeng.pinduoduo.wallet.common.a.a.j(str, com.xunmeng.pinduoduo.wallet.common.a.a.c(uiParams.cardInfo)));
                        l.O(this.E, com.xunmeng.pinduoduo.wallet.common.a.a.g(str2));
                        l.T(this.x, 0);
                        z = false;
                    } else {
                        l.T(this.x, 8);
                    }
                }
            }
            if (z) {
                l.T(this.y, 8);
                l.T(this.z, 8);
            } else {
                l.T(this.y, 0);
                l.T(this.z, 0);
            }
        }
        H();
    }

    public void e(a aVar) {
        this.F = aVar;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    protected View c() {
        return this.t;
    }
}
