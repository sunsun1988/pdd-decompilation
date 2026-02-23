package com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardHolderInfoInputFragment;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;
import com.xunmeng.pinduoduo.wallet.common.card.rec.widget.RecPopWindow;
import com.xunmeng.pinduoduo.wallet.common.util.p;
import com.xunmeng.pinduoduo.wallet.common.util.q;
import com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper;
import com.xunmeng.pinduoduo.wallet.common.widget.input.IdTypeItem;
import com.xunmeng.pinduoduo.wallet.common.widget.input.InputView;
import com.xunmeng.pinduoduo.wallet.common.widget.input.MultiIdentityInputView;
import com.xunmeng.pinduoduo.wallet.common.widget.input.NameInputView;
import com.xunmeng.pinduoduo.wallet.common.widget.input.PhoneInputView;
import com.xunmeng.pinduoduo.wallet.common.widget.k;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BankCardHolderInfoInputFragment extends WalletBaseFragment implements View.OnClickListener, View.OnFocusChangeListener {
    private TextView n;
    private TextView o;
    private PhoneInputView p;
    private NameInputView q;
    private MultiIdentityInputView r;
    private IconView s;
    private RecPopWindow t;
    private CardEntity u;
    private a v;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardHolderInfoInputFragment$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.wallet.common.card.rec.b.a {
        AnonymousClass2() {
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.card.rec.b.a
        public void b(com.xunmeng.pinduoduo.wallet.common.card.rec.b bVar) {
            if (bVar == null) {
                return;
            }
            BankCardHolderInfoInputFragment.this.q.setText(bVar.f25511a);
            BankCardHolderInfoInputFragment.this.r.ad(bVar.b, bVar.c);
            BankCardHolderInfoInputFragment bankCardHolderInfoInputFragment = BankCardHolderInfoInputFragment.this;
            bankCardHolderInfoInputFragment.hideSoftInputFromWindow(bankCardHolderInfoInputFragment.getContext(), BankCardHolderInfoInputFragment.this.q);
            q.b("DDPay.BankCardHolderInfoInputFragment#resetOrCreatePhoneRecWindow", new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.e

                /* renamed from: a  reason: collision with root package name */
                private final BankCardHolderInfoInputFragment.AnonymousClass2 f25397a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25397a.d();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25397a = this;
                }
            }, 200L);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.card.rec.b.a
        public void c(com.xunmeng.pinduoduo.wallet.common.card.rec.b bVar) {
            if (bVar == null) {
                return;
            }
            BankCardHolderInfoInputFragment.this.r.ad(bVar.b, bVar.c);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d() {
            BankCardHolderInfoInputFragment.this.p.getEditText().requestFocus();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void b(com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar);
    }

    private void A() {
        RecPopWindow recPopWindow = this.t;
        if (recPopWindow != null) {
            recPopWindow.H();
            this.t.dismiss();
        }
    }

    public static BankCardHolderInfoInputFragment a(CardEntity cardEntity, a aVar) {
        BankCardHolderInfoInputFragment bankCardHolderInfoInputFragment = new BankCardHolderInfoInputFragment();
        bankCardHolderInfoInputFragment.u = cardEntity;
        bankCardHolderInfoInputFragment.v = aVar;
        return bankCardHolderInfoInputFragment;
    }

    private void w(CardEntity cardEntity) {
        this.n.setText(R.string.wallet_common_bank_title_card_holder_info);
        String f = com.xunmeng.pinduoduo.wallet.common.a.a.f(cardEntity.bankName, cardEntity.getCardTypeName(), com.xunmeng.pinduoduo.wallet.common.util.j.b(cardEntity.cardId, 4));
        com.xunmeng.pinduoduo.wallet.common.b.c.d(getContext(), this.o, cardEntity.iconUrl, ImString.format(R.string.wallet_common_join_str, "#shield", ImString.format(R.string.wallet_common_bank_sub_title_card_holder_info, "#bank-icon#", f)), f);
        NameInputView nameInputView = this.q;
        if (nameInputView != null) {
            nameInputView.au();
        }
        MultiIdentityInputView multiIdentityInputView = this.r;
        if (multiIdentityInputView != null) {
            multiIdentityInputView.au();
        }
        PhoneInputView phoneInputView = this.p;
        if (phoneInputView != null) {
            phoneInputView.au();
            this.p.setTextHint(R.string.wallet_common_phonenum_hint);
        }
    }

    private void z() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075C7", "0");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        A();
        this.q.setRecWindow(null);
        this.r.setRecWindow(null);
        this.p.setRecWindow(null);
        RecPopWindow recPopWindow = new RecPopWindow(activity);
        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.wallet.common.card.rec.widget.RecPopWindow");
        this.t = recPopWindow;
        recPopWindow.t(getContext());
        this.t.s(new com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.c
            private final BankCardHolderInfoInputFragment b;

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c
            public void a(Object obj) {
                this.b.f((com.xunmeng.pinduoduo.wallet.common.card.rec.d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.t.c = new AnonymousClass2();
        d();
        this.q.setRecWindow(this.t);
        this.r.setRecWindow(this.t);
        this.p.setRecWindow(this.t);
        this.t.v(requestTag());
    }

    public void b(CardEntity cardEntity, a aVar) {
        this.u = cardEntity;
        this.v = aVar;
        z();
        w(cardEntity);
    }

    public void d() {
        RecPopWindow recPopWindow = this.t;
        if (recPopWindow == null) {
            return;
        }
        com.xunmeng.pinduoduo.wallet.common.card.rec.a aVar = recPopWindow.r;
        aVar.b(2);
        aVar.f25509a = new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.d

            /* renamed from: a  reason: collision with root package name */
            private final BankCardHolderInfoInputFragment f25396a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25396a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25396a = this;
            }
        };
        aVar.f25509a = new Runnable() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardHolderInfoInputFragment.3
            private void b(boolean z) {
                Context context = BankCardHolderInfoInputFragment.this.getContext();
                if (context != null) {
                    if (z) {
                        k.d(context, ImString.getString((int) R.string.wallet_common_bind_card_recent_phone));
                    } else {
                        k.d(context, ImString.getString((int) R.string.wallet_common_bind_card_recent_id));
                    }
                }
            }

            private boolean c(EditText editText) {
                if (editText != null && editText.getVisibility() == 0 && editText.getText() != null && editText.getText().length() != 0) {
                    return true;
                }
                return false;
            }

            private void d() {
                boolean z;
                com.xunmeng.pinduoduo.wallet.common.card.rec.b bVar;
                boolean z2;
                boolean c = c(BankCardHolderInfoInputFragment.this.q.getEditText());
                boolean c2 = c(BankCardHolderInfoInputFragment.this.r.getEditText());
                boolean c3 = c(BankCardHolderInfoInputFragment.this.p.getEditText());
                boolean z3 = true;
                if (!c && !c2 && !c3) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && BankCardHolderInfoInputFragment.this.t != null) {
                    com.xunmeng.pinduoduo.wallet.common.card.rec.d dVar = null;
                    if (BankCardHolderInfoInputFragment.this.t.g != null && !BankCardHolderInfoInputFragment.this.t.g.isEmpty()) {
                        bVar = (com.xunmeng.pinduoduo.wallet.common.card.rec.b) l.y(BankCardHolderInfoInputFragment.this.t.g, 0);
                    } else {
                        bVar = null;
                    }
                    if (BankCardHolderInfoInputFragment.this.t.h != null && !BankCardHolderInfoInputFragment.this.t.h.isEmpty()) {
                        dVar = (com.xunmeng.pinduoduo.wallet.common.card.rec.d) l.y(BankCardHolderInfoInputFragment.this.t.h, 0);
                    }
                    InputView inputView = BankCardHolderInfoInputFragment.this.p;
                    if (!BankCardHolderInfoInputFragment.this.p.h(dVar)) {
                        inputView = BankCardHolderInfoInputFragment.this.p;
                    }
                    if (!BankCardHolderInfoInputFragment.this.r.k(bVar)) {
                        inputView = BankCardHolderInfoInputFragment.this.r;
                    }
                    if (!BankCardHolderInfoInputFragment.this.q.a(bVar)) {
                        inputView = BankCardHolderInfoInputFragment.this.q;
                    }
                    inputView.aw();
                    if (inputView != BankCardHolderInfoInputFragment.this.r) {
                        BankCardHolderInfoInputFragment.this.r.f(false);
                    }
                    boolean c4 = c(BankCardHolderInfoInputFragment.this.q.getEditText());
                    boolean c5 = c(BankCardHolderInfoInputFragment.this.r.getEditText());
                    boolean c6 = c(BankCardHolderInfoInputFragment.this.p.getEditText());
                    if (!c4 && !c5 && !c6) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        b((c4 || c5 || !c6) ? false : false);
                    }
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                d();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e() {
        boolean z;
        RecPopWindow recPopWindow;
        com.xunmeng.pinduoduo.wallet.common.card.rec.d dVar;
        Context context;
        if (this.p.getEditText().getText().length() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (recPopWindow = this.t) != null && recPopWindow.h != null) {
            if (this.t.h.isEmpty()) {
                dVar = null;
            } else {
                dVar = (com.xunmeng.pinduoduo.wallet.common.card.rec.d) l.y(this.t.h, 0);
            }
            if (this.p.h(dVar) && (context = getContext()) != null) {
                k.d(context, ImString.getString((int) R.string.wallet_common_bind_card_recent_phone));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(com.xunmeng.pinduoduo.wallet.common.card.rec.d dVar) {
        this.p.ad(dVar.f25514a, dVar.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(IdTypeItem idTypeItem) {
        boolean z;
        if (1 == idTypeItem.idType) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            registerWalletKeyboardEt(this.r, 2);
            this.r.setRecWindow(this.t);
        } else {
            this.r.getEditText().setRawInputType(2);
            registerNormalKeyboardEt(this.r);
            this.r.setRecWindow(null);
            this.t.H();
        }
        showInputBoard(this.r.getEditText());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        String str;
        int i;
        boolean z = !this.s.isSelected();
        this.s.setSelected(z);
        IconView iconView = this.s;
        if (z) {
            str = "\uea3f";
        } else {
            str = "\uea40";
        }
        iconView.setText(str);
        IconView iconView2 = this.s;
        Resources resources = getResources();
        if (z) {
            i = R.color.pdd_res_0x7f06035f;
        } else {
            i = R.color.pdd_res_0x7f0603ae;
        }
        iconView2.setTextColor(resources.getColor(i));
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z && (view instanceof EditText)) {
            setLastFocusEditText((EditText) view);
        }
    }

    private void x(String str) {
        Context context = getContext();
        if (context != null && isAdded()) {
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.d(context, str);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075C1", "0");
        }
    }

    private void y() {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            com.xunmeng.pinduoduo.wallet.common.util.a.d(this.u, null).A(activity);
        }
    }

    public void c() {
        if (aa.a()) {
            return;
        }
        if (getContext() != null && isAdded()) {
            if (this.q.getInputText().isEmpty()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075AS", "0");
                x(ImString.getString((int) R.string.wallet_common_bind_card_error_name));
                return;
            } else if (!this.r.h()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075Bm", "0");
                x(this.r.getIllegalMsg());
                return;
            } else if (!this.p.a()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075Bn", "0");
                x(ImString.getString((int) R.string.wallet_common_bind_card_error_phone));
                return;
            } else if (!this.s.isSelected()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075Bu", "0");
                x(ImString.getString((int) R.string.wallet_common_bind_card_error_protocol));
                return;
            } else if (this.v != null) {
                com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar = new com.xunmeng.pinduoduo.wallet.common.card.entity.d();
                dVar.c = this.q.getInputText();
                dVar.f25487a = Integer.toString(this.r.getIdType());
                dVar.b = this.r.getInputText();
                if (this.r.af()) {
                    dVar.e = this.r.getIdIndex();
                } else {
                    dVar.e = com.pushsdk.a.d;
                }
                dVar.d = this.p.getInputText();
                if (this.p.af()) {
                    dVar.f = this.p.getIdIndex();
                } else {
                    dVar.f = com.pushsdk.a.d;
                }
                this.v.b(dVar);
                return;
            } else {
                return;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075AR", "0");
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.r.aC(i, i2, intent);
        this.p.aC(i, i2, intent);
        NameInputView nameInputView = this.q;
        if (nameInputView != null) {
            nameInputView.aC(i, i2, intent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (R.id.pdd_res_0x7f0916ca == view.getId()) {
            y();
        } else if (R.id.pdd_res_0x7f091d0d == view.getId()) {
            c();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment
    public void onRootTouched(MotionEvent motionEvent) {
        super.onRootTouched(motionEvent);
        A();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        IconView iconView = (IconView) view.findViewById(R.id.pdd_res_0x7f090557);
        this.s = iconView;
        iconView.setSelected(true);
        this.s.setText("\uea3f");
        this.s.setTextColor(getResources().getColor(R.color.pdd_res_0x7f06035f));
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.a

            /* renamed from: a  reason: collision with root package name */
            private final BankCardHolderInfoInputFragment f25395a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f25395a.h(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25395a = this;
            }
        });
        initPddTitleBar((PddTitleBar) view.findViewById(R.id.pdd_res_0x7f091d4e), new PddTitleBarHelper.TitleBarListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardHolderInfoInputFragment.1
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper.TitleBarListenerAdapter, com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onBack(View view2) {
                if (BankCardHolderInfoInputFragment.this.v != null) {
                    BankCardHolderInfoInputFragment.this.v.a();
                }
            }
        });
        view.findViewById(R.id.pdd_res_0x7f0916ca).setOnClickListener(this);
        this.q = (NameInputView) view.findViewById(R.id.pdd_res_0x7f091093);
        this.p = (PhoneInputView) view.findViewById(R.id.pdd_res_0x7f0911fd);
        MultiIdentityInputView multiIdentityInputView = (MultiIdentityInputView) view.findViewById(R.id.pdd_res_0x7f090906);
        this.r = multiIdentityInputView;
        multiIdentityInputView.D(this, 1001);
        this.q.D(this, 1001);
        this.r.m(this.q, this.p);
        this.r.n(p.l(), this);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f0918ef);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0918ee);
        this.o = textView;
        textView.setTextColor(-15395562);
        this.o.setPadding(0, ScreenUtil.dip2px(3.0f), 0, 0);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f091d0d);
        this.q.setHeadText(R.string.wallet_common_name);
        this.q.setTextHint(R.string.wallet_common_name_hint);
        this.p.setTextHint(R.string.wallet_common_phonenum_hint);
        this.q.c(this);
        this.r.c(this);
        this.r.setTypeChangeListener(new com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.b
            private final BankCardHolderInfoInputFragment b;

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c
            public void a(Object obj) {
                this.b.g((IdTypeItem) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.p.c(this);
        registerNormalKeyboardEt(this.q);
        registerWalletKeyboardEt(this.r, 2);
        registerWalletKeyboardEt(this.p);
        setLastFocusEditText(this.q.getEditText());
        findViewById.setOnClickListener(this);
        z();
        CardEntity cardEntity = this.u;
        if (cardEntity != null) {
            w(cardEntity);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment
    protected int getPageLayoutResourceId() {
        return R.layout.pdd_res_0x7f0c091b;
    }
}
