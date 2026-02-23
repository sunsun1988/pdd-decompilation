package com.xunmeng.pinduoduo.wallet.common.widget.input;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.interfaces.TagFactory;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;
import com.xunmeng.pinduoduo.wallet.common.card.l;
import com.xunmeng.pinduoduo.wallet.common.ocr.ad;
import com.xunmeng.pinduoduo.wallet.common.util.o;
import com.xunmeng.pinduoduo.wallet.common.util.p;
import com.xunmeng.pinduoduo.wallet.common.util.q;
import com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BankInputView extends IdInputView<a> {
    protected int A;
    protected String B;
    private boolean aD;
    private Object aE;
    private com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.d> aF;
    private com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.c aG;
    private final View.OnClickListener aH;
    private l.a aI;
    protected ViewStub h;
    protected View i;
    protected ImageView j;
    protected TextView k;
    protected ImageView l;
    protected View m;
    protected View n;
    protected TextView o;
    protected View p;
    protected final l q;
    protected b r;
    protected c s;
    protected d t;
    protected String u;
    protected int v;
    protected int w;
    protected int x;
    protected int y;
    protected int z;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a extends IdInputView.a {
        void b();

        void c();

        void d();
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b {
        void b(CardEntity cardEntity);

        void c(String str);

        void d();
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface c {
        int g();

        int h();

        String i();

        String j();

        com.xunmeng.pinduoduo.wallet.common.card.rec.d k();

        String l();
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface d {
        boolean a();
    }

    private void aJ(CardEntity cardEntity, String str, int i) {
        String str2;
        if (cardEntity == null && !M()) {
            aM();
            return;
        }
        aK();
        View view = this.m;
        if (view != null) {
            view.setOnClickListener(this.aH);
        }
        E(cardEntity, this.x);
        View view2 = this.m;
        if (view2 != null) {
            view2.setPadding(0, 0, this.y, 0);
        }
        if (cardEntity != null) {
            GlideUtils.Builder with = GlideUtils.with(getContext());
            if (cardEntity.iconUrl != null) {
                str2 = cardEntity.iconUrl;
            } else {
                str2 = com.pushsdk.a.d;
            }
            with.load(str2).placeholder(R.drawable.pdd_res_0x7f070706).into(this.j);
            String str3 = cardEntity.supplementRemindMsg;
            String str4 = cardEntity.bankName + cardEntity.getCardTypeName();
            if (!TextUtils.isEmpty(str3)) {
                String format = ImString.format(R.string.wallet_common_tail_full_width_comma, str4);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(-2085340);
                int m = com.xunmeng.pinduoduo.aop_defensor.l.m(format);
                spannableStringBuilder.append((CharSequence) str3);
                spannableStringBuilder.setSpan(foregroundColorSpan, m, com.xunmeng.pinduoduo.aop_defensor.l.m(str3) + m, 33);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, spannableStringBuilder);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, str4);
            }
            this.k.setTextColor(getResources().getColor(R.color.pdd_res_0x7f0603c3));
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.l, 8);
            View view3 = this.m;
            if (view3 != null) {
                view3.setClickable(false);
                return;
            }
            return;
        }
        aL(str, i);
    }

    private boolean aK() {
        boolean z;
        boolean z2;
        if (this.i == null) {
            View inflate = this.h.inflate();
            this.i = inflate;
            this.j = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090317);
            this.k = (TextView) this.i.findViewById(R.id.pdd_res_0x7f090318);
            this.l = (ImageView) this.i.findViewById(R.id.pdd_res_0x7f0902c3);
            this.m = this.i.findViewById(R.id.pdd_res_0x7f090fe5);
            this.n = this.i.findViewById(R.id.pdd_res_0x7f090fea);
            this.o = (TextView) this.i.findViewById(R.id.pdd_res_0x7f091ac1);
            View findViewById = this.i.findViewById(R.id.pdd_res_0x7f091ac2);
            this.p = findViewById;
            if (findViewById != null) {
                findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.input.d

                    /* renamed from: a  reason: collision with root package name */
                    private final BankInputView f25692a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25692a.Q(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25692a = this;
                    }
                });
            }
            z = true;
        } else {
            z = false;
        }
        if (this.o != null && this.n != null) {
            CardEntity cardEntity = this.q.d;
            boolean needCreditInput = CardEntity.needCreditInput(this.q.d);
            if (cardEntity != null && cardEntity.isForeignCard()) {
                z2 = true;
            } else {
                z2 = false;
            }
            c cVar = this.s;
            if (cVar != null && cVar.k() != null && !needCreditInput && !z2) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, ImString.format(R.string.wallet_common_bind_card_recommend_phone_info, this.s.k().c));
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.n, 0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.n, 8);
            }
        }
        return z;
    }

    private void aL(String str, int i) {
        View view = this.n;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.j, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, str);
        this.k.setTextColor(getResources().getColor(R.color.pdd_res_0x7f060351));
        if (this.m != null) {
            if (i == p.a()) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.l, 0);
                this.m.setClickable(true);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.l, 8);
            this.m.setClickable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aM() {
        if (this.i == null) {
            return;
        }
        E(null, 0);
    }

    protected void E(CardEntity cardEntity, int i) {
        Animator animator;
        boolean z;
        com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.d> eVar;
        boolean z2;
        if (this.A == 0) {
            this.A = getHeight();
        }
        int L = L(cardEntity);
        Logger.logI("DDPay.BankInputView", "[performAni] cur " + this.A + " obj " + L, "0");
        com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.c cVar = this.aG;
        AnimatorSet animatorSet = null;
        if (cVar != null) {
            animator = cVar.B(CardEntity.needCreditInput(cardEntity), this.A, L);
        } else {
            animator = null;
        }
        if (animator == null && (eVar = this.aF) != null && this.A != L) {
            com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.d dVar = eVar.get();
            int i2 = this.A - L;
            if (dVar != null) {
                if (i2 < 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                animator = dVar.a(i2, z2, true);
            } else {
                animator = null;
            }
        }
        if (animator != null) {
            animatorSet = new AnimatorSet();
            animatorSet.playTogether(animator);
        }
        if (this.A != L) {
            if (animatorSet == null) {
                animatorSet = new AnimatorSet();
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(this.A, L);
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.input.b

                /* renamed from: a  reason: collision with root package name */
                private final BankInputView f25690a;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f25690a.S(valueAnimator);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25690a = this;
                }
            });
            this.A = L;
            animatorSet.playTogether(ofInt);
            if (L == this.v) {
                z = true;
            } else {
                z = false;
            }
            this.aD = !z;
            if (G() && this.V != 0) {
                ((a) this.V).d();
            }
            if (z) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.i, AnimationItem.TYPE_ALPHA, 1.0f, 0.0f));
                View view = this.m;
                if (view != null) {
                    view.setClickable(false);
                }
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.i, AnimationItem.TYPE_ALPHA, 0.0f, 1.0f));
                if (this.am != null) {
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(this.am.getBottom() + this.i.getHeight(), i);
                    ofInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.input.c

                        /* renamed from: a  reason: collision with root package name */
                        private final BankInputView f25691a;

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            this.f25691a.R(valueAnimator);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f25691a = this;
                        }
                    });
                    animatorSet.playTogether(ofInt2);
                }
            }
        }
        if (animatorSet != null) {
            animatorSet.setDuration(200L);
            animatorSet.start();
        }
    }

    public void F(CardEntity cardEntity, String str, int i) {
        b bVar = this.r;
        if (bVar != null && cardEntity != null) {
            bVar.b(cardEntity);
        }
        View view = this.m;
        if (view != null) {
            view.setOnClickListener(this.aH);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.j.getLayoutParams();
            marginLayoutParams.rightMargin = getResources().getDimensionPixelOffset(R.dimen.pdd_res_0x7f0801a3);
            this.j.setLayoutParams(marginLayoutParams);
        }
        aJ(cardEntity, str, i);
    }

    public boolean G() {
        View view;
        if (this.aD && (view = this.n) != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void I(l.b bVar) {
        this.q.f = this.aE;
        if (this.s != null) {
            this.q.j(this.B, getIdIndex(), Integer.valueOf(this.s.g()), this.s.h(), this.s.i(), this.s.j(), this.s.l(), bVar);
        } else {
            this.q.j(this.B, getIdIndex(), null, -1, null, null, null, bVar);
        }
    }

    public boolean J() {
        return this.q.i();
    }

    public boolean K() {
        return this.q.e;
    }

    protected int L(CardEntity cardEntity) {
        int i = this.q.b;
        if (i != 1) {
            if (i != 2 && i != 3) {
                return this.v;
            }
            View view = this.n;
            if (view != null && view.getVisibility() == 0) {
                return this.w + this.z;
            }
            return this.w;
        } else if (M()) {
            return this.w;
        } else {
            return this.v;
        }
    }

    protected boolean M() {
        return !TextUtils.isEmpty(this.u);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView, com.xunmeng.pinduoduo.wallet.common.widget.input.InputView
    public void N() {
        if (this.aq == 2) {
            if (aa.a()) {
                return;
            }
            d dVar = this.t;
            if (dVar == null || !dVar.a()) {
                ad.c(this.aB, 2, this.aA);
            }
            if (this.V != 0) {
                ((a) this.V).b();
                return;
            }
            return;
        }
        super.N();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O(String str) {
        this.q.f = this.aE;
        if (this.s != null) {
            this.q.h(str, getIdIndex(), Integer.valueOf(this.s.g()), this.s.h(), this.s.i(), this.s.j(), this.s.l());
        } else {
            this.q.h(str, getIdIndex(), null, -1, null, null, null);
        }
        b bVar = this.r;
        if (bVar != null) {
            bVar.c(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P(View view) {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00075IJ", "0");
        if (!aa.a()) {
            if (view.getHeight() > 0 && Float.compare(view.getAlpha(), 1.0f) >= 0) {
                com.xunmeng.pinduoduo.router.e.t(getContext(), p.b());
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075IK", "0");
            }
        }
    }

    public void setFetchScene(Integer num) {
        this.q.f25495a = num;
    }

    public void setTextHintColor(int i) {
        this.an.setHintTextColor(i);
    }

    public BankInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.aH = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.input.a

            /* renamed from: a  reason: collision with root package name */
            private final BankInputView f25689a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25689a.P(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25689a = this;
            }
        };
        this.aI = new l.a() { // from class: com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView.1
            @Override // com.xunmeng.pinduoduo.wallet.common.card.l.a
            public void a(int i, String str, int i2) {
                CardEntity cardEntity = BankInputView.this.q.d;
                BankInputView.this.u = str;
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        BankInputView.this.aM();
                    } else {
                        BankInputView.this.F(cardEntity, str, i2);
                    }
                } else {
                    BankInputView.this.F(null, str, i2);
                    cardEntity = null;
                }
                if (BankInputView.this.W != null) {
                    BankInputView.this.W.r(cardEntity, str, i2);
                }
            }
        };
        if (this.am != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.am, ImString.get(R.string.wallet_common_bank_id));
        }
        this.an.setInputType(2);
        setGroupRule(com.xunmeng.pinduoduo.wallet.common.util.h.f25661a);
        setMaxLength(27);
        setTextHint(R.string.wallet_common_bank_card);
        this.h = (ViewStub) findViewById(R.id.pdd_res_0x7f0915be);
        a();
        this.q = new l(1);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView
    protected boolean C() {
        return o.b();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.RecInputView
    public void D(Fragment fragment, int i) {
        super.D(fragment, i);
        if (fragment instanceof TagFactory) {
            this.aE = ((TagFactory) fragment).requestTag();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView
    public void H(final String str) {
        super.H(str);
        this.B = str;
        Logger.logD("DDPay.BankInputView", "textChange " + str, "0");
        q.a("DDPay.BankInputView#textChange", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.input.e

            /* renamed from: a  reason: collision with root package name */
            private final BankInputView f25693a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f25693a.O(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25693a = this;
                this.b = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(View view) {
        if (aa.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075J7", "0");
            return;
        }
        if (this.V != 0) {
            ((a) this.V).c();
        }
        b bVar = this.r;
        if (bVar != null) {
            bVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void R(ValueAnimator valueAnimator) {
        ((ViewGroup.MarginLayoutParams) this.i.getLayoutParams()).topMargin = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator.getAnimatedValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void S(ValueAnimator valueAnimator) {
        getLayoutParams().height = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator.getAnimatedValue());
        requestLayout();
    }

    protected void a() {
        this.v = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801c1);
        this.w = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801c0);
        this.x = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801ba);
        this.y = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801a4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.q.c = this.aI;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.q.c = null;
    }

    public void setBankInputContentListener(b bVar) {
        this.r = bVar;
    }

    public void setCardBindInfoProvider(c cVar) {
        this.s = cVar;
    }

    public void setCreditAnimCreator(com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.c cVar) {
        this.aG = cVar;
    }

    public void setOcrInterceptor(d dVar) {
        this.t = dVar;
    }

    public void setOnKeyboardTopAnimListenerSupplier(com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.d> eVar) {
        this.aF = eVar;
    }

    public String getCurrentText() {
        return this.B;
    }

    public String getLastMsg() {
        return this.u;
    }
}
