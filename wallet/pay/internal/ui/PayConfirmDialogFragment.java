package com.xunmeng.pinduoduo.wallet.pay.internal.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.b.a;
import com.xunmeng.pinduoduo.wallet.common.util.q;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotion;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.PayMethodConfirmUI;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PayConfirmDialogFragment extends PayBaseDialogFragment {
    private View X;
    private View Y;
    private View Z;
    private View aa;
    private View ab;
    private com.xunmeng.pinduoduo.wallet.common.keyboard.a.b ac;
    private TextView ad;
    private com.xunmeng.pinduoduo.wallet.common.widget.i ae;
    private TextView af;
    private TextView ag;
    private a ah;
    private boolean ai = false;
    private UiParams aj;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class UiParams extends PayMethodConfirmUI.UiParams implements Serializable {
        public boolean displayToFingerPay;
        public int showForgetPassword;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b(int i);

        void c();

        void d();

        void e();

        void f(String str);

        void g();

        void h(boolean z);

        void i(boolean z);

        void j(String str, UiParams uiParams);

        void k();

        void l(PayConfirmDialogFragment payConfirmDialogFragment);
    }

    public static PayConfirmDialogFragment K(UiParams uiParams) {
        PayConfirmDialogFragment payConfirmDialogFragment = new PayConfirmDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("extra_ui_params", uiParams);
        payConfirmDialogFragment.setArguments(bundle);
        return payConfirmDialogFragment;
    }

    private String ak(int i) {
        String str;
        UiParams uiParams = this.aj;
        if (uiParams != null) {
            str = uiParams.language;
        } else {
            str = null;
        }
        return com.xunmeng.pinduoduo.wallet.common.c.a.c(i, str);
    }

    private void al(UiParams uiParams) {
        if (com.xunmeng.pinduoduo.wallet.pay.internal.c.d.u(this.g) && uiParams != null && f(uiParams.payPromotion)) {
            this.l = 0.87f;
        }
    }

    private void am(View view, boolean z) {
        String string;
        boolean z2;
        TextView textView;
        UiParams uiParams = this.aj;
        if (uiParams != null && !TextUtils.isEmpty(uiParams.confirmTitle)) {
            string = this.aj.confirmTitle;
        } else {
            string = ImString.getString((int) R.string.wallet_pay_confirm_dialog_title);
        }
        UiParams uiParams2 = this.aj;
        if (uiParams2 != null && !TextUtils.isEmpty(uiParams2.extraTitle)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (textView = this.ag) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, this.aj.extraTitle);
            this.ag.setVisibility(0);
        }
        a.C0932a h = new a.C0932a().h(view);
        if (z2) {
            string = com.pushsdk.a.d;
        }
        h.k(string).j(ak(R.string.wallet_pay_dialog_pwd_pay_to_finger)).i(z).l(new a.b() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.2
            @Override // com.xunmeng.pinduoduo.wallet.common.b.a.b
            public void a() {
                int i;
                PayConfirmDialogFragment.this.ap();
                if (PayConfirmDialogFragment.this.ah != null) {
                    a aVar = PayConfirmDialogFragment.this.ah;
                    if (PayConfirmDialogFragment.this.ae != null) {
                        i = PayConfirmDialogFragment.this.ae.getNumCount();
                    } else {
                        i = 0;
                    }
                    aVar.b(i);
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.wallet.common.b.a.b
            public void d() {
                super.d();
                com.xunmeng.pinduoduo.wallet.pay.internal.c.e.b(PayConfirmDialogFragment.this.getContext(), "4846002");
                if (PayConfirmDialogFragment.this.ah != null) {
                    PayConfirmDialogFragment.this.ap();
                    PayConfirmDialogFragment.this.ah.k();
                }
            }
        }).m();
    }

    private void an(UiParams uiParams) {
        com.xunmeng.pinduoduo.wallet.common.keyboard.a.b bVar = this.ac;
        if (bVar == null) {
            return;
        }
        bVar.b = new com.xunmeng.pinduoduo.wallet.common.keyboard.a.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.3
            @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.a.a
            public boolean b() {
                if (!PayConfirmDialogFragment.this.isAdded()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075MZ", "0");
                    return false;
                }
                return true;
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.a.a
            public void c(final String str) {
                PayConfirmDialogFragment.this.ap();
                q.b("DDPay.PayConfirmDialogFragment#onResult", new Runnable() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PayConfirmDialogFragment.this.ac.f();
                        if (PayConfirmDialogFragment.this.ah != null) {
                            PayConfirmDialogFragment.this.ah.f(str);
                        }
                    }
                }, 100L);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.a.a
            public void d(int i) {
                if (!PayConfirmDialogFragment.this.ai) {
                    PayConfirmDialogFragment.this.ai = true;
                    if (PayConfirmDialogFragment.this.ah != null) {
                        PayConfirmDialogFragment.this.ah.e();
                    }
                }
            }
        };
        if (uiParams == null || !uiParams.forbidSwitchPayTool) {
            View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.d

                /* renamed from: a  reason: collision with root package name */
                private final PayConfirmDialogFragment f25885a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25885a.P(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25885a = this;
                }
            };
            this.aa.setOnClickListener(onClickListener);
            this.ab.setOnClickListener(onClickListener);
        }
    }

    private void ao(UiParams uiParams) {
        int i;
        if (uiParams != null) {
            PayMethodConfirmUI.a(this.Z, uiParams);
            boolean u = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.u(this.g);
            TextView textView = this.ad;
            int i2 = 8;
            if (textView != null) {
                if (!TextUtils.isEmpty(uiParams.bottomTip) && !u && !f(uiParams.payPromotion)) {
                    i = 0;
                } else {
                    i = 8;
                }
                textView.setVisibility(i);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.ad, uiParams.bottomTip);
            }
            boolean z = true;
            z = (uiParams.showForgetPassword != 1 || u) ? false : false;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.af, ak(R.string.wallet_common_reset_passwd));
            TextView textView2 = this.af;
            if (z) {
                i2 = 0;
            }
            textView2.setVisibility(i2);
            if (z) {
                com.xunmeng.pinduoduo.wallet.pay.internal.c.e.a(getContext(), "4446915");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ap() {
        com.xunmeng.pinduoduo.wallet.common.keyboard.a.b bVar = this.ac;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayBaseDialogFragment
    public void H(boolean z) {
        a aVar = this.ah;
        if (aVar != null) {
            aVar.h(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayBaseDialogFragment
    public void I(String str) {
        UiParams uiParams;
        a aVar = this.ah;
        if (aVar != null && (uiParams = this.aj) != null) {
            aVar.j(str, uiParams);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayBaseDialogFragment
    public void J(boolean z) {
        a aVar = this.ah;
        if (aVar != null) {
            aVar.i(z);
        }
    }

    public void L() {
        G(this.aj);
        ao(this.aj);
    }

    public void M() {
        com.xunmeng.pinduoduo.wallet.common.keyboard.a.b bVar = this.ac;
        if (bVar != null) {
            bVar.f();
        }
    }

    public void N() {
        if (this.ac != null && this.h != null) {
            this.ac.d(this.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(View view) {
        a aVar = this.ah;
        if (aVar != null) {
            aVar.g();
        }
        com.xunmeng.pinduoduo.wallet.pay.internal.c.e.b(getContext(), "4446915");
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayBaseDialogFragment
    public void E(PayPromotion payPromotion) {
        super.E(payPromotion);
        UiParams uiParams = this.aj;
        if (uiParams != null) {
            PayMethodConfirmUI.b(this.Z, uiParams, payPromotion);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P(View view) {
        dismissAllowingStateLoss();
        ap();
        a aVar = this.ah;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    public View b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c0945, viewGroup, false);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    public void d() {
        if (n()) {
            ap();
            dismissAllowingStateLoss();
            a aVar = this.ah;
            if (aVar != null) {
                aVar.c();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    protected void m() {
        int i;
        ap();
        a aVar = this.ah;
        if (aVar != null) {
            com.xunmeng.pinduoduo.wallet.common.widget.i iVar = this.ae;
            if (iVar != null) {
                i = iVar.getNumCount();
            } else {
                i = 0;
            }
            aVar.b(i);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.wallet.common.keyboard.m.c("DDPay.PayConfirmDialogFragment");
        a aVar = this.ah;
        if (aVar != null) {
            aVar.l(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        UiParams uiParams;
        this.X = view.findViewById(R.id.pdd_res_0x7f090cb0);
        this.Y = view.findViewById(R.id.pdd_res_0x7f091120);
        super.onViewCreated(view, bundle);
        boolean z = false;
        setCancelable(false);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.X.getLayoutParams();
        layoutParams.topMargin = ScreenUtil.getStatusBarHeight(this.g);
        this.X.setLayoutParams(layoutParams);
        this.X.setAlpha(0.0f);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090ccb);
        this.Z = findViewById;
        this.aa = findViewById.findViewById(R.id.pdd_res_0x7f090ccc);
        this.ab = this.Z.findViewById(R.id.pdd_res_0x7f090ccd);
        com.xunmeng.pinduoduo.wallet.common.keyboard.m.b("DDPay.PayConfirmDialogFragment", new WeakReference(view.findViewById(R.id.pdd_res_0x7f090c91)));
        com.xunmeng.pinduoduo.wallet.common.widget.i iVar = (com.xunmeng.pinduoduo.wallet.common.widget.i) view.findViewById(R.id.pdd_res_0x7f091d1a);
        this.ae = iVar;
        this.ac = new com.xunmeng.pinduoduo.wallet.common.keyboard.a.b(iVar);
        this.ad = (TextView) view.findViewById(R.id.tv_bottom_tip);
        this.af = (TextView) view.findViewById(R.id.pdd_res_0x7f091899);
        this.ag = (TextView) view.findViewById(R.id.pdd_res_0x7f09186b);
        this.af.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.c

            /* renamed from: a  reason: collision with root package name */
            private final PayConfirmDialogFragment f25884a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f25884a.Q(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25884a = this;
            }
        });
        this.j = new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                FragmentActivity activity = PayConfirmDialogFragment.this.getActivity();
                if (PayConfirmDialogFragment.this.ac != null && activity != null && !activity.isFinishing()) {
                    PayConfirmDialogFragment.this.ac.d(activity);
                }
            }
        };
        Bundle arguments = getArguments();
        if (arguments == null) {
            uiParams = null;
        } else {
            uiParams = (UiParams) arguments.getSerializable("extra_ui_params");
        }
        this.aj = uiParams;
        al(uiParams);
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f09112e);
        UiParams uiParams2 = this.aj;
        if (uiParams2 != null && uiParams2.displayToFingerPay) {
            z = true;
        }
        am(findViewById2, z);
        C(view, this.aj);
        ao(this.aj);
        an(this.aj);
        s();
    }

    public void O(a aVar) {
        this.ah = aVar;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    protected View c() {
        return this.X;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    protected View o() {
        return this.Y;
    }
}
