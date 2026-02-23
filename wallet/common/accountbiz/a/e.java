package com.xunmeng.pinduoduo.wallet.common.accountbiz.a;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.Observer;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.wallet.common.card.aa;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;
import com.xunmeng.pinduoduo.wallet.common.util.j;
import com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView;
import com.xunmeng.pinduoduo.wallet.common.widget.input.SecurityCodeView;
import com.xunmeng.pinduoduo.wallet.common.widget.input.ValidityView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e implements BankInputView.c {

    /* renamed from: a  reason: collision with root package name */
    public CardEntity f25322a;
    public String b;
    public com.xunmeng.pinduoduo.wallet.common.card.rec.d c;
    private int o;
    private int p;
    private String q;
    private String r;
    private String s;

    public void d(LifecycleOwner lifecycleOwner, aa aaVar) {
        if (aaVar != null) {
            this.o = aaVar.b;
            this.p = aaVar.l;
            this.q = aaVar.z();
            this.r = aaVar.C();
            this.s = aaVar.g;
            aaVar.A().observe(lifecycleOwner, new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.a.f

                /* renamed from: a  reason: collision with root package name */
                private final e f25323a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f25323a.n((String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25323a = this;
                }
            });
            aaVar.E().observe(lifecycleOwner, new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.a.g

                /* renamed from: a  reason: collision with root package name */
                private final e f25324a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f25324a.m((String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25324a = this;
                }
            });
        }
    }

    public CardEntity f(ValidityView validityView, SecurityCodeView securityCodeView) {
        String str;
        String str2 = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075AJ", "0");
        if (this.f25322a == null) {
            return null;
        }
        if (!TextUtils.isEmpty(this.b) && !TextUtils.equals(this.b, this.f25322a.cardId)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075AQ\u0005\u0007%s\u0005\u0007%s", "0", j.b(this.b, 4), this.f25322a);
            this.f25322a.cardId = this.b;
        }
        CardEntity cardEntity = this.f25322a;
        if (validityView.getVisibility() == 0) {
            str = validityView.getInputText();
        } else {
            str = com.pushsdk.a.d;
        }
        cardEntity.validity = str;
        CardEntity cardEntity2 = this.f25322a;
        if (securityCodeView.getVisibility() == 0) {
            str2 = securityCodeView.getInputText();
        }
        cardEntity2.securityCode = str2;
        return this.f25322a;
    }

    public void e(CardEntity cardEntity) {
        this.f25322a = cardEntity;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(String str) {
        this.r = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(String str) {
        this.q = str;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView.c
    public int g() {
        return this.o;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView.c
    public int h() {
        return this.p;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView.c
    public String i() {
        return this.q;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView.c
    public String j() {
        return this.r;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView.c
    public com.xunmeng.pinduoduo.wallet.common.card.rec.d k() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView.c
    public String l() {
        return this.s;
    }
}
