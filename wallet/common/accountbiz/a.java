package com.xunmeng.pinduoduo.wallet.common.accountbiz;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.services.BindUnfreezeHandler;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel.BindCardBankInputViewModel;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.base.services.LiveDataBus;
import com.xunmeng.pinduoduo.wallet.common.card.aa;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;
import com.xunmeng.pinduoduo.wallet.common.card.l;
import com.xunmeng.pinduoduo.wallet.common.ocr.o;
import com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView;
import com.xunmeng.pinduoduo.wallet.common.widget.input.SecurityCodeView;
import com.xunmeng.pinduoduo.wallet.common.widget.input.ValidityView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements View.OnClickListener, View.OnFocusChangeListener, com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.c {
    public static final int j = ScreenUtil.dip2px(121.0f);
    private BankInputView L;
    private BindUnfreezeHandler M;
    private LiveDataBus N;
    private aa O;
    private com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.d> P;
    private boolean Q;

    /* renamed from: a  reason: collision with root package name */
    public ValidityView f25314a;
    public SecurityCodeView b;
    public BindCardBankInputViewModel c;
    protected WalletBaseFragment d;
    protected Context e;
    public RecyclerView f;
    public ViewGroup g;
    public Animator i;
    public boolean h = false;
    private final View.OnClickListener R = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.b

        /* renamed from: a  reason: collision with root package name */
        private final a f25346a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f25346a.F(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25346a = this;
        }
    };
    private BankInputView.a S = new BankInputView.a() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.a.3
        @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView.a
        public void b() {
            ITracker.event().with(a.this.d).pageElSn(4122511).click().track();
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView.a
        public void c() {
            ITracker.event().with(a.this.d).pageElSn(7350164).click().track();
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView.a
        public void d() {
            ITracker.event().with(a.this.d).pageElSn(7350164).impr().track();
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView.a
        public void e() {
            ITracker.event().with(a.this.d).pageElSn(4122392).impr().track();
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView.a
        public void f() {
            ITracker.event().with(a.this.d).pageElSn(4122392).click().track();
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView.a
        public void g() {
            ITracker.event().with(a.this.d).pageElSn(4122511).impr().track();
            o.a().f(2);
        }
    };

    private void T() {
        BankInputView bankInputView = this.L;
        if (bankInputView != null) {
            bankInputView.getEditText().performClick();
        }
    }

    private String U() {
        BankInputView bankInputView = this.L;
        if (bankInputView != null && !bankInputView.J()) {
            if (TextUtils.isEmpty(this.c.c)) {
                return ImString.getString((int) R.string.wallet_common_bind_card_error_bank);
            }
            return this.c.c;
        }
        ValidityView validityView = this.f25314a;
        if (validityView != null && validityView.getVisibility() == 0 && !this.f25314a.a()) {
            return ImString.getString((int) R.string.wallet_common_bind_card_error_validity);
        }
        SecurityCodeView securityCodeView = this.b;
        if (securityCodeView != null && securityCodeView.getVisibility() == 0 && !this.b.a()) {
            return ImString.getString((int) R.string.wallet_common_bind_card_error_security_code);
        }
        return null;
    }

    private void V() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.f;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            this.f.scrollToPosition(adapter.getItemCount() - 1);
        }
    }

    public void A(com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.d> eVar) {
        this.P = eVar;
        BankInputView bankInputView = this.L;
        if (bankInputView != null) {
            bankInputView.setOnKeyboardTopAnimListenerSupplier(eVar);
            this.L.setCreditAnimCreator(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.c
    public Animator B(final boolean z, int i, int i2) {
        int i3;
        int i4;
        com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.d dVar;
        Animator animator = null;
        if (z == this.h) {
            return null;
        }
        Animator animator2 = this.i;
        if (animator2 != null) {
            animator2.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ValidityView validityView = this.f25314a;
        float f = 1 - (z ? 1 : 0);
        float f2 = z ? 1.0f : 0.0f;
        Animator ofFloat = ObjectAnimator.ofFloat(validityView, AnimationItem.TYPE_ALPHA, f, f2);
        Animator ofFloat2 = ObjectAnimator.ofFloat(this.b, AnimationItem.TYPE_ALPHA, f, f2);
        if (z) {
            i3 = 0;
        } else {
            i3 = j;
        }
        int i5 = i + i3;
        if (z) {
            i4 = j;
        } else {
            i4 = 0;
        }
        int i6 = i2 + i4;
        if (this.g.getLayoutParams() != null) {
            this.g.getLayoutParams().height = i5;
        }
        ValueAnimator ofInt = ObjectAnimator.ofInt(i5, i6);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.h

            /* renamed from: a  reason: collision with root package name */
            private final a f25402a;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f25402a.E(valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25402a = this;
            }
        });
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.a.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator3) {
                super.onAnimationEnd(animator3);
                if (a.this.g.getLayoutParams() != null) {
                    a.this.g.getLayoutParams().height = -2;
                }
                if (!z) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075AZ", "0");
                    a.this.h = false;
                    a.this.f25314a.setVisibility(8);
                    a.this.f25314a.au();
                    a.this.b.setVisibility(8);
                    a.this.b.au();
                } else {
                    a.this.f25314a.setAlpha(1.0f);
                    a.this.b.setAlpha(1.0f);
                }
                a.this.i = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator3) {
                super.onAnimationStart(animator3);
                if (z) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075AD", "0");
                    a.this.h = true;
                    a.this.f25314a.setAlpha(0.0f);
                    a.this.b.setAlpha(0.0f);
                    a.this.f25314a.setVisibility(0);
                    a.this.b.setVisibility(0);
                    ITracker.event().with(a.this.d).pageElSn(4122398).impr().track();
                    ITracker.event().with(a.this.d).pageElSn(4122393).impr().track();
                }
            }
        });
        com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.d> eVar = this.P;
        if (eVar != null && (dVar = eVar.get()) != null) {
            animator = dVar.a(i5 - i6, z, true);
        }
        if (animator != null) {
            animatorSet.playTogether(animator);
        }
        animatorSet.playTogether(ofFloat, ofFloat2, ofInt);
        this.i = ofInt;
        return animatorSet;
    }

    public boolean C() {
        BankInputView bankInputView = this.L;
        if (bankInputView != null && bankInputView.G()) {
            return true;
        }
        return false;
    }

    public void D() {
        BankInputView bankInputView = this.L;
        if (bankInputView != null) {
            bankInputView.D(null, 1002);
            this.L.aa();
        }
        SecurityCodeView securityCodeView = this.b;
        if (securityCodeView != null) {
            securityCodeView.aa();
        }
        ValidityView validityView = this.f25314a;
        if (validityView != null) {
            validityView.aa();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(ValueAnimator valueAnimator) {
        if (this.g.getLayoutParams() != null) {
            this.g.getLayoutParams().height = p.b((Integer) valueAnimator.getAnimatedValue());
            this.g.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(View view) {
        WalletBaseFragment walletBaseFragment = this.d;
        if (walletBaseFragment != null && !walletBaseFragment.hasLastFocusEditText()) {
            this.d.setLastFocusEditText(this.L.getEditText());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean H() {
        BindUnfreezeHandler bindUnfreezeHandler = this.M;
        if (bindUnfreezeHandler == null || !bindUnfreezeHandler.tryUnfreeze(this.e, false)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(Object obj) {
        BankInputView bankInputView = this.L;
        if (bankInputView != null && !bankInputView.getEditText().hasFocus()) {
            T();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(Boolean bool) {
        BankInputView bankInputView = this.L;
        if (bankInputView != null) {
            bankInputView.getEditText().setFocusable(Boolean.FALSE.equals(bool));
            this.L.getEditText().setLongClickable(Boolean.FALSE.equals(bool));
        }
    }

    public void l(int i, int i2, Intent intent) {
        BankInputView bankInputView = this.L;
        if (bankInputView != null) {
            bankInputView.aC(i, i2, intent);
        }
    }

    public void m(com.xunmeng.pinduoduo.wallet.common.base.services.c cVar) {
        this.N = (LiveDataBus) cVar.c(LiveDataBus.class);
        this.O = (aa) cVar.c(aa.class);
        this.c.g(this.N, this.d);
        this.c.b.d(this.d, (aa) cVar.c(aa.class));
        this.N.getChannel("bind_card_v2_bank_input_view_focus").observe(this.d, new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.d

            /* renamed from: a  reason: collision with root package name */
            private final a f25382a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f25382a.J(obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25382a = this;
            }
        });
        this.N.getChannel("bind_card_input_paste_check_next_btn").observe(this.d, new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.e

            /* renamed from: a  reason: collision with root package name */
            private final a f25383a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f25383a.I(obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25383a = this;
            }
        });
    }

    public void n() {
        BankInputView bankInputView = this.L;
        if (bankInputView != null) {
            bankInputView.F(this.c.b.f25322a, this.c.c, this.c.d);
        }
    }

    public void o(String str) {
        BankInputView bankInputView = this.L;
        if (bankInputView != null) {
            bankInputView.setTextHint(str);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof EditText) {
            BindUnfreezeHandler bindUnfreezeHandler = this.M;
            if (bindUnfreezeHandler != null && bindUnfreezeHandler.tryUnfreeze(this.e, false)) {
                V();
            } else {
                RecyclerView recyclerView = this.f;
                if (recyclerView != null && recyclerView.getDescendantFocusability() != 262144) {
                    this.f.setDescendantFocusability(262144);
                    onFocusChange(view, true);
                }
            }
        }
        if (view == this.f25314a.getEditText()) {
            ITracker.event().with(this.d).pageElSn(4122397).click().track();
        } else if (view == this.b.getEditText()) {
            ITracker.event().with(this.d).pageElSn(4122400).click().track();
        } else if (view == this.f25314a.getQuestionView()) {
            ITracker.event().with(this.d).pageElSn(4122394).click().track();
        } else if (view == this.b.getQuestionView()) {
            ITracker.event().with(this.d).pageElSn(4122399).click().track();
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z && (view instanceof EditText)) {
            this.d.setLastFocusEditText((EditText) view);
        }
    }

    public void p() {
        if (this.L != null && !this.b.hasFocus() && !this.f25314a.hasFocus()) {
            this.L.getEditText().requestFocus();
        }
    }

    public void r() {
        BankInputView bankInputView = this.L;
        if (bankInputView != null) {
            bankInputView.setRecWindow(null);
        }
        Bundle arguments = this.d.getArguments();
        if (arguments != null) {
            String string = arguments.getString("SCAN_RESULT_KEY");
            if (!TextUtils.isEmpty(string)) {
                this.L.setText(string);
            }
        }
    }

    public void s() {
        if (this.Q) {
            return;
        }
        this.Q = true;
        this.d.registerWalletKeyboardEt(this.L);
        this.d.registerWalletKeyboardEt(this.f25314a);
        this.d.registerWalletKeyboardEt(this.b);
    }

    public void t(Bundle bundle) {
        aa aaVar;
        if (bundle != null && (aaVar = this.O) != null) {
            bundle.putInt("CardSrcBizType", aaVar.b);
        }
    }

    public void u(final Runnable runnable) {
        boolean z;
        BankInputView bankInputView = this.L;
        if (bankInputView == null) {
            return;
        }
        String currentText = bankInputView.getCurrentText();
        boolean z2 = true;
        if (!this.L.J() && currentText != null && l.m(currentText) >= 12) {
            z = true;
        } else {
            z = false;
        }
        z2 = (this.L.K() && this.L.J()) ? false : false;
        if (!z && !z2) {
            v(runnable, false);
            return;
        }
        this.d.loadingWithDelay(com.pushsdk.a.d);
        this.L.I(new l.b() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.a.1
            @Override // com.xunmeng.pinduoduo.wallet.common.card.l.b
            public void c(CardEntity cardEntity, com.xunmeng.pinduoduo.wallet.common.card.l lVar) {
                a.this.d.hideLoading();
                lVar.k(cardEntity, cardEntity.cardId, com.pushsdk.a.d, 0);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.card.l.b
            public void d(CardEntity cardEntity, com.xunmeng.pinduoduo.wallet.common.card.l lVar) {
                a.this.d.hideLoading();
                lVar.k(cardEntity, cardEntity.cardId, com.pushsdk.a.d, 0);
                a.this.v(runnable, true);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.card.l.b
            public void e(String str, int i) {
                a.this.d.hideLoading();
                a.this.c.c = str;
                a.this.c.d = i;
                a.this.v(runnable, false);
            }
        });
    }

    public CardEntity w() {
        return this.c.b.f(this.f25314a, this.b);
    }

    public com.xunmeng.pinduoduo.wallet.common.card.rec.d x() {
        return this.c.b.k();
    }

    public void y(com.xunmeng.pinduoduo.wallet.common.card.rec.d dVar) {
        this.c.b.c = dVar;
    }

    public boolean z() {
        BankInputView bankInputView = this.L;
        if (bankInputView != null && !bankInputView.av()) {
            return false;
        }
        return true;
    }

    public a(WalletBaseFragment walletBaseFragment) {
        this.d = walletBaseFragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(View view) {
        RouterService.getInstance().go(this.d.getContext(), com.xunmeng.pinduoduo.wallet.common.util.p.b(), null);
    }

    public void k(Fragment fragment) {
        this.e = fragment.getContext();
        this.c = (BindCardBankInputViewModel) ViewModelProviders.of(fragment).get(BindCardBankInputViewModel.class);
        BindUnfreezeHandler bindUnfreezeHandler = (BindUnfreezeHandler) ViewModelProviders.of(fragment).get(BindUnfreezeHandler.class);
        this.M = bindUnfreezeHandler;
        bindUnfreezeHandler.liveAccountFreeze.observe(this.d, new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.c

            /* renamed from: a  reason: collision with root package name */
            private final a f25381a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f25381a.K((Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25381a = this;
            }
        });
    }

    public View q(ViewGroup viewGroup) {
        this.g = (ViewGroup) viewGroup.findViewById(R.id.pdd_res_0x7f090ea0);
        BankInputView bankInputView = (BankInputView) viewGroup.findViewById(R.id.pdd_res_0x7f091ceb);
        this.L = bankInputView;
        bankInputView.D(this.d, 1002);
        this.f25314a = (ValidityView) viewGroup.findViewById(R.id.pdd_res_0x7f091cee);
        this.b = (SecurityCodeView) viewGroup.findViewById(R.id.pdd_res_0x7f091ced);
        this.f25314a.setVisibility(8);
        this.b.setVisibility(8);
        this.L.setListener(this.c.e);
        this.L.setFetchScene(0);
        this.L.c(this);
        this.f25314a.c(this);
        this.b.c(this);
        this.L.e(this);
        this.f25314a.e(this);
        this.b.e(this);
        this.L.setBankInputContentListener(this.c.f);
        this.L.setCardBindInfoProvider(this.c.b);
        this.L.setEventCallback(this.S);
        this.L.setOcrInterceptor(new BankInputView.d(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.f
            private final a b;

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView.d
            public boolean a() {
                return this.b.H();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.L.setTextHintColor(-6513508);
        this.f25314a.setOnQuestionClickListener(this);
        this.b.setOnQuestionClickListener(this);
        return viewGroup;
    }

    public void v(Runnable runnable, boolean z) {
        String U = U();
        if (z) {
            runnable.run();
        } else if (!TextUtils.isEmpty(U)) {
            int i = this.c.d;
            Logger.logI("DDPay.BankInputPageSection", "[onForwardNext] errorMsg " + U + " code " + i, "0");
            Context context = this.d.getContext();
            if (context == null) {
                return;
            }
            if (i == com.xunmeng.pinduoduo.wallet.common.util.p.a()) {
                com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(U).cancel(ImString.getString((int) R.string.wallet_common_cancel)).confirm(ImString.getString((int) R.string.wallet_common_checkbank)).onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.g

                    /* renamed from: a  reason: collision with root package name */
                    private final a f25401a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25401a.G(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25401a = this;
                    }
                }).create().show();
            } else {
                com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(U).confirm(ImString.getString((int) R.string.wallet_common_confirm)).setOnCloseBtnClickListener(this.R).onConfirm(this.R).create().show();
            }
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(Object obj) {
        T();
    }
}
