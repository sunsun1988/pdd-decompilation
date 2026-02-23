package com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment;

import android.content.Context;
import android.content.Intent;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.widget.EditText;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;
import com.xunmeng.pinduoduo.wallet.common.util.p;
import com.xunmeng.pinduoduo.wallet.common.widget.input.IdTypeItem;
import com.xunmeng.pinduoduo.wallet.common.widget.input.MultiIdentityInputView;
import com.xunmeng.pinduoduo.wallet.common.widget.input.NameInputView;
import com.xunmeng.pinduoduo.wallet.common.widget.input.PhoneInputView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class InputInfoFragment extends BaseForgetPasswordFragment implements View.OnClickListener, View.OnFocusChangeListener {
    private NameInputView j;
    private MultiIdentityInputView k;
    private PhoneInputView l;
    private CardEntity n;
    private com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c<com.xunmeng.pinduoduo.wallet.common.card.entity.d> o;

    private void p() {
        String str;
        NameInputView nameInputView = this.j;
        if (nameInputView != null) {
            nameInputView.getEditText().requestFocus();
        }
        CardEntity cardEntity = this.n;
        if (cardEntity != null) {
            String str2 = cardEntity.cardId;
            int e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(this.n.cardType, 0);
            int e2 = com.xunmeng.pinduoduo.basekit.commonutil.b.e(this.n.cardScene, 0);
            if (str2 != null && l.m(str2) > 4) {
                str = com.xunmeng.pinduoduo.aop_defensor.i.a(str2, l.m(str2) - 4);
            } else {
                str = com.pushsdk.a.d;
            }
            String d = com.xunmeng.pinduoduo.wallet.common.a.a.d(this.n.bankName, com.xunmeng.pinduoduo.wallet.common.a.a.b(e, e2), str);
            com.xunmeng.pinduoduo.wallet.common.b.c.e(getContext(), this.c, this.n.iconUrl, ImString.format(R.string.wallet_common_join_str, "#shield", ImString.format(R.string.wallet_common_bank_sub_title_card_holder_info, "#bank-icon#", d)), d, true, 1.2f);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BaseForgetPasswordFragment
    protected void f(View view) {
        this.f25390a.setOnClickListener(this);
        this.f25390a.setText(R.string.wallet_common_confirm);
        l.O(this.b, ImString.getString((int) R.string.wallet_common_bank_title_card_holder_info));
        view.findViewById(R.id.pdd_res_0x7f091b47).setOnClickListener(this);
        l.T(view.findViewById(R.id.pdd_res_0x7f090f58), 0);
        this.j = (NameInputView) view.findViewById(R.id.pdd_res_0x7f091093);
        this.k = (MultiIdentityInputView) view.findViewById(R.id.pdd_res_0x7f091087);
        PhoneInputView phoneInputView = (PhoneInputView) view.findViewById(R.id.pdd_res_0x7f0911fd);
        this.l = phoneInputView;
        this.k.m(this.j, phoneInputView);
        this.k.n(p.l(), this);
        this.k.D(this, 1002);
        this.j.D(this, 1002);
        this.k.c(this);
        this.j.setHeadText(R.string.wallet_common_input_view_name);
        this.j.setTextHint(R.string.wallet_common_input_view_name_hint);
        registerWalletKeyboardEt(this.l, 1);
        registerWalletKeyboardEt(this.k, 2);
        this.k.setTypeChangeListener(new com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.j
            private final InputInfoFragment b;

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c
            public void a(Object obj) {
                this.b.i((IdTypeItem) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        p();
    }

    public void g(CardEntity cardEntity) {
        this.n = cardEntity;
        NameInputView nameInputView = this.j;
        if (nameInputView != null) {
            nameInputView.au();
        }
        PhoneInputView phoneInputView = this.l;
        if (phoneInputView != null) {
            phoneInputView.au();
        }
        MultiIdentityInputView multiIdentityInputView = this.k;
        if (multiIdentityInputView != null) {
            multiIdentityInputView.au();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(IdTypeItem idTypeItem) {
        if (idTypeItem.idType != 0) {
            if (1 == idTypeItem.idType) {
                registerWalletKeyboardEt(this.k, 2);
            } else {
                this.k.getEditText().setRawInputType(2);
                registerNormalKeyboardEt(this.k);
            }
            showInputBoard(this.k.getEditText());
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z && (view instanceof EditText)) {
            setLastFocusEditText((EditText) view);
        }
    }

    private void q() {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            com.xunmeng.pinduoduo.wallet.common.util.a.d(this.n, null).A(activity);
        }
    }

    private void r(String str) {
        Context context = getContext();
        if (context != null && isAdded()) {
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.d(context, str);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075B8", "0");
        }
    }

    private boolean s() {
        if (aa.a()) {
            return true;
        }
        if (getContext() != null && isAdded()) {
            if (this.j.getInputText().isEmpty()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075BH", "0");
                r(ImString.getString((int) R.string.wallet_common_bind_card_error_name));
                return true;
            } else if (!this.k.h()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075BL", "0");
                r(this.k.getIllegalMsg());
                return true;
            } else if (!this.l.a()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075Cp", "0");
                r(ImString.getString((int) R.string.wallet_common_bind_card_error_phone));
                return true;
            } else {
                return false;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075BG", "0");
        return true;
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        MultiIdentityInputView multiIdentityInputView = this.k;
        if (multiIdentityInputView != null) {
            multiIdentityInputView.aC(i, i2, intent);
        }
        NameInputView nameInputView = this.j;
        if (nameInputView != null) {
            nameInputView.aC(i, i2, intent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c<com.xunmeng.pinduoduo.wallet.common.card.entity.d> cVar;
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091898) {
            com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar = new com.xunmeng.pinduoduo.wallet.common.card.entity.d();
            dVar.d = this.l.getInputText();
            dVar.b = this.k.getInputText();
            dVar.f25487a = Integer.toString(this.k.getIdType());
            dVar.c = this.j.getInputText();
            if (!s() && (cVar = this.o) != null) {
                cVar.a(dVar);
            }
        } else if (id == R.id.pdd_res_0x7f091b47) {
            q();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            p();
        }
    }

    public void h(com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c<com.xunmeng.pinduoduo.wallet.common.card.entity.d> cVar) {
        this.o = cVar;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BaseForgetPasswordFragment
    protected int e() {
        return R.layout.pdd_res_0x7f0c0926;
    }
}
