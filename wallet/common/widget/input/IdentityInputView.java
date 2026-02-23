package com.xunmeng.pinduoduo.wallet.common.widget.input;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.common.ocr.ad;
import com.xunmeng.pinduoduo.wallet.common.util.o;
import com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class IdentityInputView extends IdInputView<a> {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a extends IdInputView.a {
        void a();
    }

    public boolean k(com.xunmeng.pinduoduo.wallet.common.card.rec.b bVar) {
        if (bVar == null) {
            return false;
        }
        String str = bVar.b;
        String str2 = bVar.c;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        ad(str, str2);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView, com.xunmeng.pinduoduo.wallet.common.widget.input.InputView
    public void N() {
        if (this.aq == 2) {
            if (aa.a()) {
                return;
            }
            ad.c(this.aB, 1, this.aA);
            if (this.V != 0) {
                ((a) this.V).a();
                return;
            }
            return;
        }
        super.N();
    }

    public IdentityInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (this.am != null) {
            this.am.setText(R.string.wallet_common_identity);
        }
        setTextHint(R.string.wallet_common_identity_hint);
        setGroupRule(com.xunmeng.pinduoduo.wallet.common.util.h.c);
        setMaxLength(26);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView
    public boolean C() {
        return o.b();
    }

    public boolean h() {
        int m = l.m(l.l(getInputText()));
        if (m >= 15 && m <= 18) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.RecInputView
    public void i() {
        super.i();
        if (this.az != null) {
            this.az.B(this.an);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.RecInputView
    public void j() {
        super.j();
        if (this.az != null) {
            this.az.C();
        }
    }
}
